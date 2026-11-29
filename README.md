# Last-Extracted Morphe Patches

Morphe Patches for **Last Extract** (`com.xiaomo.lastextract`, v0.0.45).

## Patches
- **Last Extract | Zero Cost Shop, Upgrades, Blueprints & Skins** — Free Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins without breaking in-match money.
- **Last Extract | Fix Return-to-Base & Sweep Crash** — Prevents null-pointer SIGSEGV in `ActivityManager.OnBattleGiveUp` when returning to base or sweeping chapters.
- **Last Extract | Unlock 120 FPS** — Sets `Application.set_targetFrameRate` to `120` FPS.
- **Last Extract | No-Ads Premium & 10x EXP Rate** — Enables `IsNoAdsPremium` and sets `AccountManager.get_PlayerExpRate` to `10.0f`.

## Usage in Morphe
Add `https://github.com/REP-Julian/Last-Extracted` as a patch source in Morphe / Morphe Manager, or build locally:
```bash
./gradlew :patches:build
```
