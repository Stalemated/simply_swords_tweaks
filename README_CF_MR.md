# Simply Swords Tweaks

**Simply Swords Tweaks (SST)** is an add-on that aims to customize, balance, and fix various mechanics, weapons, and Battle Standards from Sweenus' Simply Swords mod.

---

## Features

### Battle Standards Customization
- Configure per-banner their buff and debuff amplifiers, their aura radius, as well as extra effects
- The Modern Field option automatically reflects the radius changes
    - A new Field has been added to the `Nullification Standard` (same color as `Netherfused Gems`)
- Toggle to prevent the `Battle Fatigue` status effect from being applied to the caster, applying instead an internal (customizable) cooldown
    - This prevents bypassing cooldowns by drinking milk or cleansing effects any other way
- Toggle whether Battle Standards can be healed by healing spells or positive effects

### Bug Fixes
- Fixes the bug where Battle Standards would maintain higher amplifier levels if the player already had an external higher amplifier (e.g. `Enigma` maintaining `Twisted Blade's` Haste XVI)
- Fixes instances where `Galeforce` could attack its own summoner while under `Tempest's` ability
- Fixes the bug where Icewhisper's aura infinitely stacks Slowness on targets

### In game config
- Tweak everything in the in-game config (or the config file)
- Config is synced from servers to clients upon joining
- Only OPed players can modify the mod's settings in game. Singleplayer worlds are not affected by this

---

## Dependencies

- Fabric only: [Fabric API](https://modrinth.com/mod/fabric-api)
- [S-Lib](https://modrinth.com/mod/s-lib)
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional, Fabric only:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button
- **[ReBalance](https://www.curseforge.com/minecraft/mc-mods/rebalance)**
  - When installed and enabled in config, Battle Standard aura damage against players respects ReBalance's PvP damage multiplier and global reductions

## Versions

| Minecraft        | Fabric | Forge | NeoForge    |
|------------------|--------|-------|-------------|
| 1.20 - 1.20.1    | Yes    | Yes   |             |
| 1.20.2 - 1.20.4  | Yes    |       | 1.20.4 only |
| 1.20.5 - 1.20.6  | Yes    |       | Yes         |
| 1.21 - 1.21.1    | Yes    |       | Yes         |
| 1.21.2 - 1.21.3  | Yes    |       | Yes         |
| 1.21.4           | Yes    |       | Yes         |
| 1.21.5           | Yes    |       | Yes         |
| 1.21.6 - 1.21.8  | Yes    |       | Yes         |
| 1.21.9 - 1.21.10 | Yes    |       | Yes         |
| 1.21.11          | Yes    |       | Yes         |
| 26.1 - 26.1.2    | Yes    |       | Yes         |
| 26.2             | Yes    |       | Yes         |
| 26.3             | Yes    |       | Yes         |

---

## Credits

- Based on [ImEden6's](https://github.com/ImEden6) idea for the [Haste Tweaks](https://github.com/ImEden6/simplyswords-haste-tweaks) mod.
