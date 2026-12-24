# MIST CLIENT — Fabric 1.21.11

A starter Minecraft client-side utility mod with a custom monochrome Click GUI.

## Included
- Right Shift opens the custom MIST menu.
- Minimal FPS and player-ping HUD.
- Black / white / silver visual identity.
- Client-side only; no server modifications.

## Build
1. Install JDK 21.
2. Install Gradle (or add the Gradle wrapper from a local Gradle installation).
3. Open this folder as a Gradle project in IntelliJ IDEA.
4. Run `gradle build`.
5. Copy `build/libs/mist-client-1.0.0.jar` into your Fabric instance's `mods` folder.

## Notes
This is a starter implementation, not a finished feature-complete PvP client. Fabric/Yarn APIs can change between builds; if Gradle reports mapping or API errors, update the dependency versions to the exact versions available for Minecraft 1.21.11 and resolve the compiler messages.

The client provides legitimate HUD and interface utilities. It does not include anti-cheat evasion or unfair automation.
