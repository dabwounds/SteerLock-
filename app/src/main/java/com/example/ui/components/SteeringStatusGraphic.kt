package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.LockBehavior
import com.example.ui.theme.SteerLockTheme

@Composable
fun behaviorVisualTokens(behavior: LockBehavior): Triple<Color, Color, Color> {
  val colors = SteerLockTheme.colors
  return when (behavior) {
    LockBehavior.LOCKS_MECHANICALLY ->
      Triple(colors.mechLockAccent, colors.mechLockContainer, colors.mechLockOnContainer)
    LockBehavior.LOCKS_ELECTRONICALLY ->
      Triple(colors.elecLockAccent, colors.elecLockContainer, colors.elecLockOnContainer)
    LockBehavior.DOES_NOT_LOCK ->
      Triple(colors.unlockedAccent, colors.unlockedContainer, colors.unlockedOnContainer)
    LockBehavior.TRIM_DEPENDENT ->
      Triple(
        colors.conditionalAccent,
        colors.conditionalContainer,
        colors.conditionalOnContainer,
      )
  }
}

@Composable
fun SteeringWheelStatusGauge(
  behavior: LockBehavior,
  modifier: Modifier = Modifier,
  size: Dp = 84.dp,
) {
  val (targetAccent, targetContainer, _) = behaviorVisualTokens(behavior)
  val accentColor by
    animateColorAsState(
      targetValue = targetAccent,
      animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
      label = "gauge_accent",
    )
  val containerColor by
    animateColorAsState(
      targetValue = targetContainer,
      animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
      label = "gauge_container",
    )
  val targetAngle =
    when (behavior) {
      LockBehavior.LOCKS_MECHANICALLY -> -28f
      LockBehavior.LOCKS_ELECTRONICALLY -> -18f
      LockBehavior.DOES_NOT_LOCK -> 0f
      LockBehavior.TRIM_DEPENDENT -> -12f
    }
  val animatedAngle by
    animateFloatAsState(
      targetValue = targetAngle,
      animationSpec = spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessLow),
      label = "wheel_angle",
    )

  Box(
    modifier =
      modifier
        .size(size)
        .clip(CircleShape)
        .background(containerColor)
        .border(1.5.dp, accentColor.copy(alpha = 0.45f), CircleShape),
    contentAlignment = Alignment.Center,
  ) {
    Canvas(modifier = Modifier.size(size * 0.78f)) {
      val strokePx = this.size.minDimension * 0.11f
      val radius = (this.size.minDimension - strokePx) / 2f
      val center = Offset(this.size.width / 2f, this.size.height / 2f)

      // Outer steering lock status arc
      drawArc(
        color = accentColor.copy(alpha = 0.25f),
        startAngle = 0f,
        sweepAngle = 360f,
        useCenter = false,
        topLeft = Offset(strokePx / 2f, strokePx / 2f),
        size = Size(this.size.width - strokePx, this.size.height - strokePx),
        style = Stroke(width = strokePx * 0.35f),
      )

      rotate(degrees = animatedAngle, pivot = center) {
        // Steering wheel rim
        drawCircle(
          color = accentColor,
          radius = radius * 0.84f,
          center = center,
          style = Stroke(width = strokePx),
        )
        // Left spoke
        drawLine(
          color = accentColor,
          start = Offset(center.x - radius * 0.82f, center.y),
          end = Offset(center.x - radius * 0.22f, center.y),
          strokeWidth = strokePx * 0.78f,
          cap = StrokeCap.Round,
        )
        // Right spoke
        drawLine(
          color = accentColor,
          start = Offset(center.x + radius * 0.22f, center.y),
          end = Offset(center.x + radius * 0.82f, center.y),
          strokeWidth = strokePx * 0.78f,
          cap = StrokeCap.Round,
        )
        // Bottom spoke
        drawLine(
          color = accentColor,
          start = Offset(center.x, center.y + radius * 0.22f),
          end = Offset(center.x, center.y + radius * 0.82f),
          strokeWidth = strokePx * 0.78f,
          cap = StrokeCap.Round,
        )
        // Center hub
        drawCircle(
          color = accentColor,
          radius = radius * 0.26f,
          center = center,
        )
      }

      // Lock pin notch indicator at 12 o'clock when locked
      if (behavior.locksWhenOff != false) {
        drawCircle(
          color = accentColor,
          radius = strokePx * 0.36f,
          center = Offset(center.x, strokePx * 0.45f),
        )
      }
    }
  }
}

@Composable
fun LockStatusBadge(
  behavior: LockBehavior,
  modifier: Modifier = Modifier,
) {
  val (accent, container, onContainer) = behaviorVisualTokens(behavior)
  val icon =
    when (behavior) {
      LockBehavior.LOCKS_MECHANICALLY -> Icons.Rounded.Lock
      LockBehavior.LOCKS_ELECTRONICALLY -> Icons.Rounded.ElectricBolt
      LockBehavior.DOES_NOT_LOCK -> Icons.Rounded.LockOpen
      LockBehavior.TRIM_DEPENDENT -> Icons.Rounded.Tune
    }

  Row(
    modifier =
      modifier
        .clip(RoundedCornerShape(50))
        .background(container)
        .border(1.dp, accent.copy(alpha = 0.4f), RoundedCornerShape(50))
        .padding(horizontal = 10.dp, vertical = 5.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(5.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = accent,
      modifier = Modifier.size(14.dp),
    )
    Text(
      text = behavior.shortBadge,
      style = MaterialTheme.typography.labelSmall,
      color = onContainer,
      fontWeight = FontWeight.Bold,
    )
  }
}
