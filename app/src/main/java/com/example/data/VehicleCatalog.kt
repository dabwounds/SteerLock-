package com.example.data

import com.example.model.ManufacturerInfo
import com.example.model.VehicleLockSpec

object VehicleCatalog {
  val manufacturers: List<ManufacturerInfo> = ManufacturersList

  val specs: List<VehicleLockSpec> =
    CatalogToyotaLexus +
      CatalogHondaAcura +
      CatalogFordLincoln +
      CatalogGm +
      CatalogStellantis +
      CatalogEuro +
      CatalogAsianEv

  val minYear: Int = specs.minOf { it.startYear }
  val maxYear: Int = specs.maxOf { it.endYear }

  fun getManufacturerInfo(name: String): ManufacturerInfo? =
    manufacturers.firstOrNull { it.name.equals(name, ignoreCase = true) }

  fun specsForManufacturer(manufacturer: String): List<VehicleLockSpec> =
    specs
      .filter { it.manufacturer.equals(manufacturer, ignoreCase = true) }
      .sortedWith(compareBy<VehicleLockSpec> { it.model }.thenByDescending { it.endYear })

  fun yearsForManufacturer(manufacturer: String): List<Int> {
    val brandSpecs = specsForManufacturer(manufacturer)
    if (brandSpecs.isEmpty()) return emptyList()
    val years = sortedSetOf<Int>(compareByDescending { it })
    for (spec in brandSpecs) {
      for (y in spec.startYear..spec.endYear) {
        years.add(y)
      }
    }
    return years.toList()
  }

  fun specsForManufacturerAndYear(manufacturer: String, year: Int): List<VehicleLockSpec> =
    specs
      .filter {
        it.manufacturer.equals(manufacturer, ignoreCase = true) && year in it.startYear..it.endYear
      }
      .sortedBy { it.model }

  fun findById(id: String): VehicleLockSpec? = specs.firstOrNull { it.id == id }
}
