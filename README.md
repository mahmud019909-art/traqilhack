# FX Smart Vault Finder (scaffold, untested)

**Status: project scaffold only. It has never been compiled or run.** The sandbox that produced it had no network access, no Gradle and only Java 21, so no JAR exists and nothing below is tested.

## What exists
- `build.gradle`, `settings.gradle`, `gradle.properties`, `.gitignore`
- `fabric.mod.json` (client-side mod, id `fxsmartvaultfinder`, no entrypoints yet)
- `FxConfig.java`: JSON settings class with no Minecraft API use, not wired to anything
- `icon.png`: dark background, vault frame, central core shape, purple/cyan glow, "FX"

## What does NOT exist yet
GUI, HUD, keybinds, Vault detection and key use. They need the real 26.3 API to be written correctly, so none are implemented. Nothing here detects Vaults or uses keys.

## Targeted versions (from Fabric's 26.3 announcement; unverified by a build)
- Minecraft 26.3
- Fabric Loader 0.19.5+
- Loom 1.17, Gradle 9.6.0
- Fabric API 0.157.2+26.3 (latest seen; a snapshot-9 pre-release, so swap in the final release)
- Java: assumed 25. Confirm in Fabric's docs.

## Building
```
./gradlew build
```
Expect to adjust the Loom plugin id and the dependency lines on first build. The JAR appears in `build/libs/`. Gradle wrapper files are not included; run `gradle wrapper --gradle-version 9.6.0` first.

## Planned design and limits
- Auto key use must stay off by default. Automation can break server rules.
- A Vault's displayed item is a preview, and to my understanding it does not guarantee what you receive. Verify against the 26.3 source before relying on it.
