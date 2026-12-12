# Changelog

## 3.0.0

### General Changes
- Updated the mod to work with S-Lib 4.1.0
  - Clients and servers need the same S-Lib version: S-Lib 3 and S-Lib 4 don't sync configs with each other
- Moved Fabric and Forge 1.20.1 to a single codebase
- The config screen is now built by S-Lib
  - Options a player can't change on a server are shown disabled, with the reason
  - `nullification_cooldown` can only be edited while `nullification_prevent_battle_fatigue` is enabled
- Config files from 2.1.0 load as they are, from the same `config/simply_tweaks/config.json5` file

### Fixes
- Fixed `icewhisper_slowness_cap` being reset from `-1` to `0`, so `-1` disables the Icewhisper fix again
- Fixed Haste radii of `0.5` blocks being saved as `1.0`
- The config file and the config screen now use the same ranges: aura radii go from 1 to 32 blocks, and Haste radii from 0.5 to 32 blocks in steps of 0.5
  - Values outside these ranges are moved to the closest allowed value when the config loads

## 2.1.0+1.20.1

### General Changes
- Updated the mod to work with S-Lib 3.0.0
- Requires S-Lib 3.0.1

## 2.0.0+1.20.1

### General Changes
- Rewrote `Simply Swords Battle Standard Tweaks` into a mod that supports both **Fabric** and **Forge** for 1.20.1
- Added a full in-game config GUI using `YACL`
- Migrated config and networking to `S-Lib`
  - Automatically syncs configs from server to clients upon joining or saving
  - In-game config editing is restricted to OPed on servers, singleplayer is not affected

### New Features
- Added Simply Swords' "Modern Field" support to the Nullification Standard
- Modern Field rings for all banners now dynamically scale to their configured radii
- Added an option (`nullification_prevent_battle_fatigue`) to replace the Battle Fatigue status effect with an internal cooldown, preventing cooldown cleansing using milk or any other way of cleansing negative effects
- Added radius and amplifier settings for Righteous and Nullification Standards alongside existing Galeforce and Abyssal Standard options

### Fixes
- Fixed an issue where Icewhisper's aura would stack Slowness infinitely on targets
  - The cap on Slowness can be adjusted freely (the fix can also be disabled)
- Cleaned up the ReBalance compat's code
- Fixed an issue where sometimes Battle Standards did not get the ReBalance scaling applied to them

