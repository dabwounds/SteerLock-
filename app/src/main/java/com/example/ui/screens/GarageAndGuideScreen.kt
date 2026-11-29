package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.VehicleCatalog
import com.example.model.ShiftLockMethod
import com.example.ui.components.LockStatusBadge
import com.example.ui.components.ShiftLockZoomDialog
import com.example.ui.components.diagramDescription
import com.example.ui.components.diagramDrawableRes
import com.example.ui.theme.SteerLockTheme
import com.example.ui.theme.ThemePreference
import com.example.viewmodel.SteerLockUiState

@Composable
fun GarageAndGuideScreen(
  uiState: SteerLockUiState,
  onInspectVehicle: (String, Int) -> Unit,
  onRemoveSaved: (String, Int) -> Unit,
  onGoToQuickCheck: () -> Unit,
  onThemeChange: (ThemePreference) -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "My Garage",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = "Saved vehicles for instant roadside or flat-towing reference.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      if (uiState.savedGarage.isEmpty()) {
        item {
          EmptyGarageCard(onGoToQuickCheck = onGoToQuickCheck)
        }
      } else {
        items(
          uiState.savedGarage,
          key = { "${it.specId}_${it.selectedYear}" },
        ) { entry ->
          val spec = VehicleCatalog.findById(entry.specId) ?: return@items
          Card(
            modifier =
              Modifier.fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .clickable { onInspectVehicle(entry.specId, entry.selectedYear) }
                .testTag("garage_item_${entry.specId}_${entry.selectedYear}"),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                  text = "${entry.selectedYear} ${spec.manufacturer} ${spec.model}",
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = spec.generation,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(8.dp))
                LockStatusBadge(behavior = spec.lockBehavior)
              }
              IconButton(
                onClick = { onRemoveSaved(entry.specId, entry.selectedYear) },
                modifier =
                  Modifier.size(48.dp)
                    .testTag("remove_garage_${entry.specId}_${entry.selectedYear}"),
              ) {
                Icon(
                  imageVector = Icons.Rounded.DeleteOutline,
                  contentDescription = "Remove from garage",
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      // Display Appearance Selector
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text(
              text = "DISPLAY THEME",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              ThemePreference.entries.forEach { pref ->
                val selected = uiState.themePreference == pref
                Surface(
                  modifier =
                    Modifier.weight(1f)
                      .height(48.dp)
                      .clip(MaterialTheme.shapes.small)
                      .clickable { onThemeChange(pref) }
                      .testTag("theme_option_${pref.name}"),
                  shape = MaterialTheme.shapes.small,
                  color =
                    if (selected) MaterialTheme.colorScheme.primary
                    else SteerLockTheme.colors.subtleSurface,
                  border =
                    BorderStroke(
                      1.dp,
                      if (selected) MaterialTheme.colorScheme.primary
                      else SteerLockTheme.colors.cardBorder,
                    ),
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Text(
                      text =
                        when (pref) {
                          ThemePreference.SYSTEM -> "Auto"
                          ThemePreference.DARK -> "Dark"
                          ThemePreference.LIGHT -> "Light"
                        },
                      style = MaterialTheme.typography.labelLarge,
                      color =
                        if (selected) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurface,
                    )
                  }
                }
              }
            }
          }
        }
      }

      // Field Guide Section
      item {
        Text(
          text = "Steering Lock Mechanics Guide",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onBackground,
          modifier = Modifier.padding(top = 4.dp),
        )
      }

      item {
        GuideInfoCard(
          icon = Icons.Rounded.Lock,
          accent = SteerLockTheme.colors.mechLockAccent,
          title = "Mechanical Steering Column Lock",
          body =
            "Used on most traditional keyed ignitions. Pulling the key releases a spring-loaded steel pawl that drops into a notch on the steering shaft once turned ~15°–30°. If parked with tires pressed against a curb, tension can jam the key—gently rock the wheel while turning to ACC.",
        )
      }

      item {
        GuideInfoCard(
          icon = Icons.Rounded.ElectricBolt,
          accent = SteerLockTheme.colors.elecLockAccent,
          title = "Electronic Steering Lock (ESL / ELV)",
          body =
            "Common in push-button Toyota/Lexus, Nissan, VW/Audi, Volvo, and older Mercedes/BMW models. A small electric motor slides the locking bolt into the column after shutdown + opening the driver door. Requires a healthy 12V battery to retract.",
        )
      }

      item {
        GuideInfoCard(
          icon = Icons.Rounded.LockOpen,
          accent = SteerLockTheme.colors.unlockedAccent,
          title = "Why Many 2015+ Cars Don't Lock",
          body =
            "Most modern North American Ford, GM, Stellantis (Dodge/Jeep), Honda, Subaru, Mazda, and Tesla vehicles eliminated the physical column lock entirely. Encrypted RFID immobilizers, electronic shift-by-wire Park locks, and EPS control prevent theft without risking column lock failure.",
        )
      }

      item {
        GuideInfoCard(
          icon = Icons.Rounded.LocalShipping,
          accent = MaterialTheme.colorScheme.primary,
          title = "Flat-Towing & Roadside Recovery",
          body =
            "If flat-towing (4-down behind an RV) a vehicle with a mechanical lock, leaving the key in ACC is usually mandatory so the wheel won't snap locked mid-turn. Vehicles without a steering lock (like JL Wranglers or push-start F-150s) avoid that hazard altogether.",
        )
      }

      item {
        GuideInfoCard(
          icon = Icons.Rounded.SwapVert,
          accent = SteerLockTheme.colors.elecLockAccent,
          title = "Brake-Shift Interlock (Shift-Lock) Guide",
          body =
            "• Console Override Slot: Most Toyota, Honda, Subaru, Nissan, Hyundai, Kia, and Mazda lever shifters have a tiny snap-off 'SHIFT LOCK' cap near Park. Press down inside while moving the shifter to Neutral.\n" +
              "• Under Trim / Column Tab: Many Ford, GM, VW, and older BMW models place a white or yellow release lever underneath the shifter bezel or lower steering column shroud.\n" +
              "• Orange Park-Release Tether: Modern Jeep Wrangler JL, Grand Cherokee, and Dodge models (Charger, Challenger, Durango, Ram trucks) hide an orange pull-strap behind a dash or console access cover to latch into Neutral.\n" +
              "• Electronic Only: Rotary dials, push-button gears, and EVs (Tesla, newer BMW/Mercedes/GM ETRS) have no cabin override pin—supply 12V power or use wheel dollies. Always chock wheels before releasing Park.",
          modifier = Modifier.testTag("guide_shift_lock"),
        )
      }

      item {
        ShiftLockDiagramsGalleryCard()
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun EmptyGarageCard(onGoToQuickCheck: () -> Unit) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Image(
        painter = painterResource(id = R.drawable.img_garage_empty),
        contentDescription = "Steering column technical diagram",
        modifier =
          Modifier.fillMaxWidth()
            .height(150.dp)
            .clip(MaterialTheme.shapes.medium),
        contentScale = ContentScale.Crop,
      )
      Text(
        text = "No Saved Vehicles Yet",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text =
          "Save vehicles from Quick Check to keep their steering lock behavior, unlock steps, and towing notes handy offline.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Button(
        onClick = onGoToQuickCheck,
        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("empty_garage_cta"),
        shape = MaterialTheme.shapes.medium,
      ) {
        Icon(
          imageVector = Icons.Rounded.DirectionsCar,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text("Check a Vehicle", style = MaterialTheme.typography.labelLarge)
      }
    }
  }
}

