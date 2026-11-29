package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.model.ShiftLockMethod
import com.example.ui.theme.SteerLockTheme

@DrawableRes
fun ShiftLockMethod.diagramDrawableRes(): Int? =
  when (this) {
    ShiftLockMethod.CONSOLE_SLOT -> R.drawable.img_shift_console_slot
    ShiftLockMethod.UNDER_BOOT_OR_COLUMN -> R.drawable.img_shift_under_boot
    ShiftLockMethod.MANUAL_TETHER -> R.drawable.img_shift_orange_tether
    ShiftLockMethod.ELECTRONIC_ONLY -> null
  }

fun ShiftLockMethod.diagramDescription(): String =
  when (this) {
    ShiftLockMethod.CONSOLE_SLOT ->
      "Console shift-lock release cap next to Park with tool pressing the internal pin"
    ShiftLockMethod.UNDER_BOOT_OR_COLUMN ->
      "Lifted shifter boot and bezel exposing the brake-shift interlock release lever"
    ShiftLockMethod.MANUAL_TETHER ->
      "Open console or dash cover showing the orange Manual Park Release pull tether"
    ShiftLockMethod.ELECTRONIC_ONLY ->
      "Electronic shift-by-wire selector requiring 12V power or wheel skates"
  }

@Composable
fun ShiftLockDiagramBanner(
  method: ShiftLockMethod,
  accentColor: Color,
  modifier: Modifier = Modifier,
) {
  val drawableRes = method.diagramDrawableRes() ?: return
  var showFullDiagram by remember { mutableStateOf(false) }

  Box(
    modifier =
      modifier
        .fillMaxWidth()
        .height(148.dp)
        .clip(MaterialTheme.shapes.medium)
        .clickable { showFullDiagram = true }
        .testTag("shift_lock_diagram_${method.name}"),
  ) {
    Image(
      painter = painterResource(id = drawableRes),
      contentDescription = method.diagramDescription(),
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Crop,
    )
    Surface(
      modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp),
      shape = RoundedCornerShape(50),
      color = Color(0xCC0D1117),
      border = BorderStroke(1.dp, accentColor.copy(alpha = 0.6f)),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.ZoomIn,
          contentDescription = "Enlarge diagram",
          tint = Color.White,
          modifier = Modifier.size(14.dp),
        )
        Text(
          text = "Tap to zoom",
          style = MaterialTheme.typography.labelSmall,
          color = Color.White,
        )
      }
    }
  }

  if (showFullDiagram) {
    ShiftLockZoomDialog(
      method = method,
      accentColor = accentColor,
      onDismiss = { showFullDiagram = false },
    )
  }
}

@Composable
fun ShiftLockZoomDialog(
  method: ShiftLockMethod,
  accentColor: Color,
  onDismiss: () -> Unit,
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = MaterialTheme.shapes.large,
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, SteerLockTheme.colors.cardBorder),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = method.badgeLabel,
            style = MaterialTheme.typography.titleSmall,
            color = accentColor,
          )
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(48.dp).testTag("close_shift_lock_zoom"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Close,
              contentDescription = "Close diagram",
            )
          }
        }
        val drawableRes = method.diagramDrawableRes()
        if (drawableRes != null) {
          Image(
            painter = painterResource(id = drawableRes),
            contentDescription = method.diagramDescription(),
            modifier =
              Modifier.fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(MaterialTheme.shapes.medium)
                .background(Color(0xFF161D26)),
            contentScale = ContentScale.Fit,
          )
        }
        Text(
          text = method.diagramDescription(),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
