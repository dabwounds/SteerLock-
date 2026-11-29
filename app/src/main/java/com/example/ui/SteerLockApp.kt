package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.screens.BrandsScreen
import com.example.ui.screens.GarageAndGuideScreen
import com.example.ui.screens.QuickCheckScreen
import com.example.ui.theme.SteerLockTheme
import com.example.viewmodel.AppTab
import com.example.viewmodel.SteerLockUiState
import com.example.viewmodel.SteerLockViewModel

private data class NavItem(
  val tab: AppTab,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val TopNavItems =
  listOf(
    NavItem(
      tab = AppTab.QUICK_CHECK,
      labelRes = R.string.tab_lookup,
      selectedIcon = Icons.Rounded.DirectionsCar,
      unselectedIcon = Icons.Outlined.DirectionsCar,
      testTag = "nav_quick_check",
    ),
    NavItem(
      tab = AppTab.BRANDS,
      labelRes = R.string.tab_brands,
      selectedIcon = Icons.Rounded.Search,
      unselectedIcon = Icons.Outlined.Search,
      testTag = "nav_brands",
    ),
    NavItem(
      tab = AppTab.GARAGE,
      labelRes = R.string.tab_garage,
      selectedIcon = Icons.Rounded.Bookmark,
      unselectedIcon = Icons.Outlined.BookmarkBorder,
      testTag = "nav_garage",
    ),
  )

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SteerLockApp(viewModel: SteerLockViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  SteerLockTheme(themePreference = uiState.themePreference) {
    // Handle back from secondary tabs to Quick Check (BrandsScreen handles its own detail BackHandler)
    if (uiState.activeTab != AppTab.QUICK_CHECK && uiState.selectedBrandDetail == null) {
      BackHandler { viewModel.selectTab(AppTab.QUICK_CHECK) }
    }

    androidx.compose.foundation.layout.BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val useNavRail = maxWidth >= 600.dp

      Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
          CenterAlignedTopAppBar(
            title = {
              Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
              )
            },
            colors =
              TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
                titleContentColor = MaterialTheme.colorScheme.onBackground,
              ),
          )
        },
        bottomBar = {
          if (!useNavRail) {
            NavigationBar(
              containerColor = MaterialTheme.colorScheme.surface,
              tonalElevation = 2.dp,
            ) {
              TopNavItems.forEach { item ->
                val selected = uiState.activeTab == item.tab
                val label = stringResource(item.labelRes)
                NavigationBarItem(
                  selected = selected,
                  onClick = { viewModel.selectTab(item.tab) },
                  icon = {
                    Icon(
                      imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                      contentDescription = label,
                    )
                  },
                  label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                  modifier = Modifier.testTag(item.testTag),
                )
              }
            }
          }
        },
      ) { innerPadding ->
        Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
          if (useNavRail) {
            NavigationRail(
              containerColor = MaterialTheme.colorScheme.surface,
              modifier = Modifier.fillMaxHeight(),
            ) {
              TopNavItems.forEach { item ->
                val selected = uiState.activeTab == item.tab
                val label = stringResource(item.labelRes)
                NavigationRailItem(
                  selected = selected,
                  onClick = { viewModel.selectTab(item.tab) },
                  icon = {
                    Icon(
                      imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                      contentDescription = label,
                    )
                  },
                  label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                  modifier = Modifier.testTag(item.testTag),
                )
              }
            }
          }

          Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
            SteerLockTabContent(uiState = uiState, viewModel = viewModel)
          }
        }
      }
    }
  }
}

@Composable
private fun SteerLockTabContent(
  uiState: SteerLockUiState,
  viewModel: SteerLockViewModel,
) {
  Crossfade(targetState = uiState.activeTab, label = "main_tab_crossfade") { tab ->
    when (tab) {
      AppTab.QUICK_CHECK ->
        QuickCheckScreen(
          uiState = uiState,
          onSelectManufacturer = viewModel::selectManufacturer,
          onSelectYear = viewModel::selectYear,
          onSelectSpec = viewModel::selectSpec,
          onSelectTrimChoice = viewModel::selectTrimIgnition,
          onToggleSave = viewModel::toggleSaveCurrent,
          onInspectRecent = viewModel::inspectEntry,
        )
      AppTab.BRANDS ->
        BrandsScreen(
          uiState = uiState,
          onSearchQueryChange = viewModel::updateSearchQuery,
          onSelectFilter = viewModel::selectFilter,
          onOpenBrandDetail = viewModel::openBrandDetail,
          onInspectSpec = viewModel::inspectEntry,
        )
      AppTab.GARAGE ->
        GarageAndGuideScreen(
          uiState = uiState,
          onInspectVehicle = viewModel::inspectEntry,
          onRemoveSaved = viewModel::removeSavedVehicle,
          onGoToQuickCheck = { viewModel.selectTab(AppTab.QUICK_CHECK) },
          onThemeChange = viewModel::setThemePreference,
        )
    }
  }
}
