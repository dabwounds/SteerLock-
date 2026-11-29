package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.VehicleCatalog
import com.example.model.LockBehavior
import com.example.model.ManufacturerInfo
import com.example.model.VehicleLockSpec
import com.example.ui.components.LockStatusBadge
import com.example.ui.theme.SteerLockTheme
import com.example.viewmodel.LockFilter
import com.example.viewmodel.SteerLockUiState

@Composable
fun BrandsScreen(
  uiState: SteerLockUiState,
  onSearchQueryChange: (String) -> Unit,
  onSelectFilter: (LockFilter) -> Unit,
  onOpenBrandDetail: (String?) -> Unit,
  onInspectSpec: (String, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val activeBrand = uiState.selectedBrandDetail
  if (activeBrand != null) {
    BackHandler { onOpenBrandDetail(null) }
    ManufacturerTimelineView(
      manufacturerName = activeBrand,
      onBack = { onOpenBrandDetail(null) },
      onInspectSpec = onInspectSpec,
      modifier = modifier,
    )
    return
  }

  val query = uiState.searchQuery.trim()
  val filter = uiState.activeFilter

  val filteredSpecs =
    remember(query, filter) {
      if (query.isBlank() && filter == LockFilter.ALL) {
        emptyList()
      } else {
        val yearQuery = query.toIntOrNull()
        VehicleCatalog.specs.filter { spec ->
          val matchesFilter =
            when (filter) {
              LockFilter.ALL -> true
              LockFilter.LOCKS_MECH -> spec.lockBehavior == LockBehavior.LOCKS_MECHANICALLY
              LockFilter.LOCKS_ESL -> spec.lockBehavior == LockBehavior.LOCKS_ELECTRONICALLY
              LockFilter.DOES_NOT_LOCK -> spec.lockBehavior == LockBehavior.DOES_NOT_LOCK
              LockFilter.TRIM_VARIES -> spec.lockBehavior == LockBehavior.TRIM_DEPENDENT
            }
          val matchesQuery =
            if (query.isBlank()) true
            else if (yearQuery != null) yearQuery in spec.startYear..spec.endYear
            else {
              spec.manufacturer.contains(query, ignoreCase = true) ||
                spec.model.contains(query, ignoreCase = true) ||
                spec.generation.contains(query, ignoreCase = true)
            }
          matchesFilter && matchesQuery
        }
      }
    }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "Manufacturers & Years",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = "Explore steering lock transitions across ${uiState.manufacturers.size} automakers.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        OutlinedTextField(
          value = uiState.searchQuery,
          onValueChange = onSearchQueryChange,
          modifier = Modifier.fillMaxWidth().testTag("search_brands_input"),
          singleLine = true,
          shape = MaterialTheme.shapes.medium,
          placeholder = { Text(stringResource(R.string.search_brands_hint)) },
          leadingIcon = {
            Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
          },
          trailingIcon = {
            if (uiState.searchQuery.isNotEmpty()) {
              IconButton(
                onClick = { onSearchQueryChange("") },
                modifier = Modifier.size(48.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Close,
                  contentDescription = "Clear search",
                )
              }
            }
          },
        )
      }

      item {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(LockFilter.entries) { itemFilter ->
            FilterChip(
              selected = itemFilter == filter,
              onClick = { onSelectFilter(itemFilter) },
              label = { Text(itemFilter.label, style = MaterialTheme.typography.labelLarge) },
              modifier = Modifier.height(40.dp).testTag("filter_chip_${itemFilter.name}"),
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
        }
      }

      if (query.isNotBlank() || filter != LockFilter.ALL) {
        if (filteredSpecs.isEmpty()) {
          item {
            Card(
              modifier = Modifier.fillMaxWidth(),
              shape = MaterialTheme.shapes.large,
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Search,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(36.dp),
                )
                Text(
                  text = "No Matching Models",
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Try searching another make, model, or year (e.g., 2020, Civic, BMW).",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        } else {
          items(filteredSpecs, key = { it.id }) { spec ->
            val targetYear = query.toIntOrNull()?.coerceIn(spec.startYear, spec.endYear) ?: spec.endYear
            SpecTimelineCard(
              spec = spec,
              showManufacturer = true,
              onClick = { onInspectSpec(spec.id, targetYear) },
            )
          }
        }
      } else {
        items(uiState.manufacturers, key = { it.name }) { brand ->
          ManufacturerDirectoryCard(
            brand = brand,
            specCount = VehicleCatalog.specsForManufacturer(brand.name).size,
            onClick = { onOpenBrandDetail(brand.name) },
          )
        }
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun ManufacturerDirectoryCard(
  brand: ManufacturerInfo,
  specCount: Int,
  onClick: () -> Unit,
) {
  Card(
    modifier =
      Modifier.fillMaxWidth()
        .clip(MaterialTheme.shapes.large)
        .clickable(onClick = onClick)
        .testTag("brand_directory_card_${brand.name}"),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
        modifier = Modifier.size(52.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(
            text = brand.badgeCode,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Text(
            text = brand.name,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Surface(
            shape = RoundedCornerShape(50),
            color = SteerLockTheme.colors.subtleSurface,
          ) {
            Text(
              text = "$specCount ERAS",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            )
          }
        }
        Text(
          text = brand.eraSummary,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = "Open ${brand.name} timeline",
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun ManufacturerTimelineView(
  manufacturerName: String,
  onBack: () -> Unit,
  onInspectSpec: (String, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val brandInfo = VehicleCatalog.getManufacturerInfo(manufacturerName)
  val brandSpecs =
    remember(manufacturerName) {
      VehicleCatalog.specsForManufacturer(manufacturerName).sortedByDescending { it.endYear }
    }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          IconButton(
            onClick = onBack,
            modifier = Modifier.size(48.dp).testTag("brand_detail_back"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = "Back to brands",
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = manufacturerName,
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onBackground,
            )
            if (brandInfo != null) {
              Text(
                text = "${brandInfo.country} • Model-Year Timeline",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }

      if (brandInfo != null) {
        item {
          Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(14.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Rounded.Timeline,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = brandInfo.eraSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }

      items(brandSpecs, key = { it.id }) { spec ->
        SpecTimelineCard(
          spec = spec,
          showManufacturer = false,
          onClick = { onInspectSpec(spec.id, spec.endYear) },
        )
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun SpecTimelineCard(
  spec: VehicleLockSpec,
  showManufacturer: Boolean,
  onClick: () -> Unit,
) {
  Card(
    modifier =
      Modifier.fillMaxWidth()
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("timeline_spec_${spec.id}"),
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
          Text(
            text = if (showManufacturer) "${spec.manufacturer} ${spec.model}" else spec.model,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "${spec.yearRangeLabel()} • ${spec.generation}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
          )
        }
        LockStatusBadge(behavior = spec.lockBehavior)
      }
      Text(
        text = spec.whenItLocks,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
