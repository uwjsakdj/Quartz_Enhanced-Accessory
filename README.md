# Quartz_Enhanced Accessory

[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-62B47A?style=flat-square)](https://minecraft.net)
[![Forge](https://img.shields.io/badge/Forge-47.4.10+-E04E14?style=flat-square)](https://files.minecraftforge.net)
[![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Early%20Development-yellow?style=flat-square)](#development-status)

A [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) addon for **Quartz Enhanced** that extends the mod's quartz and resonance themes into wearable trinkets.

> **This project is in early development.** Content, balance, and APIs may change between versions.

---

## Dependencies

| Mod | Required | Minimum Version |
|-----|:--------:|-----------------|
| [Quartz Enhanced](https://www.curseforge.com/minecraft/mc-mods/quartz-enhanced) | ✅ | 1.8.0 |
| [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) | ✅ | 5.14.1 |

- **Minecraft**: 1.20.1
- **Forge**: 47.4.10 or later

---

## Installation

1. Install **Minecraft Forge 47.4.10+** for Minecraft 1.20.1.
2. Place the following mods into your `mods/` folder:
   - `quartz_enhanced-<version>.jar`
   - `curios-forge-<version>.jar`
   - `quartz_enhanced_accessory-<version>.jar`
3. Launch the game.

---

## Current Content

- **Resonance Pendant** — a necklace-slot curio crafted from string and a Resonance Stone.
  - Slowly restores health when vanilla natural regeneration is inactive.
  - Does not stack with vanilla regeneration; it only takes over when normal healing is unavailable.

More accessories and effects are planned.

---

## Development Status

This addon is actively being developed. The first public version focuses on establishing the Curios integration and one functional accessory. Future updates will expand the accessory roster and refine existing effects.

---

## Building from Source

Requirements:
- JDK 17
- Git

```bash
git clone https://github.com/<your-username>/Quartz_Enhanced_Accessory.git
cd Quartz_Enhanced_Accessory
./gradlew build
```
The built jar will be located at build/libs/quartz_enhanced_accessory-<version>.jar.

> Note: The build depends on CurseMaven for resolving Quartz Enhanced. A stable internet connection is required for the first build.

## Contributing
Issues and pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
This project is licensed under the MIT License — see the [LICENSE](https://mit-license.org/) file for details.

## Links
[CurseForge](https://www.curseforge.com/minecraft/mc-mods/quartz-enhanced-accessory)

[Modrinth](https://modrinth.com/mod/quartz_enhanced-accessory)