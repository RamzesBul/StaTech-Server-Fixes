# StaTech Server Fixes

Five dedicated-server fixes for Minecraft 1.21.1 and NeoForge.

| Mod | Behavior | Runtime dependency |
| --- | --- | --- |
| Deep Seas Wake Crash Fix | Skips removed physics bodies and handles failures when waking them. | Create Deep Seas and Sable |
| No Recipe Advancements | 1.0.1 skips recipes/ paths and hidden children of minecraft:recipes/root with only recipe rewards. | Minecraft 1.21.1 |
| Sable Assembly Inventory Fix | Preserves inventory contents during ship assembly and disassembly. | Sable and Sable Fix Mod |
| Stock Keeper Desync Fix | Keeps the Create Stock Keeper request menu synchronized with the client. | Create |
| Void Portal Sable Fix | Corrects teleport coordinates for void portals on Sable ships. | Just Another Void Dimension and Sable |

Build using a JDK 21 with `./gradlew build` on Linux or macOS, or `.\gradlew.bat build` on Windows. The five JARs are written to each module's `build/libs` folder. For an existing installation with the pinned dependency versions, the build also accepts `-PinstalledMods=/path/to/mods`.

Install the JARs on the server. Packwiz metadata for these releases should use `side = "server"`. No Recipe Advancements can be disabled with the Java option `-Dnorecipeadvancements.disable=true`.

Four modules use the preserved Java sources. No Recipe Advancements was reconstructed from the deployed 1.0.0 bytecode. The NeoForge metadata and Mixin JSON files come from the deployed JARs.
