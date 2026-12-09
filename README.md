# Leaf Client 1.21.11 (Fabric)

A vanilla-first UI-only Minecraft client mod. Retains the original Minecraft panorama and vanilla menu; adds a green Leaf Client badge, a `Leaf Menu` title-screen button, and a Right Shift customization shell.

## Requirements

- Minecraft **1.21.11** (not 26.2)
- Fabric Loader 0.18.4 or newer
- Fabric API for **1.21.11**
- Java 21

## GitHub Actions build (no local installs)

1. Create a new GitHub repository named `LeafClient`.
2. Upload the **contents** of this project folder into that repository, including `.github/workflows/build.yml`.
3. Open **Actions**, select **Build Leaf Client 1.21.11**, and open the latest run.
4. When the build is green, download the `LeafClient-1.21.11` artifact ZIP, unzip it, and put its JAR in your Minecraft `mods` folder.

The workflow installs Java and Gradle on GitHub's runner automatically. It has **not yet been compiled or tested in Minecraft**, so CI errors may require corrections.

## Features

- Keeps the vanilla Minecraft title-screen panorama.
- Adds discreet Leaf Client branding and a `Leaf Menu` button.
- Opens the Leaf UI with Right Shift from in-game or the title screen.
- Offers theme accent, particle demonstration, and animation controls.
- Adds no gameplay, combat, or player-affecting features.

## Development

Uses **official Mojang mappings**, Fabric Loom remap, Minecraft 1.21.11, and Java 21. If Gradle is already installed you can run `gradle build` locally. GitHub Actions does not require a local Gradle installation.
