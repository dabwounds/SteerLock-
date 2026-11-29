package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.SavedVehicleEntry
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.steerLockDataStore: DataStore<Preferences> by
  preferencesDataStore(name = "steerlock_prefs")

class GaragePreferencesRepository(private val context: Context) {

  private object Keys {
    val SAVED_GARAGE = stringPreferencesKey("saved_garage_entries")
    val RECENT_CHECKS = stringPreferencesKey("recent_checks_entries")
    val THEME_MODE = stringPreferencesKey("theme_mode")
  }

  val savedGarageFlow: Flow<List<SavedVehicleEntry>> =
    context.steerLockDataStore.data.map { prefs -> decodeEntries(prefs[Keys.SAVED_GARAGE]) }

  val recentChecksFlow: Flow<List<SavedVehicleEntry>> =
    context.steerLockDataStore.data.map { prefs -> decodeEntries(prefs[Keys.RECENT_CHECKS]) }

  val themePreferenceFlow: Flow<ThemePreference> =
    context.steerLockDataStore.data.map { prefs ->
      when (prefs[Keys.THEME_MODE]) {
        ThemePreference.DARK.name -> ThemePreference.DARK
        ThemePreference.LIGHT.name -> ThemePreference.LIGHT
        else -> ThemePreference.SYSTEM
      }
    }

  suspend fun toggleSavedVehicle(specId: String, year: Int) {
    context.steerLockDataStore.edit { prefs ->
      val current = decodeEntries(prefs[Keys.SAVED_GARAGE]).toMutableList()
      val existingIndex = current.indexOfFirst { it.specId == specId && it.selectedYear == year }
      if (existingIndex >= 0) {
        current.removeAt(existingIndex)
      } else {
        current.add(0, SavedVehicleEntry(specId = specId, selectedYear = year))
      }
      prefs[Keys.SAVED_GARAGE] = encodeEntries(current)
    }
  }

  suspend fun removeSavedVehicle(specId: String, year: Int) {
    context.steerLockDataStore.edit { prefs ->
      val current =
        decodeEntries(prefs[Keys.SAVED_GARAGE]).filterNot {
          it.specId == specId && it.selectedYear == year
        }
      prefs[Keys.SAVED_GARAGE] = encodeEntries(current)
    }
  }

  suspend fun recordRecentCheck(specId: String, year: Int) {
    context.steerLockDataStore.edit { prefs ->
      val current =
        decodeEntries(prefs[Keys.RECENT_CHECKS])
          .filterNot { it.specId == specId && it.selectedYear == year }
          .toMutableList()
      current.add(0, SavedVehicleEntry(specId = specId, selectedYear = year))
      prefs[Keys.RECENT_CHECKS] = encodeEntries(current.take(6))
    }
  }

  suspend fun setThemePreference(preference: ThemePreference) {
    context.steerLockDataStore.edit { prefs -> prefs[Keys.THEME_MODE] = preference.name }
  }

  private fun encodeEntries(entries: List<SavedVehicleEntry>): String =
    entries.joinToString(separator = ";") { "${it.specId}|${it.selectedYear}" }

  private fun decodeEntries(raw: String?): List<SavedVehicleEntry> {
    if (raw.isNullOrBlank()) return emptyList()
    return raw.split(";").mapNotNull { token ->
      val parts = token.split("|")
      if (parts.size == 2) {
        val year = parts[1].toIntOrNull()
        if (parts[0].isNotBlank() && year != null) {
          SavedVehicleEntry(specId = parts[0], selectedYear = year)
        } else null
      } else null
    }
  }
}
