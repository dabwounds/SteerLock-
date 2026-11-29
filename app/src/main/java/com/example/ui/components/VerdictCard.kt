package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ShiftLockCatalog
import com.example.model.LockBehavior
import com.example.model.ShiftLockMethod
import com.example.model.VehicleLockSpec
import com.example.ui.theme.SteerLockTheme
import com.example.viewmodel.TrimIgnitionChoice

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VerdictCard(
  spec: VehicleLockSpec,
  selectedYear: Int,
  trimChoice: TrimIgnitionChoice,
  effectiveBehavior: LockBehavior,
  isSaved: Boolean,
  onSelectTrimChoice: (TrimIgnitionChoice) -> Unit,
  onToggleSave: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val (accent, container, _) = behaviorVisualTokens(effectiveBehavior)
  val semanticColors = SteerLockTheme.colors

  Card(
    modifier = modifier.fillMaxWidth().testTag("verdict_card"),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.2.dp, accent.copy(alpha = 0.45f)),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Column(modifier = Modifier.padding(18.dp)) {
      // Header Row: Vehicle Name + Year + Animated Steering Wheel Gauge
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
          Text(
            text = "$selectedYear ${spec.manufacturer} ${spec.model}".uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = accent,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.height(4.dp))
          AnimatedContent(
            targetState = effectiveBehavior,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "verdict_headline",
          ) { behavior ->
            Text(
              text =
                when (behavior) {
                  LockBehavior.LOCKS_MECHANICALLY -> "Wheel Locks Mechanically"
                  LockBehavior.LOCKS_ELECTRONICALLY -> "Wheel Locks Electronically"
                  LockBehavior.DOES_NOT_LOCK -> "Wheel Does NOT Lock"
                  LockBehavior.TRIM_DEPENDENT -> "Depends on Ignition Trim"
                },
              style = MaterialTheme.typography.headlineSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Generation: ${spec.generation} (${spec.yearRangeLabel()})",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        SteeringWheelStatusGauge(behavior = effectiveBehavior, size = 78.dp)
      }

      // Interactive Trim Toggle for TRIM_DEPENDENT models
      if (spec.lockBehavior == LockBehavior.TRIM_DEPENDENT) {
        Spacer(modifier = Modifier.height(16.dp))
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = semanticColors.subtleSurface,
          border = BorderStroke(1.dp, semanticColors.cardBorder),
        ) {
          Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Text(
              text = "WHICH IGNITION DOES THIS ${spec.model.uppercase()} HAVE?",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              TrimTogglePill(
                label = "Physical Key",
                icon = Icons.Rounded.Key,
                selected = trimChoice == TrimIgnitionChoice.PHYSICAL_KEY,
                onClick = { onSelectTrimChoice(TrimIgnitionChoice.PHYSICAL_KEY) },
                modifier = Modifier.weight(1f).testTag("trim_physical_key"),
              )
              TrimTogglePill(
                label = "Push-Button",
                icon = Icons.Rounded.PowerSettingsNew,
                selected = trimChoice == TrimIgnitionChoice.PUSH_START,
                onClick = { onSelectTrimChoice(TrimIgnitionChoice.PUSH_START) },
                modifier = Modifier.weight(1f).testTag("trim_push_start"),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Ignition Types Chips
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        LockStatusBadge(behavior = effectiveBehavior)
        spec.ignitionTypes.forEach { ignition ->
          Surface(
            shape = RoundedCornerShape(50),
            color = semanticColors.subtleSurface,
            border = BorderStroke(1.dp, semanticColors.cardBorder),
          ) {
            Text(
              text = ignition.label,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
      HorizontalDivider(color = semanticColors.cardBorder)
      Spacer(modifier = Modifier.height(14.dp))

      // Detailed Breakdown Rows
      DetailSpecRow(
        icon = Icons.Rounded.DirectionsCar,
        iconTint = accent,
        title = "Ignition-Off Behavior",
        body = spec.whenItLocks,
      )
      Spacer(modifier = Modifier.height(12.dp))
      DetailSpecRow(
        icon = Icons.Rounded.Build,
        iconTint = MaterialTheme.colorScheme.secondary,
        title = "How to Unlock / Release",
        body = spec.howToUnlock,
      )
      Spacer(modifier = Modifier.height(12.dp))
      DetailSpecRow(
        icon = Icons.Rounded.LocalShipping,
        iconTint = MaterialTheme.colorScheme.tertiary,
        title = "Towing & Roadside Note",
        body = spec.towingNote,
      )
      Spacer(modifier = Modifier.height(12.dp))
      val shiftLockInfo = ShiftLockCatalog.resolveFor(spec, selectedYear)
      val shiftLockTint =
        when (shiftLockInfo.method) {
          ShiftLockMethod.CONSOLE_SLOT -> MaterialTheme.colorScheme.tertiary
          ShiftLockMethod.UNDER_BOOT_OR_COLUMN -> MaterialTheme.colorScheme.secondary
          ShiftLockMethod.MANUAL_TETHER -> MaterialTheme.colorScheme.primary
          ShiftLockMethod.ELECTRONIC_ONLY -> semanticColors.conditionalAccent
        }
      Surface(
        modifier = Modifier.fillMaxWidth().testTag("shift_lock_section"),
        shape = MaterialTheme.shapes.medium,
        color = semanticColors.subtleSurface,
        border = BorderStroke(1.dp, shiftLockTint.copy(alpha = 0.4f)),
      ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Rounded.SwapVert,
                contentDescription = null,
                tint = shiftLockTint,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = "Shift-Lock Release (Out of Park)",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
          Surface(
            shape = RoundedCornerShape(50),
            color = shiftLockTint.copy(alpha = 0.16f),
            border = BorderStroke(1.dp, shiftLockTint.copy(alpha = 0.35f)),
          ) {
            Text(
              text = shiftLockInfo.method.badgeLabel,
              style = MaterialTheme.typography.labelSmall,
              color = shiftLockTint,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
          Text(
            text = shiftLockInfo.summary,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          ShiftLockDiagramBanner(
            method = shiftLockInfo.method,
            accentColor = shiftLockTint,
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .background(container.copy(alpha = 0.5f))
            .padding(10.dp)
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Icon(
            imageVector = Icons.Rounded.Info,
            contentDescription = null,
            tint = accent,
            modifier = Modifier.size(16.dp).padding(top = 1.dp),
          )
          Text(
            text = spec.marketNote,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Save to Garage Action Button
      OutlinedButton(
        onClick = onToggleSave,
        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("save_garage_button"),
        shape = MaterialTheme.shapes.medium,
        border =
          BorderStroke(
            1.dp,
            if (isSaved) MaterialTheme.colorScheme.primary else semanticColors.cardBorder,
          ),
        colors =
          ButtonDefaults.outlinedButtonColors(
            containerColor =
              if (isSaved) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
              else MaterialTheme.colorScheme.surface,
            contentColor =
              if (isSaved) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurface,
          ),
      ) {
        Icon(
          imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
          text =
            if (isSaved) stringResource(R.string.saved_in_garage)
            else stringResource(R.string.save_to_garage),
          style = MaterialTheme.typography.labelLarge,
        )
      }
    }
  }
}

@Composable
private fun TrimTogglePill(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val bgColor =
    if (selected) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.surface
  val contentColor =
    if (selected) MaterialTheme.colorScheme.onPrimary
    else MaterialTheme.colorScheme.onSurfaceVariant
  val borderColor =
    if (selected) MaterialTheme.colorScheme.primary
    else SteerLockTheme.colors.cardBorder

  Surface(
    modifier = modifier.height(48.dp).clip(MaterialTheme.shapes.small).clickable(onClick = onClick),
    shape = MaterialTheme.shapes.small,
    color = bgColor,
    border = BorderStroke(1.dp, borderColor),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = contentColor,
        modifier = Modifier.size(16.dp),
      )
      Spacer(modifier = Modifier.size(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = contentColor,
      )
    }
  }
}

@Composable
private fun DetailSpecRow(
  icon: ImageVector,
  iconTint: androidx.compose.ui.graphics.Color,
  title: String,
  body: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(12.dp),
    verticalAlignment = Alignment.Top,
  ) {
    Surface(
      shape = RoundedCornerShape(10.dp),
      color = iconTint.copy(alpha = 0.14f),
      modifier = Modifier.size(34.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = iconTint,
          modifier = Modifier.size(18.dp),
        )
      }
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = body,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
