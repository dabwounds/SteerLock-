package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.VehicleCatalog
import com.example.model.VehicleLockSpec
import com.example.ui.components.LockStatusBadge
import com.example.ui.components.VerdictCard
import com.example.ui.components.behaviorVisualTokens
import com.example.ui.theme.SteerLockTheme
import com.example.viewmodel.SteerLockUiState
import com.example.viewmodel.TrimIgnitionChoice

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickCheckScreen(
  uiState: SteerLockUiState,
  onSelectManufacturer: (String) -> Unit,
  onSelectYear: (Int) -> Unit,
  onSelectSpec: (VehicleLockSpec) -> Unit,
  onSelectTrimChoice: (TrimIgnitionChoice) -> Unit,
  onToggleSave: () -> Unit,
  onInspectRecent: (String, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  var showAllBrandsSheet by remember { mutableStateOf(false) }
  var showAllModelsSheet by remember { mutableStateOf(false) }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Hero Banner Card
      item {
        HeroCockpitBanner()
      }

      // 3-Step Selector Card
      item {
        SelectorControlCard(
          uiState = uiState,
          onSelectManufacturer = onSelectManufacturer,
          onOpenAllBrands = { showAllBrandsSheet = true },
          onSelectYear = onSelectYear,
          onSelectSpec = onSelectSpec,
          onOpenAllModels = { showAllModelsSheet = true },
        )
      }

      // Result Verdict Card
      item {
        val spec = uiState.selectedSpec
        val effectiveBehavior = uiState.effectiveLockBehavior()
        if (spec != null && effectiveBehavior != null) {
          VerdictCard(
            spec = spec,
            selectedYear = uiState.selection.year,
            trimChoice = uiState.selection.trimChoice,
            effectiveBehavior = effectiveBehavior,
            isSaved = uiState.isCurrentSaved(),
            onSelectTrimChoice = onSelectTrimChoice,
            onToggleSave = onToggleSave,
          )
        }
      }

      // Recent Checks
      item {
        AnimatedVisibility(visible = uiState.recentChecks.isNotEmpty()) {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.History,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = "Recently Checked",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              items(uiState.recentChecks) { entry ->
                val spec = VehicleCatalog.findById(entry.specId) ?: return@items
                val (accent, _, _) = behaviorVisualTokens(spec.lockBehavior)
                Surface(
                  modifier =
                    Modifier.clip(MaterialTheme.shapes.medium)
                      .clickable { onInspectRecent(entry.specId, entry.selectedYear) }
                      .testTag("recent_chip_${entry.specId}_${entry.selectedYear}"),
                  shape = MaterialTheme.shapes.medium,
                  color = MaterialTheme.colorScheme.surface,
                  border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Box(
                      modifier = Modifier.size(8.dp).clip(CircleShape).background(accent)
                    )
                    Text(
                      text = "${entry.selectedYear} ${spec.manufacturer} ${spec.model}",
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                  }
                }
              }
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }

  if (showAllBrandsSheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { showAllBrandsSheet = false },
      sheetState = sheetState,
      containerColor = MaterialTheme.colorScheme.surface,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = "Select Manufacturer (${uiState.manufacturers.size})",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        LazyColumn(
          modifier = Modifier.height(420.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          items(uiState.manufacturers) { brand ->
            val selected = brand.name == uiState.selection.manufacturer
            Surface(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(MaterialTheme.shapes.medium)
                  .clickable {
                    onSelectManufacturer(brand.name)
                    showAllBrandsSheet = false
                  }
                  .testTag("sheet_brand_${brand.name}"),
              shape = MaterialTheme.shapes.medium,
              color =
                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                else SteerLockTheme.colors.subtleSurface,
              border =
                BorderStroke(
                  1.dp,
                  if (selected) MaterialTheme.colorScheme.primary
                  else SteerLockTheme.colors.cardBorder,
                ),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                  modifier = Modifier.weight(1f),
                ) {
                  Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
                  ) {
                    Text(
                      text = brand.badgeCode,
                      style = MaterialTheme.typography.labelMedium,
                      color = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    )
                  }
                  Column {
                    Text(
                      text = brand.name,
                      style = MaterialTheme.typography.titleMedium,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = brand.country,
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
                if (selected) {
                  Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary,
                  )
                }
              }
            }
          }
        }
      }
    }
  }

  if (showAllModelsSheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { showAllModelsSheet = false },
      sheetState = sheetState,
      containerColor = MaterialTheme.colorScheme.surface,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text =
            "${uiState.selection.year} ${uiState.selection.manufacturer} Models (${uiState.matchingSpecs.size})",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        LazyColumn(
          modifier = Modifier.height(420.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          items(uiState.matchingSpecs, key = { it.id }) { spec ->
            val selected = spec.id == uiState.selectedSpec?.id
            Surface(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(MaterialTheme.shapes.medium)
                  .clickable {
                    onSelectSpec(spec)
                    showAllModelsSheet = false
                  }
                  .testTag("sheet_model_${spec.id}"),
              shape = MaterialTheme.shapes.medium,
              color =
                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                else SteerLockTheme.colors.subtleSurface,
              border =
                BorderStroke(
                  if (selected) 1.5.dp else 1.dp,
                  if (selected) MaterialTheme.colorScheme.primary
                  else SteerLockTheme.colors.cardBorder,
                ),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                  Text(
                    text = spec.model,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "${spec.generation} • ${spec.yearRangeLabel()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                LockStatusBadge(behavior = spec.lockBehavior)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun HeroCockpitBanner() {
  Box(
    modifier =
      Modifier.fillMaxWidth()
        .height(148.dp)
        .clip(MaterialTheme.shapes.large)
  ) {
    Image(
      painter = painterResource(id = R.drawable.img_hero_cockpit),
      contentDescription = "Automotive cockpit steering wheel and ignition button",
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Crop,
    )
    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(
            Brush.horizontalGradient(
              colors =
                listOf(
                  Color(0xEB0D1117),
                  Color(0xBD0D1117),
                  Color(0x550D1117),
                )
            )
          )
    )
    Column(
      modifier = Modifier.fillMaxSize().padding(18.dp),
      verticalArrangement = Arrangement.Center,
    ) {
      Surface(
        shape = RoundedCornerShape(50),
        color = Color(0x33F59E0B),
        border = BorderStroke(1.dp, Color(0x88F59E0B)),
      ) {
        Text(
          text = "STEERLOCK DATABASE",
          style = MaterialTheme.typography.labelSmall,
          color = Color(0xFFFDE68A),
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
      }
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = stringResource(R.string.hero_title),
        style = MaterialTheme.typography.headlineMedium,
        color = Color.White,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = stringResource(R.string.hero_subtitle),
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xFFCBD5E1),
      )
    }
  }
}

@Composable
private fun SelectorControlCard(
  uiState: SteerLockUiState,
  onSelectManufacturer: (String) -> Unit,
  onOpenAllBrands: () -> Unit,
  onSelectYear: (Int) -> Unit,
  onSelectSpec: (VehicleLockSpec) -> Unit,
  onOpenAllModels: () -> Unit,
) {
  val semanticColors = SteerLockTheme.colors
  val years = uiState.availableYears
  val selectedYearIndex = years.indexOf(uiState.selection.year)

  Card(
    modifier = Modifier.fillMaxWidth(),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, semanticColors.cardBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
      // 1. Manufacturer Picker Header + Chips
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "1. ${stringResource(R.string.select_manufacturer).uppercase()}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Surface(
            modifier =
              Modifier.clip(RoundedCornerShape(50))
                .clickable(onClick = onOpenAllBrands)
                .testTag("open_all_brands_button"),
            shape = RoundedCornerShape(50),
            color = semanticColors.subtleSurface,
            border = BorderStroke(1.dp, semanticColors.cardBorder),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = "All ${uiState.manufacturers.size} Makes",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
              )
              Icon(
                imageVector = Icons.Rounded.ExpandMore,
                contentDescription = "Show all manufacturers",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(uiState.manufacturers) { brand ->
            val selected = brand.name == uiState.selection.manufacturer
            FilterChip(
              selected = selected,
              onClick = { onSelectManufacturer(brand.name) },
              label = {
                Text(
                  text = brand.name,
                  style = MaterialTheme.typography.labelLarge,
                )
              },
              modifier = Modifier.height(40.dp).testTag("brand_chip_${brand.name}"),
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
        }
      }

      // 2. Year Selector with Stepper + Scrollable Pills
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "2. ${stringResource(R.string.select_year).uppercase()}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            IconButton(
              onClick = {
                if (selectedYearIndex >= 0 && selectedYearIndex + 1 < years.size) {
                  onSelectYear(years[selectedYearIndex + 1])
                }
              },
              enabled = selectedYearIndex >= 0 && selectedYearIndex + 1 < years.size,
              modifier = Modifier.size(48.dp).testTag("year_prev_button"),
            ) {
              Icon(
                imageVector = Icons.Rounded.Remove,
                contentDescription = "Older year",
              )
            }
            Text(
              text = uiState.selection.year.toString(),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
            IconButton(
              onClick = {
                if (selectedYearIndex > 0) {
                  onSelectYear(years[selectedYearIndex - 1])
                }
              },
              enabled = selectedYearIndex > 0,
              modifier = Modifier.size(48.dp).testTag("year_next_button"),
            ) {
              Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = "Newer year",
              )
            }
          }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(years) { year ->
            val selected = year == uiState.selection.year
            Surface(
              modifier =
                Modifier.clip(MaterialTheme.shapes.small)
                  .clickable { onSelectYear(year) }
                  .testTag("year_pill_$year"),
              shape = MaterialTheme.shapes.small,
              color =
                if (selected) MaterialTheme.colorScheme.primary
                else semanticColors.subtleSurface,
              border =
                BorderStroke(
                  1.dp,
                  if (selected) MaterialTheme.colorScheme.primary else semanticColors.cardBorder,
                ),
            ) {
              Text(
                text = year.toString(),
                style = MaterialTheme.typography.labelMedium,
                color =
                  if (selected) MaterialTheme.colorScheme.onPrimary
                  else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              )
            }
          }
        }
      }

      // 3. Matching Models for Selected Brand & Year
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text =
              "3. ${stringResource(R.string.select_model).uppercase()} (${uiState.matchingSpecs.size})",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Surface(
            modifier =
              Modifier.clip(RoundedCornerShape(50))
                .clickable(onClick = onOpenAllModels)
                .testTag("open_all_models_button"),
            shape = RoundedCornerShape(50),
            color = semanticColors.subtleSurface,
            border = BorderStroke(1.dp, semanticColors.cardBorder),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = "All ${uiState.matchingSpecs.size} Models",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
              )
              Icon(
                imageVector = Icons.Rounded.ExpandMore,
                contentDescription = "Show all models",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(uiState.matchingSpecs, key = { it.id }) { spec ->
            val selected = spec.id == uiState.selectedSpec?.id
            val (dotAccent, _, _) = behaviorVisualTokens(spec.lockBehavior)
            Surface(
              modifier =
                Modifier.clip(MaterialTheme.shapes.medium)
                  .clickable { onSelectSpec(spec) }
                  .testTag("model_option_${spec.id}"),
              shape = MaterialTheme.shapes.medium,
              color =
                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                else semanticColors.subtleSurface,
              border =
                BorderStroke(
                  if (selected) 1.5.dp else 1.dp,
                  if (selected) MaterialTheme.colorScheme.primary else semanticColors.cardBorder,
                ),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(dotAccent))
                Column {
                  Text(
                    text = spec.model,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = spec.yearRangeLabel(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}
