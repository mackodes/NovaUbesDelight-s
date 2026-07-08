# Nova Farmer's Delight

Nova Farmer's Delight is a Nova Framework addon that ports Farmer's Delight-style crops, foods, blocks, recipes, models, sounds, and gameplay systems into a Nova-powered Paper server.

The project is currently an active, in-progress port. The goal is to keep the content as close as practical to the original Farmer's Delight mod while using Nova-native items, blocks, tile entities, recipes, assets, and world behavior.

## Project Status

- Addon id/name: `nullb-farmersdelight`
- Current version: `1.2-unstable`
- Nova target: `0.22.3`
- Java toolchain: Java 25

## Removed Or Skipped Content

Some original Farmer's Delight content was removed from this port because it does not currently have a useful or clean Nova implementation path.

- Canvas
- Canvas Rug
- Canvas-based crafting paths
- Rope
- Rope Fence
- Rope Fence Gate
- Safety Net

## Build

Use the Gradle wrapper:

```powershell
.\gradlew.bat build
```

The normal `build` task also runs `addonJar`, so it produces the deployable Nova addon jar.

Deploy this jar:

```text
build/libs/Nullb-farmersdelight-1.2-unstable+Nova-0.22.jar
```

Do not deploy the plain Gradle jar:

```text
build/libs/nullb-farmersdelight-1.2-unstable.jar
```

The plain jar is not the Nova addon package.

## Server Deployment Notes

After replacing the addon jar on a server, restart the server or reload Nova content as needed.

If recipes still do not show up after updating the jar, Nova may be using extracted cached recipe files from the previous addon version. Clear the extracted recipe cache for this addon, then reload recipes or restart the server.

## Project Layout

```text
src/main/kotlin/kc/nullblank/customcontent/
  block/          Block listeners and placement behavior
  block/behavior/ Nova block behaviors
  listener/       Gameplay event listeners
  recipe/         Custom recipe types and serializers
  registry/       Block, item, sound, tag, tool, and recipe registration
  tileentity/     Tile entities such as Cooking Pot, Cabinet, and Skillet
  util/           Shared helpers
  world/          World generation and wild crop feature support

src/main/resources/
  assets/         Models, textures, lang files, and sounds
  configs/        Food and item configs
  recipes/        Minecraft and custom Nova recipe JSON files
```

## Related Docs
- [Nova addon documentation](https://xenondevs.xyz/docs/nova/addon/)

## Development Notes
- Prefer Nova-native blocks, items, tile entities, and recipe types instead of trying to copy Forge/Fabric internals directly.
- Keep custom crop survival behavior close to the known-working Muddy Farmland path when adding new farmland-like blocks.
- Use entity-backed display behavior for blocks whose vanilla backing block causes shader animation, transparency, or model-state issues.
- When adding recipes, verify both JSON syntax and custom item ids before testing in-game.
