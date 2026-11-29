package com.example.data

import com.example.model.ShiftLockInfo
import com.example.model.ShiftLockMethod
import com.example.model.VehicleLockSpec

object ShiftLockCatalog {

  fun resolveFor(spec: VehicleLockSpec, year: Int = spec.endYear): ShiftLockInfo =
    resolveByYearTransition(spec.id, year)
      ?: explicitBySpecId[spec.id]
      ?: extraShiftLockEntries[spec.id]
      ?: fallbackForManufacturer(spec.manufacturer)

  private fun resolveByYearTransition(specId: String, year: Int): ShiftLockInfo? =
    when (specId) {
      "honda_ridgeline_2006_2014" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1st-gen Ridgelines use a column-mounted automatic shifter with a small shift-lock release slot on the right side of the steering column shroud—pop off the tiny cap and press inside with a key tip while pulling to Neutral.",
        )
      "honda_ridgeline_2017_2019" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pry off the small rectangular 'SHIFT LOCK' cap next to Park on the center console and push down inside with a key tip or small screwdriver while shifting to Neutral.",
        )
      "honda_ridgeline_2020_2026" ->
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "9-speed push-button shifters have NO manual cabin override slot. Supply 12V power to enter Neutral hold mode, or use wheel skates (2006–2019 Ridgelines have a release slot).",
        )
      "honda_accord_2018_2022" ->
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2.0T & Hybrid push-button gear selectors have NO console shift-lock slot (requires 12V power or skates). Note: 1.5T CVT trims use a mechanical lever with a console slot beside Park.",
        )
      "honda_accord_2023_2026" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "11th-gen Accords (gas & Hybrid) use a traditional console shift lever with a small snap-off 'SHIFT LOCK' cover cap beside Park—pry open and press down while moving to Neutral.",
        )
      "honda_pilot_2016_2026" ->
        if (year <= 2020) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "6-speed automatic trims (LX/EX/EX-L) feature a small 'SHIFT LOCK' cap beside Park on the console bezel. Touring/Elite 9-speed push-button trims have no manual cabin pin and require 12V power.",
          )
        } else {
          null
        }
      "honda_insight_2000_2022" ->
        if (year <= 2014) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2000–2006 ZE1 & 2010–2014 ZE2 Insights have a small 'SHIFT LOCK' cover cap beside Park on the console bezel—pry open and press down inside while shifting to Neutral.",
          )
        } else {
          null
        }
      "acura_tl_tlx_1996_2026" ->
        if (year <= 2014) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "1996–2014 TL & RL console levers feature a removable 'SHIFT LOCK' cover cap/slot right beside Park—press down inside while pulling to Neutral.",
          )
        } else {
          null
        }
      "acura_rdx_2007_2026" ->
        if (year <= 2018) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2007–2018 RDX lever shifters have a small snap-off 'SHIFT LOCK' slot cap beside Park on the console bezel.",
          )
        } else {
          null
        }
      "acura_mdx_slx_1996_2026" ->
        if (year <= 2015) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "1996–1999 SLX & 2001–2015 MDX lever shifters have a removable 'SHIFT LOCK' cover next to Park—press down inside while pulling to Neutral.",
          )
        } else {
          null
        }
      "toyota_prius_2001_2026" ->
        if (year <= 2003) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2001–2003 XW10 Prius uses a mechanical column shifter with a small shift-lock release cap on the upper right side of the steering column shroud.",
          )
        } else {
          null
        }
      "lexus_rx_es_2007_2026" ->
        if (year <= 2022) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "1999–2022 Lexus RX models use a mechanical console lever with a small 'SHIFT LOCK' cap beside Park—pop off and press down while shifting to N.",
          )
        } else {
          null
        }
      "lexus_nx_ux_tx_2015_2026" ->
        if (year <= 2021) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2015–2021 NX and UX mechanical console shifters have a small snap-off 'SHIFT LOCK' cap near Park.",
          )
        } else {
          null
        }
      "ford_escape_2013_2026" ->
        if (year <= 2019) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Unclip the side console trim panel next to the shifter assembly to press the white brake-shift interlock release latch while pulling to Neutral.",
          )
        } else {
          null
        }
      "ford_edge_2007_2024" ->
        if (year <= 2018) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Lift the shifter bezel or side console access panel to reach and depress the white manual shift-lock release tab.",
          )
        } else {
          null
        }
      "ford_explorer_2011_2026" ->
        if (year <= 2019) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Remove the small console side trim panel or lift the shifter bezel to press the white brake-shift interlock release lever.",
          )
        } else {
          null
        }
      "ford_expedition_1997_2026" ->
        if (year <= 2017) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "1997–2002 column-shift models: remove the lower steering column access plug (or turn key to ACC). 2003–2017 console-shift models: lift the shifter trim bezel to press the white interlock latch.",
          )
        } else {
          null
        }
      "lincoln_navigator_1998_2026" ->
        if (year <= 2017) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "1998–2006 column-shift & 2007–2017 console-lever Navigators have an interlock release under the steering column access plug or beneath the shifter bezel.",
          )
        } else {
          null
        }
      "chevy_silverado_2019_2026", "gmc_sierra_2014_2026" ->
        if (year <= 2021) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Mechanical column shifter relies on ACC key/ignition power or disconnecting the lower shift cable at the transmission bracket underneath if unpowered.",
          )
        } else {
          null
        }
      "chevy_tahoe_2015_2026", "gmc_yukon_2015_2026", "cadillac_escalade_2002_2026" ->
        if (year <= 2020) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Mechanical column shifter relies on turning the key to ACC (or disconnecting the transmission linkage underneath if 12V power is dead).",
          )
        } else {
          null
        }
      "chevy_equinox_2005_2026" ->
        if (year <= 2024) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Unclip and lift the shifter bezel/boot trim ring to press the white manual shift-lock release tab on the shifter housing.",
          )
        } else {
          null
        }
      "chevy_traverse_2009_2026" ->
        if (year <= 2023) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Pop off the small access cap or lift the shifter trim bezel to press the white brake-shift interlock tab on the side of the shifter.",
          )
        } else {
          null
        }
      "gmc_acadia_terrain_2007_2026" ->
        if (year <= 2017) {
          ShiftLockInfo(
            method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
            summary =
              "Lift the shifter bezel/boot trim to depress the white manual brake-shift interlock release lever.",
          )
        } else {
          null
        }
      "mb_eclass_2003_2016" ->
        if (year <= 2009) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2003–2009 W211 E-Class console shifters have a hidden release lever under a small flap at the rear of the PRND bezel (1998–2005 W163 ML has a small slot beside D).",
          )
        } else {
          null
        }
      "nissan_rogue_2008_2026" ->
        if (year <= 2020) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "Pop off the small rectangular 'SHIFT LOCK' cap near Park on the console bezel and press down inside with a key tip while shifting to Neutral.",
          )
        } else {
          ShiftLockInfo(
            method = ShiftLockMethod.ELECTRONIC_ONLY,
            summary =
              "T33 Rogue electronic shifter has NO manual cabin release pin—supply 12V power to shift to Neutral or use flatbed wheel skates.",
          )
        }
      "toyota_chr_bz4x_crown_2018_2026" ->
        if (year <= 2022) {
          ShiftLockInfo(
            method = ShiftLockMethod.CONSOLE_SLOT,
            summary =
              "2018–2022 C-HR has a small 'SHIFT LOCK' cover cap beside Park on the center console—pry open and press down inside while moving to Neutral.",
          )
        } else {
          null
        }
      else -> null
    }

  internal val explicitBySpecId: Map<String, ShiftLockInfo> =
    mapOf(
      // Toyota & Lexus (Classic & Modern)
      "toyota_corolla_tercel_1987_1997" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1992–1997 automatic trims have a small 'SHIFT LOCK' cover button beside Park on the console bezel (pre-1992 automatics lack brake-shift interlock and shift once key turns to ACC).",
        ),
      "toyota_camry_1987_1996" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1992–1996 Camrys have a small 'SHIFT LOCK' release cap beside Park on the console bezel (1987–1991 models generally shift out of Park when the key is turned to ACC).",
        ),
      "toyota_avalon_1995_2022" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Column-shift 1995–2004 Avalons have a shift-lock release button on the upper steering column shroud; 2005–2022 console shifters have a snap-off 'SHIFT LOCK' cap beside Park.",
        ),
      "toyota_prius_2001_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2004–2026 electronic shift-by-wire joysticks have NO manual shift-lock slot and require 12V power or skates. (2001–2003 XW10 Prius has a column shift-lock cap).",
        ),
      "toyota_rav4_1996_2005" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Floor-console automatics have a small 'SHIFT LOCK' cap beside Park (column-shift XA20 trims have a release plug on the right side of the steering column shroud).",
        ),
      "toyota_4runner_1984_2002" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1992–2002 automatic 4Runners feature a small 'SHIFT LOCK' release cap beside Park on the console bezel (pre-1992 trucks shift out of Park with key in ACC).",
        ),
      "toyota_pickup_tacoma_1984_2004" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1995–2004 automatic Tacomas have a small 'SHIFT LOCK' button/cap near Park (1992–1995 Pickups have a column/console button; pre-1992 shifts directly in ACC).",
        ),
      "toyota_t100_tundra_1993_2006" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1993–1998 T100 & 2000–2006 column-shift Tundras have a shift-lock release cap on the upper steering column shroud; floor-console models have a cap beside Park.",
        ),
      "toyota_tacoma_2024_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Automatic trims have a small shift-lock override cap beside the gear selector on the center console. Pry off the cover and press the button down with a small tool while shifting to Neutral.",
        ),
      "toyota_highlander_2014_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Gas Highlanders feature a small snap-off 'SHIFT LOCK' cap near Park on the console bezel. (2023+ Hybrid MAX / electronic monostable shifters have no manual pin and need 12V power).",
        ),
      "toyota_grand_highlander_2024_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Gas/base trims with mechanical console levers have a small shift-lock release cap near 'P'; Hybrid MAX electronic shifters have NO manual pin and require 12V power or skates.",
        ),
      "toyota_chr_bz4x_crown_2018_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "bZ4X rotary dial & Crown electronic shifter have NO manual override pin (use 12V power + Neutral hold or skates). 2018–2022 C-HR has a console shift-lock cap beside Park.",
        ),
      "toyota_previa_sienna_1991_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Previa & 1998–2003 Siennas have a column shift-lock release cap on the steering shroud; 2004–2026 Siennas (including Hybrid) have a snap-off 'SHIFT LOCK' cap beside the dash/console lever.",
        ),
      "toyota_4runner_2010_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "5th & 6th-gen automatic 4Runners feature a removable 'SHIFT LOCK' cap next to Park on the center console—pry open and press down inside while pulling to Neutral.",
        ),
      "toyota_tundra_2007_2021" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Console-shift Tundras have a snap-off shift-lock cap near 'P'. Column-shift trucks have a small access plug on the upper/right steering column shroud.",
        ),
      "toyota_tundra_2022_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pop off the small rectangular 'SHIFT LOCK' cover cap located directly above/left of the console shifter gate and press the release button down while shifting to N.",
        ),
      "lexus_ls_es_gs_sc_1990_2005" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pop off the small 'SHIFT LOCK' cover cap beside Park on the console bezel and press down inside while moving to Neutral.",
        ),
      "lexus_es_2006_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "All 2006–2026 ES sedans use a mechanical console lever with a small snap-off 'SHIFT LOCK' cap beside Park—pry open and press down while pulling to Neutral.",
        ),
      "lexus_rx_es_2007_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2023+ RX electronic shift-by-wire has NO manual cabin release pin (requires 12V power or skates). 1999–2022 RX lever shifters have a small shift-lock cap beside Park.",
        ),
      "lexus_nx_ux_tx_2015_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2022+ NX & TX electronic shifters have NO manual override pin—requires 12V jump power or dollies. (2015–2021 NX and UX mechanical levers have a small console slot beside P).",
        ),

      // Honda & Acura (Classic & Modern)
      "honda_civic_1988_1995" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1990–1995 automatic Civics/CRXs have a vertical shift-lock key slot beside Park on the console bezel—insert the ignition key blade straight down while shifting to Neutral (pre-1990 shifts in ACC).",
        ),
      "honda_accord_1986_1997" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1990–1997 Accords & Preludes have a small vertical shift-lock key slot beside Park—insert the key blade straight down while shifting to Neutral (pre-1990 shifts in ACC).",
        ),
      "honda_crv_1997_2001" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Column-mounted automatic lever features a small shift-lock key slot on the right side of the steering column shroud beside the stalk—insert key blade and pull to Neutral.",
        ),
      "honda_passport_1994_2002" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Floor-console automatic shifter has a small snap-off shift-lock release button/cap next to Park on the console bezel.",
        ),
      "honda_odyssey_1995_1998" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1st-gen column shifter has a small shift-lock key slot on the right side of the steering column shroud—insert key blade while moving lever to Neutral.",
        ),
      "honda_pilot_2016_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "9-speed/10-speed push-button shifters have no manual shift-lock slot in the cabin. Connect 12V power to select Neutral, or use wheel dollies/skates (6-speed lever trims use a console slot).",
        ),
      "honda_odyssey_2018_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Push-button electronic gear selector has NO manual cabin override slot. Requires 12V power to put in Neutral hold, or use flatbed wheel skates.",
        ),
      "honda_passport_2019_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Push-button 9-speed/10-speed gear selector has NO manual shift-lock key slot—connect 12V power for Neutral hold or use wheel dollies.",
        ),
      "honda_insight_2000_2022" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2019–2022 push-button hybrid Insights have NO manual override slot (requires 12V power or skates). 2000–2014 lever Insights have a console slot beside P.",
        ),
      "honda_prologue_2024_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Electronic steering-column stalk has NO manual shift-lock pin. Requires 12V battery power to select Neutral (auto-parks on exit), or use wheel dollies.",
        ),
      "acura_integra_legend_1986_2006" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "1990–2006 automatic Integra/RSX/Legend/CL models have a small shift-lock key slot/cap right beside Park on the center console bezel.",
        ),
      "acura_tl_tlx_1996_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2015+ V6/all 2021+ TLX push-button gear selectors have NO manual override slot (needs 12V power or skates). 1996–2014 TL/RL & 4-cyl 2015–2020 TLX levers have a console slot.",
        ),
      "acura_rdx_2007_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2019+ 10-speed push-button RDX has NO manual shift-lock slot—requires 12V power or skates. 2007–2018 mechanical lever RDX models have a console release slot.",
        ),
      "acura_mdx_slx_1996_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2016+ push-button MDX shifters have NO manual override slot (requires 12V power or dollies). 1996–1999 SLX & 2001–2015 MDX lever shifters have a console slot beside Park.",
        ),
      "acura_zdx_2024_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Electronic column-stalk EV selector has NO mechanical shift-lock pin. Connect 12V power or use wheel skates.",
        ),

      // Ford & Lincoln (Classic & Modern)
      "ford_f150_bronco_1980_1996" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Pre-1992 trucks shift out of Park when the key turns to ACC (no brake interlock); 1992–1996 column shifters rely on key in ACC or disconnecting the lower transmission linkage.",
        ),
      "ford_f150_1997_2014" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Column-shift trucks: remove the lower steering column shroud or access plug to depress the white brake-shift interlock tab. Console-shift trucks: pop the small cover on the shifter bezel.",
        ),
      "ford_f150_2015_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Column-shift trims: access the white interlock release inside the lower steering column cover. Console-shift trims: unclip the left/front shifter trim panel to push the white/yellow release latch.",
        ),
      "ford_superduty_1999_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Column-shifter trucks: pop the small oval access plug on the underside of the steering column shroud and press the white/orange brake-shift interlock tab upward while shifting to N.",
        ),
      "ford_ranger_1983_1997" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "1992–1997 column-shift Rangers rely on key in ACC (or lower column access plug/linkage); pre-1992 Rangers shift out of Park directly once key turns to ACC.",
        ),
      "ford_ranger_1998_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "2019–2023 console-shift Rangers: unclip the side/front trim bezel beside the shifter to press the white release tab (2024+ e-shifter trims require 12V power; 1998–2011 column levers use key in ACC).",
        ),
      "ford_mustang_1979_2004" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "1994–2004 SN95 automatics have a manual brake-shift interlock release under the shifter trim plate (or unlock with key in ACC); pre-1994 Fox Body shifts directly in ACC.",
        ),
      "ford_mustang_2005_2014" to
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pry up the small square shift-lock cover on the left/top of the shifter bezel and press the internal override tab down while pulling into Neutral.",
        ),
      "ford_mustang_2015_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Pop up the trim bezel around the shifter boot to expose the white plastic brake-shift interlock release lever on the side of the shifter assembly.",
        ),
      "ford_mache_2021_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Rotary dial gear selector has NO manual cabin shift-lock pin. Supply 12V jump power to select Neutral or load onto flatbed using wheel skates.",
        ),
      "ford_escape_2013_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2020+ rotary-dial Escape/Hybrid models have NO manual override pin—requires 12V power for 'Stay in Neutral' mode or wheel skates.",
        ),
      "ford_edge_2007_2024" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2019–2024 rotary-dial Edges have NO manual cabin override pin (requires 12V power or skates).",
        ),
      "ford_explorer_1991_2010" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Column-shift Explorers & Excursions unlock with key in ACC or lower column access plug; 2002–2010 floor-console trims have a white release tab under the shifter bezel.",
        ),
      "ford_explorer_2011_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2020+ rotary-dial Explorers have NO manual cabin shift-lock pin; use 12V power + Stay-in-Neutral or wheel dollies.",
        ),
      "ford_expedition_1997_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2018+ rotary-dial Expeditions have NO manual cabin override pin (needs 12V power or skates). 1997–2017 models use column/under-bezel release.",
        ),
      "ford_bronco_2021_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Full-size Bronco console shifter: unclip the shifter trim ring on the side/front of the boot to press the manual release tab while shifting to Neutral.",
        ),
      "ford_bronco_sport_2021_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Rotary dial gear selector has NO manual cabin shift-lock pin. Connect 12V power to select Neutral / Stay-in-Neutral, or use wheel dollies.",
        ),
      "ford_maverick_2022_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Rotary dial gear selector has no mechanical console override slot. Supply 12V power to shift to Neutral (or enable Neutral Tow on Hybrid), or use wheel dollies.",
        ),
      "ford_crownvic_taurus_classic_1986_2011" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "1992–2011 column-shift Crown Vic/Taurus rely on turning key to ACC or popping the lower steering column interlock plug (pre-1992 shifts directly in ACC).",
        ),
      "ford_fusion_focus_2006_2020" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Console-lever trims: pop the small console bezel/side panel to reach the white override latch. (2017–2020 Fusion rotary dial has NO manual pin and requires 12V power).",
        ),
      "ford_transit_econoline_1985_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Econoline column shifters use ACC power or the lower steering column plug; Transit/Connect dash shifters have a white interlock tab behind the shifter trim ring.",
        ),
      "lincoln_towncar_continental_1985_2012" to
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Column-shift Town Car/Continental rely on key in ACC or the lower steering column plug; Lincoln LS/MKZ floor shifters have a release tab under the shifter bezel.",
        ),
      "lincoln_mkz_corsair_2013_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Dash push-button and piano-key shifters have NO manual shift-lock pin in the cabin. Supply 12V jump power to select Neutral or use wheel skates.",
        ),
      "lincoln_nautilus_aviator_2016_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "Push-button / piano-key electronic transmission selector has NO manual override pin—requires 12V power or flatbed dollies.",
        ),
      "lincoln_navigator_1998_2026" to
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "2018+ piano-key Navigators have NO manual cabin override pin (requires 12V power or skates). 1998–2017 Navigators have a column plug or under-bezel release.",
        ),
    )

  private fun fallbackForManufacturer(manufacturer: String): ShiftLockInfo =
    when (manufacturer) {
      "Toyota", "Lexus" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Look for a small 'SHIFT LOCK' cap near the top of the shifter bezel. Pry it off and press the internal button while shifting to Neutral (newer electronic shifters require 12V power).",
        )
      "Honda", "Acura" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Mechanical levers have a small shift-lock cover next to Park—push a key tip straight down while moving to Neutral (push-button shifters have no manual slot and require 12V power).",
        )
      "Subaru" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pry open the small square/oval 'SHIFT LOCK' cover just above or beside 'P' on the shifter bezel and press the release pin down while shifting to Neutral.",
        )
      "Nissan", "Infiniti" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Pop off the small 'SHIFT LOCK' cap just above 'P' and depress the white internal button while shifting to Neutral (newer electronic shifters require 12V power).",
        )
      "Hyundai", "Kia" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Look for the small 'SHIFT LOCK RELEASE' cap beside Park. Pry it off and press down inside while moving to Neutral (button/stalk shifters need 12V power).",
        )
      "Mazda", "Mitsubishi" ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Remove the small rectangular shift-lock cover near 'P' on the shifter surround and press down inside while shifting to Neutral (electronic EV/PHEV selectors require 12V power).",
        )
      "Chevrolet", "GMC", "Cadillac", "Buick" ->
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Lift the shifter bezel/boot to access the internal brake-shift interlock tab (newer ETRS push-button/stalk models have no manual override pin and require 12V jump power).",
        )
      "Chrysler", "Dodge", "Jeep" ->
        ShiftLockInfo(
          method = ShiftLockMethod.MANUAL_TETHER,
          summary =
            "Modern Stellantis rotary/8-speed shifters use an orange Manual Park Release (MPR) tether behind a dash or console cover; older levers use a bezel slot or under-trim tab.",
        )
      "Volvo" ->
        ShiftLockInfo(
          method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
          summary =
            "Older P3 models have a shift-lock override pin behind the front console/pen-holder trim; newer SPA/CMA electronic shifters have no manual pin and require 12V power.",
        )
      "Porsche" ->
        ShiftLockInfo(
          method = ShiftLockMethod.ELECTRONIC_ONLY,
          summary =
            "PDK and newer electronic shifters do not provide a cabin shift-lock pin—connect 12V power or use wheel skates/dollies.",
        )
      else ->
        ShiftLockInfo(
          method = ShiftLockMethod.CONSOLE_SLOT,
          summary =
            "Check the shifter bezel for a small removable 'Shift Lock' cover cap, or consult the owner's manual under Towing / Emergency Park Release.",
        )
    }
}
