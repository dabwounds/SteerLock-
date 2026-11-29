package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Primary Automotive Cockpit Palette
val ObsidianAsphalt = Color(0xFF0D1117)
val GraphiteDash = Color(0xFF161D26)
val SlateConsole = Color(0xFF1E2733)
val ElevatedSteel = Color(0xFF273242)
val HairlineSlate = Color(0xFF334155)

val LightAlabaster = Color(0xFFF4F6F9)
val LightPanel = Color(0xFFFFFFFF)
val LightConsole = Color(0xFFE9EEF5)
val LightHairline = Color(0xFFCBD5E1)

// Brand & Status Accents
val AmberIgnition = Color(0xFFF59E0B)
val AmberIgnitionDeep = Color(0xFFB45309)
val AmberContainerDark = Color(0xFF3A280A)
val AmberContainerLight = Color(0xFFFEF3C7)

val EmeraldUnlocked = Color(0xFF10B981)
val EmeraldUnlockedDeep = Color(0xFF047857)
val EmeraldContainerDark = Color(0xFF083226)
val EmeraldContainerLight = Color(0xFFD1FAE5)

val CyanElectronic = Color(0xFF38BDF8)
val CyanElectronicDeep = Color(0xFF0369A1)
val CyanContainerDark = Color(0xFF0B2B3F)
val CyanContainerLight = Color(0xFFE0F2FE)

val VioletConditional = Color(0xFFA78BFA)
val VioletConditionalDeep = Color(0xFF6D28D9)
val VioletContainerDark = Color(0xFF281B45)
val VioletContainerLight = Color(0xFFEDE9FE)

val TextPrimaryDark = Color(0xFFF1F5F9)
val TextSecondaryDark = Color(0xFF94A3B8)
val TextPrimaryLight = Color(0xFF0F172A)
val TextSecondaryLight = Color(0xFF475569)

@Immutable
data class SteerLockColors(
  val mechLockAccent: Color,
  val mechLockContainer: Color,
  val mechLockOnContainer: Color,
  val elecLockAccent: Color,
  val elecLockContainer: Color,
  val elecLockOnContainer: Color,
  val unlockedAccent: Color,
  val unlockedContainer: Color,
  val unlockedOnContainer: Color,
  val conditionalAccent: Color,
  val conditionalContainer: Color,
  val conditionalOnContainer: Color,
  val cardBorder: Color,
  val subtleSurface: Color,
)

val DarkSteerLockColors =
  SteerLockColors(
    mechLockAccent = AmberIgnition,
    mechLockContainer = AmberContainerDark,
    mechLockOnContainer = Color(0xFFFDE68A),
    elecLockAccent = CyanElectronic,
    elecLockContainer = CyanContainerDark,
    elecLockOnContainer = Color(0xFFBAE6FD),
    unlockedAccent = EmeraldUnlocked,
    unlockedContainer = EmeraldContainerDark,
    unlockedOnContainer = Color(0xFFA7F3D0),
    conditionalAccent = VioletConditional,
    conditionalContainer = VioletContainerDark,
    conditionalOnContainer = Color(0xFFDDD6FE),
    cardBorder = HairlineSlate,
    subtleSurface = SlateConsole,
  )

val LightSteerLockColors =
  SteerLockColors(
    mechLockAccent = AmberIgnitionDeep,
    mechLockContainer = AmberContainerLight,
    mechLockOnContainer = Color(0xFF78350F),
    elecLockAccent = CyanElectronicDeep,
    elecLockContainer = CyanContainerLight,
    elecLockOnContainer = Color(0xFF0C4A6E),
    unlockedAccent = EmeraldUnlockedDeep,
    unlockedContainer = EmeraldContainerLight,
    unlockedOnContainer = Color(0xFF064E3B),
    conditionalAccent = VioletConditionalDeep,
    conditionalContainer = VioletContainerLight,
    conditionalOnContainer = Color(0xFF4C1D95),
    cardBorder = LightHairline,
    subtleSurface = LightConsole,
  )

val LocalSteerLockColors = staticCompositionLocalOf { DarkSteerLockColors }
