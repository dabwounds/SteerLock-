package com.example.model

enum class LockBehavior(
  val title: String,
  val shortBadge: String,
  val locksWhenOff: Boolean?,
) {
  LOCKS_MECHANICALLY(
    title = "Steering Wheel Locks (Mechanical)",
    shortBadge = "LOCKS • MECH",
    locksWhenOff = true,
  ),
  LOCKS_ELECTRONICALLY(
    title = "Steering Wheel Locks (Electronic ESL)",
    shortBadge = "LOCKS • ESL",
    locksWhenOff = true,
  ),
  DOES_NOT_LOCK(
    title = "Steering Wheel Does Not Lock",
    shortBadge = "NO LOCK",
    locksWhenOff = false,
  ),
  TRIM_DEPENDENT(
    title = "Depends on Ignition Type",
    shortBadge = "TRIM VARIES",
    locksWhenOff = null,
  ),
}

enum class IgnitionType(val label: String) {
  KEY_BLADE("Turn-Key Blade"),
  PUSH_BUTTON("Push-Button Start"),
  SMART_FOB_SLOT("Fob Slot / Rotary"),
  KEYLESS_CARD_PHONE("Key Card / Phone Key"),
}

enum class ShiftLockMethod(val badgeLabel: String) {
  CONSOLE_SLOT("Console Override Slot"),
  UNDER_BOOT_OR_COLUMN("Under Shifter Trim / Column"),
  MANUAL_TETHER("Orange Park-Release Tether"),
  ELECTRONIC_ONLY("Electronic Only (No Manual Pin)"),
}

data class ShiftLockInfo(
  val method: ShiftLockMethod,
  val summary: String,
)

data class ManufacturerInfo(
  val name: String,
  val country: String,
  val badgeCode: String,
  val eraSummary: String,
)

data class VehicleLockSpec(
  val id: String,
  val manufacturer: String,
  val model: String,
  val generation: String,
  val startYear: Int,
  val endYear: Int,
  val lockBehavior: LockBehavior,
  val ignitionTypes: List<IgnitionType>,
  val keyTrimBehavior: LockBehavior? = null,
  val pushStartBehavior: LockBehavior? = null,
  val whenItLocks: String,
  val howToUnlock: String,
  val towingNote: String,
  val marketNote: String = "North American / global core spec; regional immobilizer regulations (e.g., EU Thatcham) may add an ESL on select exports.",
) {
  fun yearRangeLabel(): String = if (startYear == endYear) "$startYear" else "$startYear–$endYear"
}

data class SavedVehicleEntry(
  val specId: String,
  val selectedYear: Int,
)
