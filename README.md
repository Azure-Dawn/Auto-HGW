# AutoHGW

**Author:** gvvv  
**Platform:** LabyMod 4  
**Language:** Java  
**Minecraft compatibility:** All Minecraft versions supported by the current official LabyMod addon template.

> Pressing a Configurable Hotkey Automatically Sends Exactly `HGW` into the Chat. no Prefix, no Slash, no extra Text — just `HGW`.

## What it does

AutoHGW adds a configurable keyboard shortcut to LabyMod. When the configured key is pressed in-game, the addon sends the exact chat message `HGW`.

- Default key: `H`
- Change the key through the LabyMod addon settings.
- Enable or disable the addon in its settings.
- The message is exactly `HGW`: no slash, prefix, formatting, or additional text.
- The action is triggered on key press, not continuously while the key is held.

## Configuration

Open LabyMod Settings → Addons → AutoHGW. Enable the addon and change **Send HGW Hotkey** to the key you want.

## Build

The project follows the [official LabyMod addon template](https://github.com/LabyMod/addon-template) and uses its current LabyGradle setup.

Requirements: JDK 25.

```bash
./gradlew build
./gradlew createReleaseJar
```

The configured Minecraft versions are listed in `gradle.properties`. They mirror the versions registered by the current official template.
