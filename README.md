# DaBro Client – early source project

Target: Minecraft 1.21.11, Fabric, Java 21.

This is an initial independent implementation scaffold, not a finished release.
It does not copy FWM source code or assets. The supplied FWM JAR is all-rights-reserved.

## Current prototype
- `J` opens a basic client screen.
- Auction settings UI prototype: estimated value, duration, Stack Money and Anti-Snipe toggles.
- Basic per-player payment aggregation logic in `AuctionState`.

## Not implemented yet
- Real inventory slot picker / item selection UI.
- Reliable `/pay` chat parser for the exact server message and numeric formats.
- Live auction countdown and anti-snipe extension.
- Complete bidder list, winner screen, TPA / TPA HERE action buttons.
- Profit formatting, persistent settings, bilingual translations, logo integration and polish.
- Build and in-game verification.

## Build
Use Java 21 and Gradle, then run `gradle build`. The resulting JAR will be in `build/libs/`.
