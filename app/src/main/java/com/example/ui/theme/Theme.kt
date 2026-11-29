package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
  darkColorScheme(
    primary = AmberIgnition,
    onPrimary = Color(0xFF1F1600),
    primaryContainer = AmberContainerDark,
    onPrimaryContainer = Color(0xFFFDE68A),
    secondary = CyanElectronic,
    onSecondary = Color(0xFF001E2B),
    secondaryContainer = CyanContainerDark,
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = EmeraldUnlocked,
    onTertiary = Color(0xFF002116),
    tertiaryContainer = EmeraldContainerDark,
    onTertiaryContainer = Color(0xFFA7F3D0),
    background = ObsidianAsphalt,
    onBackground = TextPrimaryDark,
    surface = GraphiteDash,
    onSurface = TextPrimaryDark,
    surfaceVariant = SlateConsole,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLowest = ObsidianAsphalt,
    surfaceContainerLow = GraphiteDash,
    surfaceContainer = SlateConsole,
    surfaceContainerHigh = ElevatedSteel,
    outline = HairlineSlate,
    outlineVariant = Color(0xFF283344),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = AmberIgnitionDeep,
    onPrimary = Color.White,
    primaryContainer = AmberContainerLight,
    onPrimaryContainer = Color(0xFF451A03),
    secondary = CyanElectronicDeep,
    onSecondary = Color.White,
    secondaryContainer = CyanContainerLight,
    onSecondaryContainer = Color(0xFF082F49),
    tertiary = EmeraldUnlockedDeep,
    onTertiary = Color.White,
    tertiaryContainer = EmeraldContainerLight,
    onTertiaryContainer = Color(0xFF022C22),
    background = LightAlabaster,
    onBackground = TextPrimaryLight,
    surface = LightPanel,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightConsole,
    onSurfaceVariant = TextSecondaryLight,
    surfaceContainerLowest = LightPanel,
    surfaceContainerLow = LightAlabaster,
    surfaceContainer = LightConsole,
    surfaceContainerHigh = Color(0xFFE2E8F0),
    outline = LightHairline,
    outlineVariant = Color(0xFFE2E8F0),
  )

val SteerLockShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

enum class ThemePreference {
  SYSTEM,
  DARK,
  LIGHT,
}

object SteerLockTheme {
  val colors: SteerLockColors
    @Composable @ReadOnlyComposable get() = LocalSteerLockColors.current
}

@Composable
fun SteerLockTheme(
  themePreference: ThemePreference = ThemePreference.SYSTEM,
  content: @Composable () -> Unit,
) {
  val darkTheme =
    when (themePreference) {
      ThemePreference.SYSTEM -> isSystemInDarkTheme()
      ThemePreference.DARK -> true
      ThemePreference.LIGHT -> false
    }

  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  val semanticColors = if (darkTheme) DarkSteerLockColors else LightSteerLockColors

  CompositionLocalProvider(LocalSteerLockColors provides semanticColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = SteerLockTypography,
      shapes = SteerLockShapes,
      content = content,
    )
  }
}
