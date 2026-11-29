package com.example.data

import com.example.model.ShiftLockInfo
import com.example.model.ShiftLockMethod

internal val extraShiftLockEntries: Map<String, ShiftLockInfo> =
  mapOf(
    // Chevrolet, GMC, Cadillac, Buick (Classic & Modern)
    "chevy_ck_1973_1998" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter: pre-1992 models shift out of Park with key in ACC (no brake interlock); 1995–1998 GMT400 trucks rely on ACC key power or disconnecting the lower transmission cable.",
      ),
    "chevy_silverado_1999_2013" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter relies on ignition ACC power or disconnecting the shift cable at the transmission bracket underneath if the 12V battery is dead.",
      ),
    "chevy_silverado_2014_2018" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift trucks have no dash slot; use 12V power or disconnect the lower shift cable at the transmission. Console-shift trims have a release tab beneath the cupholder/shifter bezel.",
      ),
    "chevy_silverado_2019_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2022+ ETRS electronic console/push-button shifters have NO mechanical override pin—requires 12V jump power or wheel skates. (2019–2021 mechanical column shifters require ACC power or lower cable release).",
      ),
    "chevy_silverado_hd_2007_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift HD trucks rely on ACC key power or disconnecting the transmission shift cable underneath (2024+ electronic console shifters require 12V power).",
      ),
    "chevy_s10_blazer_1982_2005" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift S-10/Astro rely on key in ACC or lower transmission linkage (pre-1992 shifts directly in ACC); 1995–2005 console-shift S-10/Blazer have a release tab under the shifter bezel.",
      ),
    "chevy_colorado_2004_2022" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Unclip the center console cupholder/shifter bezel trim to reach the white/yellow brake-shift interlock release lever on the side of the floor shifter.",
      ),
    "chevy_colorado_2023_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Console floor shifter: pop off the small shifter trim bezel to access the manual release tab (requires 12V/ignition unlock if electronic park interlock is active).",
      ),
    "chevy_tahoe_2000_2014" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter relies on turning the key to ACC (or disconnecting the shift cable at the transmission bracket underneath if dead).",
      ),
    "chevy_tahoe_2015_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2021+ push/pull electronic dash shifters have NO manual cabin override pin—requires 12V jump power or wheel skates. (2015–2020 mechanical column shifters require ACC power).",
      ),
    "chevy_express_gvan_1985_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter relies on turning the ignition key to ACC (1996+ BTSI) or disconnecting the lower shift cable at the transmission bracket underneath.",
      ),
    "chevy_equinox_2005_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2025+ Equinox & Equinox EV electronic column stalks have NO manual release pin (needs 12V power or skates). 2005–2024 console levers have a release tab beneath the shifter boot/bezel.",
      ),
    "chevy_traverse_2009_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2024+ column-stalk electronic shifters have NO manual cabin release pin and require 12V power. 2009–2023 console-lever Traverses have a release tab under the shifter trim bezel/cap.",
      ),
    "chevy_trax_trailblazer_2002_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Lift the shifter bezel/boot trim ring (including 2002–2009 TrailBlazer and Trax) and push the white/yellow shift-lock override tab while moving the shifter to Neutral.",
      ),
    "chevy_blazer_2019_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Blazer EV electronic column stalk has NO manual override pin (requires 12V power or skates). Gas Blazer console-lever trims have a release tab beneath the shifter bezel/boot.",
      ),
    "chevy_malibu_caprice_1988_2003" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift Caprice/Lumina rely on key in ACC (pre-1992 shifts without brake interlock); console-shift Malibu/Monte Carlo have a small release tab under the front shifter trim.",
      ),
    "chevy_malibu_2004_2015" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pop up the small trim panel/cover at the front/side of the shifter bezel (or pull up the shifter trim plate) and depress the white override lever while moving to Neutral.",
      ),
    "chevy_malibu_2016_2025" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pry up the shifter trim bezel/boot to access the small manual shift-lock release tab on the side of the shifter housing.",
      ),
    "chevy_cruze_2011_2019" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Unclip and lift the shifter boot/bezel trim ring to expose the manual brake-shift interlock release latch on the side of the automatic shifter assembly.",
      ),
    "chevy_impala_2000_2020" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "2014–2020 console-shift models: pop up the shifter bezel/trim to press the white release tab (2000–2016 bench-seat column shifters rely on key in ACC or lower transmission cable).",
      ),
    "chevy_camaro_1982_2002" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pre-1990 Camaros shift out of Park with key in ACC; 1993–2002 4th-gen automatics unlock with key in ACC or via the interlock latch under the console top plate.",
      ),
    "chevy_camaro_2010_2015" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Automatic trims: pry up the shifter trim bezel/boot to access the small manual shift-lock override tab on the side of the shifter frame.",
      ),
    "chevy_camaro_2016_2024" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Automatic trims: lift the leather shifter boot/trim ring to press the manual shift-lock release tab on the shifter housing.",
      ),
    "chevy_corvette_1984_2004" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Automatic C4/C5 Corvettes unlock with key in ACC (or removing the center console trim plate to reach the mechanical interlock pawl if dead).",
      ),
    "chevy_corvette_2005_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "C8 Corvette push/pull electronic selector has NO manual cabin release (requires 12V power or a special transmission park-pawl tool). C6/C7 automatics have a hidden release under the center console trim.",
      ),
    "chevy_bolt_2017_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic shift-by-wire (2017–2021 lever / 2022+ push-pull buttons) has NO manual shift-lock pin. Requires 12V power to shift to Neutral (or use wheel dollies).",
      ),
    "gmc_sierra_1973_1998" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pre-1992 trucks shift in ACC without brake interlock; 1995–1998 GMT400 column shifters rely on key in ACC or disconnecting the lower shift cable at the transmission.",
      ),
    "gmc_sierra_1999_2013" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter relies on key in ACC or disconnecting the shift cable at the transmission bracket underneath if unpowered.",
      ),
    "gmc_sierra_2014_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2022+ ETRS electronic console shifters have no manual release pin and require 12V power to select Neutral. Earlier mechanical column shifters rely on ACC power or lower transmission linkage.",
      ),
    "gmc_sonoma_canyon_1982_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "2004–2026 console-shift Canyons & console Sonomas have a release tab beneath the shifter bezel/cupholder trim (1982–2004 column-shift Sonomas rely on key in ACC).",
      ),
    "gmc_yukon_2015_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2021+ push-button electronic dash shifters have NO manual shift-lock override pin—use 12V jump power or flatbed wheel skates. (1992–2020 mechanical column shifters require ACC power).",
      ),
    "gmc_acadia_terrain_2007_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2018+ Terrain & 2020+ Acadia push/pull or column-stalk shifters have NO manual override pin (requires 12V power or skates). Earlier console levers (incl. Envoy) have a release tab under the shifter trim.",
      ),
    "gmc_hummer_ev_2022_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic shift-by-wire pistol grip has NO manual release pin. Supply 12V power to select Neutral or use heavy-duty wheel skates.",
      ),
    "cadillac_deville_eldorado_1985_2005" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift DeVille/Escalade rely on key in ACC or disconnecting the lower shift cable; console-shift Eldorado/Seville have a release tab under the shifter trim bezel.",
      ),
    "cadillac_escalade_2002_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2021+ electronic T-handle / column shifters have NO manual release pin (needs 12V power or skates). 2002–2020 column shifters rely on ACC/power or lower transmission cable.",
      ),
    "cadillac_cts_ct5_ct4_2003_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "ETRS electronic shifters (2016+ CTS, CT4, CT5) have NO manual cabin override pin—use 12V power or skates. Earlier mechanical cable shifters have a release tab under the console bezel.",
      ),
    "cadillac_xt_lyriq_2017_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic ETRS monostable/stalk selectors have NO manual shift-lock pin. Requires 12V battery power for Neutral or flatbed wheel dollies.",
      ),
    "buick_lesabre_century_regal_1986_2009" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift LeSabre/Century/Park Avenue rely on turning the key to ACC (pre-1992 lacks brake interlock); floor-shift Regals have an interlock release under the console bezel.",
      ),
    "buick_enclave_envision_2008_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2021+ Envision & 2025+ Enclave electronic button/stalk shifters have NO manual pin (needs 12V power or skates). 2002–2024 lever trims have a release tab under the shifter bezel.",
      ),

    // Dodge, Jeep, Chrysler (Classic & Modern)
    "dodge_ram_d_series_1981_2001" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Classic Dodge Ram/D-Series column shifters rely on turning the key to ACC (pre-1993 trucks lack brake-shift interlock) or disconnecting the transmission linkage rod underneath.",
      ),
    "dodge_ram_2002_2008" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mechanical column shifter relies on turning the key to ACC to unlock the shift interlock (or disconnecting the shift cable at the transmission lever underneath if battery/key is unavailable).",
      ),
    "dodge_ram_2009_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2013+ rotary-dial Dodge / Ram trucks have a small rectangular cover on the lower-left dashboard beside the parking brake release—pry open and pull the orange Manual Park Release tether until it locks.",
      ),
    "dodge_dakota_durango_1987_2004" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift Dakota/Durango rely on key in ACC or disconnecting the shift cable underneath (pre-1993 lacks brake interlock).",
      ),
    "dodge_durango_2004_2009" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Console-shift HB Durangos have a small manual release tab under the shifter bezel; column-shift trims rely on key in ACC.",
      ),
    "dodge_caravan_neon_intrepid_1984_2007" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift Caravans use key in ACC or lower column interlock plug; console-shift Neon/Intrepid/Stratus have a release tab under the shifter bezel.",
      ),
    "dodge_charger_challenger_2008_2023" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2015+ ZF 8-speed models have an orange Manual Park Release tether inside the center console bin/cupholder cover (2005–2014 gated shifters use a pink/white release tab under the shifter bezel).",
      ),
    "dodge_charger_daytona_2024_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Next-gen pistol-grip electronic shifter has NO manual cabin tether—supply 12V power to select Neutral or use flatbed wheel skates.",
      ),
    "dodge_durango_2011_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2014+ 8-speed Durangos feature an orange Manual Park Release tether under a snap-off cover inside the center console/shifter bezel (2011–2013 gated shifters use a small slot beside Drive).",
      ),
    "dodge_dart_2013_2016" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Automatic trims: unclip and lift the center console shifter boot/trim ring to press the white/yellow manual shift-lock override tab on the side of the shifter assembly while moving to Neutral.",
      ),
    "dodge_journey_2009_2020" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Pry off the small rectangular shift-lock cover next to the shifter gate (top-right or beside 'P' on the bezel) and press down inside with a flat tool/key tip while shifting to Neutral.",
      ),
    "dodge_grand_caravan_2008_2020" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Dash-mounted shifter: pop off the small square access plug on the lower side of the shifter bezel (or pull back the shifter trim) and press the internal white release latch while shifting to Neutral.",
      ),
    "dodge_avenger_caliber_2007_2014" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Remove the small snap-off cover beside Park on the console bezel (or lift the bezel trim) and depress the pink/white interlock tab while pulling the shifter to Neutral.",
      ),
    "dodge_dakota_nitro_2005_2011" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Nitro & console-shift Dakota: pop the small shift-lock cover beside 'P' on the shifter bezel. Column-shift Dakotas use the key in ACC or lower transmission linkage.",
      ),
    "dodge_hornet_2023_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic/monostable shifter (especially R/T PHEV) requires 12V power to select Neutral or use wheel dollies/skates (GT lever trims may include an override under the shifter boot).",
      ),
    "jeep_cherokee_wrangler_classic_1984_2001" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Classic XJ Cherokee, YJ Wrangler & ZJ Grand Cherokee automatics unlock with key in ACC or via the brake-interlock cable at the shifter base (pre-1992 shifts directly in ACC).",
      ),
    "jeep_wrangler_1997_2018" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "JK automatics have a small rectangular shift-lock access plug on the shifter bezel (or press the hidden tab beneath the console trim). Transfer case lever shifts mechanically.",
      ),
    "jeep_wrangler_2018_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "Pop off the small access panel on the rear/side of the center console shifter bezel and pull the orange Manual Park Release (MPR) tether upward until it latches into Neutral.",
      ),
    "jeep_grand_cherokee_1999_2010" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "WJ/WK Grand Cherokee & KJ/KK Liberty have a small rectangular shift-lock cover slot beside the shifter gate or a pink/white release tab beneath the shifter bezel.",
      ),
    "jeep_grand_cherokee_2011_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2014+ WK2, WL & Wagoneer models feature an orange Manual Park Release (MPR) tether inside the center console armrest/tray cover (or lower driver knee panel)—pull and lock to place in Neutral.",
      ),
    "jeep_cherokee_2014_2023" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Unclip and lift the shifter bezel/boot ring (or remove the small console bin mat) to depress the white/orange manual release latch on the side of the shifter assembly.",
      ),
    "jeep_compass_patriot_2007_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Pop off the small rectangular 'SHIFT LOCK' cover cap beside Park on the console bezel (or lift the bezel trim on newer Compass/Renegade) and press down while moving to Neutral.",
      ),
    "chrysler_classic_sebring_pt_1990_2010" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Column-shift minivans rely on key in ACC or the lower column plug; console-shift PT Cruiser/Sebring/Concorde have a release tab beneath the shifter bezel/boot.",
      ),
    "chrysler_pacifica_town_country_2008_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2017+ Pacifica/Voyager rotary dial: open the small panel on the lower-left/center dash and pull the orange Manual Park Release tether until it latches. (Town & Country dash lever has a lower bezel release tab).",
      ),
    "chrysler_300_2005_2023" to
      ShiftLockInfo(
        method = ShiftLockMethod.MANUAL_TETHER,
        summary =
          "2015+ rotary-dial Chrysler 300 models feature an orange Manual Park Release tether under the front cupholder/console mat (2005–2014 gated shifters use a pink/white release tab under the bezel).",
      ),

    // Euro, Asian & Tesla (Classic & Modern)
    "bmw_classic_1984_1998" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pre-1991 E30/E34 shift with key in Position 1; 1992–1998 E36/E34/E38 automatics have a mechanical shift-lock release tab under the shifter trim plate/boot.",
      ),
    "bmw_3series_1999_2005" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pop up the leather shifter boot to reach the manual interlock release tab at the base of the automatic shifter.",
      ),
    "bmw_3series_2006_2011" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Unclip the shifter boot/trim ring and push down the red or white plastic interlock release lever at the lower side of the selector.",
      ),
    "bmw_3series_2012_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "ZF 8HP electronic joystick/toggle has NO cabin shift-lock button. Requires 12V power + engine start/service Neutral mode, or wheel skates.",
      ),
    "bmw_5series_2004_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2008+ electronic BMW joysticks have NO cabin release pin—use 12V power or flatbed wheel skates (1997–2007 mechanical cable shifters have a red release lever under the shifter boot).",
      ),
    "bmw_x3_x5_2011_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2011+ electronic ZF gear selectors have NO interior shift-lock release slot (use 12V power or skates). 2000–2010 E53/E83 levers have a release tab under the shifter boot.",
      ),
    "mb_classic_1984_2000" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "1996–2000 W202/W210 automatics have a tiny flap below 'D' or behind the PRND bezel where a flat tool/key tip presses the interlock release downward (pre-1992 shifts with key in Position 1).",
      ),
    "mb_cclass_2001_2014" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Remove the coin tray/insert or rubber mat directly behind the shifter (or inside the front console bin) and press the yellow release lever downward while pulling the shifter to N.",
      ),
    "mb_cclass_2015_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "DIRECT SELECT steering-column stalk is fully electronic with NO manual shift-lock pin. Requires 12V power and valid SmartKey, or wheel skates.",
      ),
    "mb_eclass_2003_2016" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "2010–2016 column-mounted DIRECT SELECT electronic stalk has NO mechanical override slot (requires 12V power + SmartKey). 2003–2009 W211 console levers have a release flap behind PRND.",
      ),
    "mb_eclass_2017_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic column selector has NO manual Park override. Connect 12V power with SmartKey present or load using wheel dollies.",
      ),
    "mb_gle_gls_cla_gla_2012_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "DIRECT SELECT column stalk is fully electronic with NO manual shift-lock pin—supply 12V power with SmartKey or use flatbed wheel skates.",
      ),
    "mb_sprinter_2007_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "VS30 (2019+) column stalk is electronic-only (needs 12V power or skates). 2002–2018 T1N/NCV3 dash shifters have a small pinhole/cover at the bottom of the shifter bezel.",
      ),
    "vw_classic_1985_1998" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "1990–1998 Mk3/B4 automatics have a mechanical release tab beneath the shifter boot/trim ring (1985–1989 Mk2 shifts with key in ACC).",
      ),
    "vw_golf_jetta_1999_2014" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Pry up the shifter boot trim ring and push the yellow/black plastic interlock latch inward/downward on the side of the shifter frame.",
      ),
    "vw_golf_jetta_tiguan_2015_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Mk7/MQB models: lift the shifter boot trim to press the yellow interlock release tab. (2022+ Mk8 GTI/R electronic toggle shifters have NO manual release and require 12V power).",
      ),
    "vw_atlas_passat_id4_2012_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Atlas/Passat console levers: lift the shifter boot trim ring to press the yellow interlock release tab. (ID.4 EV column twist selector has NO manual pin and requires 12V power).",
      ),
    "audi_classic_1990_2008" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Lift the shifter trim surround or front ashtray tray to depress the yellow/black plastic brake-shift interlock lever on the side of the shifter frame.",
      ),
    "audi_a4_q5_2009_2025" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "2009–2016 B8 models: pull up the ashtray insert or shifter boot to press the mechanical release pin. 2017+ B9 electronic shifters have NO cabin release pin and require 12V power or skates.",
      ),
    "audi_q3_q7_a3_a6_2012_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Newer Audi electronic shifters (Q7/Q8/A6/e-tron) have NO cabin shift-lock pin (needs 12V power or skates). Older A3/Q3 console levers have a yellow release tab under the shifter boot.",
      ),
    "volvo_classic_240_850_s70_1980_2009" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "1993–2000 850/S70/V70 have a dedicated 'SHIFT LOCK OVERRIDE' button/slot right next to the shifter handle; P2 S60/XC90 models have a release tab behind the shifter trim.",
      ),
    "porsche_classic_1984_1998" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "Tiptronic 964/993 automatics rely on turning the left-side ignition key to ACC/ON or accessing the shifter interlock tab under the console cover.",
      ),
    "porsche_911_1999_2012" to
      ShiftLockInfo(
        method = ShiftLockMethod.UNDER_BOOT_OR_COLUMN,
        summary =
          "996/997 Tiptronic & 955/957 Cayenne have a manual shift-lock release pin accessible beneath the shifter boot/console trim.",
      ),
    "subaru_classic_1990_2004" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "1995–2004 automatic Subarus have a small square 'SHIFT LOCK' cover directly above 'P' on the shifter bezel—pry open and press down while shifting to N.",
      ),
    "subaru_solterra_2023_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Rotary shift-by-wire dial has NO manual override pin. Requires 12V power to select Neutral or wheel skates for flatbed loading.",
      ),
    "nissan_classic_1986_2006" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "1992–2006 Nissans have a small rectangular 'SHIFT LOCK' cover cap above/beside 'P' on the console bezel (column-shift Hardbody trucks rely on key in ACC or lower cable).",
      ),
    "nissan_rogue_2008_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "2008–2020 Rogues have a small 'SHIFT LOCK' cap near Park on the shifter bezel. 2021–2026 T33 Rogues use an electronic shifter with NO manual override pin (requires 12V power).",
      ),
    "nissan_leaf_ariya_2011_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "Electronic EV gear selector has NO manual shift-lock pin in the cabin. Connect 12V power to engage Neutral or use flatbed wheel skates.",
      ),
    "infiniti_classic_1990_2006" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Pop off the small 'SHIFT LOCK' cap near Park on the console shifter bezel and press down inside while moving to Neutral.",
      ),
    "hyundai_classic_1995_2010" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Pry off the small 'SHIFT LOCK RELEASE' cover cap next to Park on the console bezel and press down inside while shifting to Neutral.",
      ),
    "hyundai_elantra_sonata_2021_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Lever-shifter Elantra/Sonata trims have a 'SHIFT LOCK RELEASE' slot beside Park. Push-button Sonata & Ioniq 5/6 column-twist shifters have NO manual override pin and need 12V power.",
      ),
    "kia_classic_1995_2010" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Remove the small 'SHIFT LOCK RELEASE' cap beside Park on the console bezel and push straight down inside while pulling to Neutral.",
      ),
    "kia_ev6_ev9_niro_2017_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "EV6, EV9, and 2023+ Niro EV rotary/stalk shifters have NO manual shift-lock pin—requires 12V power or skates. (Gas/Hybrid Niro console levers have a slot beside P).",
      ),
    "mazda_classic_1989_2005" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "1993–2005 automatics feature a small snap-off 'SHIFT LOCK' cap beside Park on the console bezel (column-shift MPV/B-Series rely on key in ACC).",
      ),
    "mitsubishi_classic_1990_2007" to
      ShiftLockInfo(
        method = ShiftLockMethod.CONSOLE_SLOT,
        summary =
          "Pop off the small rectangular 'SHIFT LOCK' cap beside Park on the console bezel and press down inside while shifting to Neutral.",
      ),
    "tesla_all_2012_2026" to
      ShiftLockInfo(
        method = ShiftLockMethod.ELECTRONIC_ONLY,
        summary =
          "No mechanical shift-lock pin. With 12V/LV power active, enable Controls > Service > Towing (Transport Mode) on the touchscreen to put the drive unit in Neutral; otherwise use wheel dollies.",
      ),
  )
