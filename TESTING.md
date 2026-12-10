# Leaf Client 1.0.0-beta.1 — Bug testing
Install Minecraft 26.2, Java 25, Fabric Loader 0.19.5 or newer, matching Fabric API and the LeafClient beta jar. Keep a copy of the previous working jar; do not install both.
## Test matrix
- Launch clean profile, then profile with existing config; check log for mixin warnings.
- Open and return from singleplayer, multiplayer, options and vanilla menu. Disconnect and confirm home returns.
- Resize window and change GUI scale. Page through every module; keyboard navigation and escape.
- Enable each HUD, drag individually, restart; check bounds, effects and keybind changes.
- Verify left/right CPS manually, FPS against debug screen, ping and armor values.
- Check zoom press/release and configuration rebinds; verify brightness restored when disabled.
- Third person: test each cape, wings, crown, halo, combinations, armor and movement; verify other players unaffected.
- Corrupt config in a disposable profile; confirm backup and defaults. Check reset and persistence.
- Compare identical world/settings with and without mod, record FPS and frame-time; check popular Fabric mods separately.
## Report
Minecraft/Fabric/Java versions, Leaf version, reproduction steps, expected/actual behavior, screenshot if applicable, latest.log or crash report (remove personal data).
## Known limitations
True fullbright, custom loading screen, full crosshair replacement, separate model textures, 3D wardrobe preview, Discord presence, favorites, independent HUD scale, item durability icons and advanced profiles are not implemented. No runtime verification or benchmarks have been completed. This is a beta, not a stable release.