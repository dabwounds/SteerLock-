package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GaragePreferencesRepository
import com.example.data.VehicleCatalog
import com.example.model.LockBehavior
import com.example.model.ManufacturerInfo
import com.example.model.SavedVehicleEntry
import com.example.model.VehicleLockSpec
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
  QUICK_CHECK,
  BRANDS,
  GARAGE,
}

enum class TrimIgnitionChoice {
  PHYSICAL_KEY,
  PUSH_START,
}

enum class LockFilter(val label: String) {
  ALL("All"),
  LOCKS_MECH("Mechanical Lock"),
  LOCKS_ESL("Electronic ESL"),
  DOES_NOT_LOCK("No Lock"),
  TRIM_VARIES("Trim Dependent"),
}

data class QuickCheckSelection(
  val manufacturer: String = "Toyota",
  val year: Int = 2022,
  val specId: String = "toyota_camry_2018_2026",
  val trimChoice: TrimIgnitionChoice = TrimIgnitionChoice.PUSH_START,
)

data class SteerLockUiState(
  val activeTab: AppTab = AppTab.QUICK_CHECK,
  val selection: QuickCheckSelection = QuickCheckSelection(),
  val availableYears: List<Int> = VehicleCatalog.yearsForManufacturer("Toyota"),
  val matchingSpecs: List<VehicleLockSpec> =
    VehicleCatalog.specsForManufacturerAndYear("Toyota", 2022),
  val selectedSpec: VehicleLockSpec? = VehicleCatalog.findById("toyota_camry_2018_2026"),
  val searchQuery: String = "",
  val activeFilter: LockFilter = LockFilter.ALL,
  val selectedBrandDetail: String? = null,
  val savedGarage: List<SavedVehicleEntry> = emptyList(),
  val recentChecks: List<SavedVehicleEntry> = emptyList(),
  val themePreference: ThemePreference = ThemePreference.SYSTEM,
) {
  val manufacturers: List<ManufacturerInfo>
    get() = VehicleCatalog.manufacturers

  fun isCurrentSaved(): Boolean {
    val spec = selectedSpec ?: return false
    return savedGarage.any { it.specId == spec.id && it.selectedYear == selection.year }
  }

  fun effectiveLockBehavior(): LockBehavior? {
    val spec = selectedSpec ?: return null
    if (spec.lockBehavior != LockBehavior.TRIM_DEPENDENT) return spec.lockBehavior
    return when (selection.trimChoice) {
      TrimIgnitionChoice.PHYSICAL_KEY -> spec.keyTrimBehavior ?: LockBehavior.LOCKS_MECHANICALLY
      TrimIgnitionChoice.PUSH_START -> spec.pushStartBehavior ?: LockBehavior.DOES_NOT_LOCK
    }
  }
}

class SteerLockViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = GaragePreferencesRepository(application.applicationContext)

  private val activeTabFlow = MutableStateFlow(AppTab.QUICK_CHECK)
  private val selectionFlow = MutableStateFlow(QuickCheckSelection())
  private val searchQueryFlow = MutableStateFlow("")
  private val activeFilterFlow = MutableStateFlow(LockFilter.ALL)
  private val brandDetailFlow = MutableStateFlow<String?>(null)

  private val baseUiFlow =
    combine(
      activeTabFlow,
      selectionFlow,
      searchQueryFlow,
      activeFilterFlow,
      brandDetailFlow,
    ) { tab, selection, query, filter, brandDetail ->
      BaseState(tab, selection, query, filter, brandDetail)
    }

  val uiState: StateFlow<SteerLockUiState> =
    combine(
        baseUiFlow,
        repository.savedGarageFlow,
        repository.recentChecksFlow,
        repository.themePreferenceFlow,
      ) { base, saved, recent, theme ->
        val years = VehicleCatalog.yearsForManufacturer(base.selection.manufacturer)
        val clampedYear =
          if (base.selection.year in years) base.selection.year else years.firstOrNull() ?: 2024
        val matchingSpecs =
          VehicleCatalog.specsForManufacturerAndYear(base.selection.manufacturer, clampedYear)
        val resolvedSpec =
          matchingSpecs.firstOrNull { it.id == base.selection.specId }
            ?: matchingSpecs.firstOrNull()

        SteerLockUiState(
          activeTab = base.tab,
          selection =
            base.selection.copy(
              year = clampedYear,
              specId = resolvedSpec?.id ?: "",
            ),
          availableYears = years,
          matchingSpecs = matchingSpecs,
          selectedSpec = resolvedSpec,
          searchQuery = base.query,
          activeFilter = base.filter,
          selectedBrandDetail = base.brandDetail,
          savedGarage = saved,
          recentChecks = recent,
          themePreference = theme,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SteerLockUiState(),
      )

  fun selectTab(tab: AppTab) {
    activeTabFlow.value = tab
    if (tab != AppTab.BRANDS) {
      brandDetailFlow.value = null
    }
  }

  fun selectManufacturer(manufacturer: String) {
    val years = VehicleCatalog.yearsForManufacturer(manufacturer)
    val currentYear = selectionFlow.value.year
    val targetYear = if (currentYear in years) currentYear else years.firstOrNull() ?: 2024
    val matching = VehicleCatalog.specsForManufacturerAndYear(manufacturer, targetYear)
    val firstSpec = matching.firstOrNull()
    selectionFlow.value =
      selectionFlow.value.copy(
        manufacturer = manufacturer,
        year = targetYear,
        specId = firstSpec?.id ?: "",
      )
    if (firstSpec != null) {
      recordRecent(firstSpec.id, targetYear)
    }
  }

  fun selectYear(year: Int) {
    val currentBrand = selectionFlow.value.manufacturer
    val matching = VehicleCatalog.specsForManufacturerAndYear(currentBrand, year)
    val preserved =
      matching.firstOrNull { it.id == selectionFlow.value.specId } ?: matching.firstOrNull()
    selectionFlow.value =
      selectionFlow.value.copy(
        year = year,
        specId = preserved?.id ?: "",
      )
    if (preserved != null) {
      recordRecent(preserved.id, year)
    }
  }

  fun selectSpec(spec: VehicleLockSpec) {
    val targetYear =
      if (selectionFlow.value.year in spec.startYear..spec.endYear) selectionFlow.value.year
      else spec.endYear
    selectionFlow.value =
      selectionFlow.value.copy(
        manufacturer = spec.manufacturer,
        year = targetYear,
        specId = spec.id,
      )
    recordRecent(spec.id, targetYear)
  }

  fun inspectEntry(specId: String, year: Int) {
    val spec = VehicleCatalog.findById(specId) ?: return
    val clampedYear = year.coerceIn(spec.startYear, spec.endYear)
    selectionFlow.value =
      selectionFlow.value.copy(
        manufacturer = spec.manufacturer,
        year = clampedYear,
        specId = spec.id,
      )
    brandDetailFlow.value = null
    activeTabFlow.value = AppTab.QUICK_CHECK
    recordRecent(spec.id, clampedYear)
  }

  fun selectTrimIgnition(choice: TrimIgnitionChoice) {
    selectionFlow.value = selectionFlow.value.copy(trimChoice = choice)
  }

  fun toggleSaveCurrent() {
    val state = uiState.value
    val spec = state.selectedSpec ?: return
    viewModelScope.launch { repository.toggleSavedVehicle(spec.id, state.selection.year) }
  }

  fun removeSavedVehicle(specId: String, year: Int) {
    viewModelScope.launch { repository.removeSavedVehicle(specId, year) }
  }

  fun updateSearchQuery(query: String) {
    searchQueryFlow.value = query
  }

  fun selectFilter(filter: LockFilter) {
    activeFilterFlow.value = filter
  }

  fun openBrandDetail(manufacturer: String?) {
    brandDetailFlow.value = manufacturer
  }

  fun setThemePreference(preference: ThemePreference) {
    viewModelScope.launch { repository.setThemePreference(preference) }
  }

  private fun recordRecent(specId: String, year: Int) {
    viewModelScope.launch { repository.recordRecentCheck(specId, year) }
  }

  private data class BaseState(
    val tab: AppTab,
    val selection: QuickCheckSelection,
    val query: String,
    val filter: LockFilter,
    val brandDetail: String?,
  )
}
