package com.example

import com.example.data.VehicleCatalog
import com.example.model.LockBehavior
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VehicleCatalogTest {

  @Test
  fun `every manufacturer has at least one vehicle spec and unique ids`() {
    assertTrue(VehicleCatalog.manufacturers.size >= 27)
    val allIds = VehicleCatalog.specs.map { it.id }
    assertEquals("Duplicate spec IDs found", allIds.size, allIds.toSet().size)
    for (brand in VehicleCatalog.manufacturers) {
      val specs = VehicleCatalog.specsForManufacturer(brand.name)
      assertFalse("Expected specs for ${brand.name}", specs.isEmpty())
      val years = VehicleCatalog.yearsForManufacturer(brand.name)
      assertFalse("Expected years for ${brand.name}", years.isEmpty())
    }
  }

  @Test
  fun `trim dependent specs define both key and push-start outcomes`() {
    val trimSpecs = VehicleCatalog.specs.filter { it.lockBehavior == LockBehavior.TRIM_DEPENDENT }
    assertTrue(trimSpecs.isNotEmpty())
    for (spec in trimSpecs) {
      assertNotNull("Missing keyTrimBehavior for ${spec.id}", spec.keyTrimBehavior)
      assertNotNull("Missing pushStartBehavior for ${spec.id}", spec.pushStartBehavior)
    }
  }

  @Test
  fun `toyota and honda catalogs include full model lineups`() {
    val toyota2024Models = VehicleCatalog.specsForManufacturerAndYear("Toyota", 2024).map { it.model }
    for (expected in listOf("Camry", "Corolla", "RAV4", "Highlander", "4Runner", "Tacoma", "Tundra", "Sienna", "Prius")) {
      assertTrue("Missing Toyota $expected", toyota2024Models.any { it.contains(expected) })
    }

    val honda2024Models = VehicleCatalog.specsForManufacturerAndYear("Honda", 2024).map { it.model }
    for (expected in listOf("Civic", "Accord", "CR-V", "HR-V", "Pilot", "Passport", "Odyssey", "Ridgeline", "Prologue")) {
      assertTrue("Missing Honda $expected", honda2024Models.any { it.contains(expected) })
    }

    val civic = VehicleCatalog.specsForManufacturerAndYear("Honda", 2024).first { it.model == "Civic" }
    assertEquals(LockBehavior.DOES_NOT_LOCK, civic.lockBehavior)
  }

  @Test
  fun `jeep wrangler transition between jk and jl is accurate`() {
    val jkSpecs = VehicleCatalog.specsForManufacturerAndYear("Jeep", 2015)
    val jkWrangler = jkSpecs.firstOrNull { it.model == "Wrangler" }
    assertEquals(LockBehavior.LOCKS_MECHANICALLY, jkWrangler?.lockBehavior)

    val jlSpecs = VehicleCatalog.specsForManufacturerAndYear("Jeep", 2023)
    val jlWrangler = jlSpecs.firstOrNull { it.model.contains("Wrangler") }
    assertEquals(LockBehavior.DOES_NOT_LOCK, jlWrangler?.lockBehavior)
  }

  @Test
  fun `every spec resolves valid shift lock release information`() {
    for (spec in VehicleCatalog.specs) {
      val shiftLock = com.example.data.ShiftLockCatalog.resolveFor(spec)
      assertTrue("Empty shift lock summary for ${spec.id}", shiftLock.summary.isNotBlank())
    }
    val wranglerJl = VehicleCatalog.findById("jeep_wrangler_2018_2026")!!
    assertEquals(
      com.example.model.ShiftLockMethod.MANUAL_TETHER,
      com.example.data.ShiftLockCatalog.resolveFor(wranglerJl).method,
    )
    val tesla = VehicleCatalog.findById("tesla_all_2012_2026")!!
    assertEquals(
      com.example.model.ShiftLockMethod.ELECTRONIC_ONLY,
      com.example.data.ShiftLockCatalog.resolveFor(tesla).method,
    )
    assertTrue(VehicleCatalog.specsForManufacturer("Dodge").isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturer("Ram").isEmpty())
    assertTrue(VehicleCatalog.specsForManufacturer("Cadillac").isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturer("Chrysler").isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturer("Acura").isNotEmpty())

    val dart = VehicleCatalog.specsForManufacturerAndYear("Dodge", 2015).firstOrNull { it.model == "Dart" }
    assertNotNull(dart)
    assertEquals(LockBehavior.DOES_NOT_LOCK, dart?.lockBehavior)

    val journey = VehicleCatalog.specsForManufacturerAndYear("Dodge", 2018).firstOrNull { it.model == "Journey" }
    assertNotNull(journey)
    assertEquals(LockBehavior.DOES_NOT_LOCK, journey?.lockBehavior)

    val chevySpecs = VehicleCatalog.specsForManufacturer("Chevrolet")
    assertTrue(chevySpecs.size >= 18)
    val colorado2021 = VehicleCatalog.specsForManufacturerAndYear("Chevrolet", 2021).firstOrNull { it.model == "Colorado" }
    assertEquals(LockBehavior.LOCKS_MECHANICALLY, colorado2021?.lockBehavior)
    val colorado2024 = VehicleCatalog.specsForManufacturerAndYear("Chevrolet", 2024).firstOrNull { it.model == "Colorado" }
    assertEquals(LockBehavior.DOES_NOT_LOCK, colorado2024?.lockBehavior)

    val ridgeline2006 = VehicleCatalog.specsForManufacturerAndYear("Honda", 2006).firstOrNull { it.model == "Ridgeline" }
    assertNotNull(ridgeline2006)
    assertEquals(LockBehavior.LOCKS_MECHANICALLY, ridgeline2006?.lockBehavior)
    assertEquals(
      com.example.model.ShiftLockMethod.CONSOLE_SLOT,
      com.example.data.ShiftLockCatalog.resolveFor(ridgeline2006!!, 2006).method,
    )

    val ridgeline2018 = VehicleCatalog.specsForManufacturerAndYear("Honda", 2018).firstOrNull { it.model == "Ridgeline" }
    assertNotNull(ridgeline2018)
    assertEquals(
      com.example.model.ShiftLockMethod.CONSOLE_SLOT,
      com.example.data.ShiftLockCatalog.resolveFor(ridgeline2018!!, 2018).method,
    )
    val ridgeline2024 = VehicleCatalog.specsForManufacturerAndYear("Honda", 2024).firstOrNull { it.model == "Ridgeline" }
    assertNotNull(ridgeline2024)
    assertEquals(
      com.example.model.ShiftLockMethod.ELECTRONIC_ONLY,
      com.example.data.ShiftLockCatalog.resolveFor(ridgeline2024!!, 2024).method,
    )
    val accord2024 = VehicleCatalog.specsForManufacturerAndYear("Honda", 2024).firstOrNull { it.model == "Accord" }
    assertNotNull(accord2024)
    assertEquals(
      com.example.model.ShiftLockMethod.CONSOLE_SLOT,
      com.example.data.ShiftLockCatalog.resolveFor(accord2024!!, 2024).method,
    )
  }

  @Test
  fun `classic older models and year transitions resolve accurately with no orphaned shift lock keys`() {
    val allSpecIds = VehicleCatalog.specs.map { it.id }.toSet()
    for (key in com.example.data.ShiftLockCatalog.explicitBySpecId.keys) {
      assertTrue("Orphaned explicit ShiftLockCatalog key: $key", key in allSpecIds)
    }
    for (key in com.example.data.extraShiftLockEntries.keys) {
      assertTrue("Orphaned extraShiftLockEntries key: $key", key in allSpecIds)
    }

    // Classic 1970s-1990s availability across core brands
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Chevrolet", 1978).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Ford", 1982).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Dodge", 1985).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Jeep", 1988).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Toyota", 1987).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Honda", 1988).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("BMW", 1986).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Mercedes-Benz", 1986).isNotEmpty())
    assertTrue(VehicleCatalog.specsForManufacturerAndYear("Volvo", 1984).isNotEmpty())

    // Prius transition: 2002 (XW10 column slot) vs 2020 (electronic only)
    val prius2002 = VehicleCatalog.specsForManufacturerAndYear("Toyota", 2002).first { it.model == "Prius" }
    assertEquals(
      com.example.model.ShiftLockMethod.CONSOLE_SLOT,
      com.example.data.ShiftLockCatalog.resolveFor(prius2002, 2002).method,
    )
    val prius2020 = VehicleCatalog.specsForManufacturerAndYear("Toyota", 2020).first { it.model == "Prius" }
    assertEquals(
      com.example.model.ShiftLockMethod.ELECTRONIC_ONLY,
      com.example.data.ShiftLockCatalog.resolveFor(prius2020, 2020).method,
    )

    // Mercedes E-Class transition: 2006 (W211 console flap) vs 2014 (DIRECT SELECT stalk)
    val eClass2006 = VehicleCatalog.specsForManufacturerAndYear("Mercedes-Benz", 2006).first { it.model.contains("E-Class") }
    assertEquals(
      com.example.model.ShiftLockMethod.CONSOLE_SLOT,
      com.example.data.ShiftLockCatalog.resolveFor(eClass2006, 2006).method,
    )
    val eClass2014 = VehicleCatalog.specsForManufacturerAndYear("Mercedes-Benz", 2014).first { it.model.contains("E-Class") }
    assertEquals(
      com.example.model.ShiftLockMethod.ELECTRONIC_ONLY,
      com.example.data.ShiftLockCatalog.resolveFor(eClass2014, 2014).method,
    )
  }
}