@Composable
private fun GuideInfoCard(
  icon: ImageVector,
  accent: androidx.compose.ui.graphics.Color,
  title: String,
  body: String,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = accent.copy(alpha = 0.16f),
        modifier = Modifier.size(40.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accent,
            modifier = Modifier.size(20.dp),
          )
        }
      }
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = body,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@Composable
private fun ShiftLockDiagramsGalleryCard() {
  var zoomedMethod by remember { mutableStateOf<ShiftLockMethod?>(null) }

  Card(
    modifier = Modifier.fillMaxWidth().testTag("shift_lock_gallery_card"),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text(
        text = "Shift-Lock Visual Reference",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = "Tap any diagram below to inspect full size.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      val manualMethods =
        ShiftLockMethod.entries.filter { it != ShiftLockMethod.ELECTRONIC_ONLY }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        manualMethods.forEach { method ->
          val drawableRes = method.diagramDrawableRes() ?: return@forEach
          Surface(
            modifier =
              Modifier.weight(1f)
                .clip(MaterialTheme.shapes.medium)
                .clickable { zoomedMethod = method }
                .testTag("gallery_diagram_${method.name}"),
            shape = MaterialTheme.shapes.medium,
            color = SteerLockTheme.colors.subtleSurface,
            border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
          ) {
            Column {
              Image(
                painter = painterResource(id = drawableRes),
                contentDescription = method.diagramDescription(),
                modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f),
                contentScale = ContentScale.Crop,
              )
              Text(
                text = method.badgeLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
              )
            }
          }
        }
      }
    }
  }

  zoomedMethod?.let { method ->
    ShiftLockZoomDialog(
      method = method,
      accentColor = MaterialTheme.colorScheme.primary,
      onDismiss = { zoomedMethod = null },
    )
  }
}
