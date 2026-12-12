# Silver Ore (Forge 1.12.2)

Standalone Minecraft Forge 1.12.2 mod that adds naturally generated silver ore.

## Features

- Registers the block as `silverore:silver_ore`.
- Registers the block item in Forge Ore Dictionary as `oreSilver`.
- Generates 10 attempts per chunk in the Overworld, uniformly between Y=0 and Y=63.
- Each attempt creates a vein with a target size of 4 blocks.
- Uses IC2 lead ore generation as the baseline (8 attempts per chunk, 4 blocks per vein, Y=0–63) with a modest 25% increase in expected ore blocks.
- Vanilla tools require an iron-tier pickaxe or better. Modded items that explicitly declare a Forge tool class are accepted, including tools that use their own class names.
- Does not add duplicate silver ingots, dusts, or crushed materials.
- When an `ingotSilver` Ore Dictionary entry is available, adds furnace smelting of the ore to that registered silver ingot. If IC2 is installed, an IC2 ingot is preferred.
- The optional IC2 dependency is ordering-only; the mod can load without IC2.

## Compatibility model

The ore is exposed as `oreSilver`. IndustrialCraft 2 and other mods that consume the standard Forge Ore Dictionary entry can recognize it as silver ore. The mod deliberately reuses another mod's `ingotSilver` output instead of introducing a competing ingot item.

Actual machine recipes are owned by the installed processing mods. The mod registers the ore before IC2 initializes so IC2 can see the `oreSilver` entry while initializing its ore-processing recipes. Compatibility with an addon that uses private item IDs or a custom material registry may require a dedicated integration.

## Configuration

After the first launch, edit `config/silverore.cfg`:

- `overworldOnly`: generate only in the Overworld (default: true).
- `veinsPerChunk`: generation attempts per chunk (default: 10).
- `minHeight`: inclusive minimum Y (default: 0).
- `maxHeightExclusive`: exclusive maximum Y (default: 64).
- `minVeinSize` / `maxVeinSize`: target vein size range (defaults: 4 and 4; fixed four-block veins).

Generation is evenly distributed across Y=0–63. Legacy built-in defaults are migrated to the new values; custom generation settings are preserved.

## Build

Requires Java 8. The project uses ForgeGradle 3.x, Gradle 5.6.4, and Minecraft Forge 1.12.2-14.23.5.2860.

```bash
gradle --no-daemon clean build
```

The distributable JAR is written to `build/libs/silverore-1.12.2-1.0.0.jar`.

GitHub Actions builds the JAR on pushes to `main`, pull requests, and manual workflow dispatch. The JAR is uploaded as a workflow artifact.

## Current validation status

Compile-time validation runs through GitHub Actions. In-game testing with IC2 2.8.222-ex112 and the user's addon set is still required to verify the exact machine recipes and mod-specific tool behavior.
