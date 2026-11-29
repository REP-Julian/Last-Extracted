# Last-Extracted Morphe Patches

Morphe Patches for **Last Extract** (`com.xiaomo.lastextract`, v0.0.45).

## Patches
- **Last Extract | Zero Cost Shop, Upgrades, Blueprints & Skins** — Free Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins without breaking in-match money.
- **Last Extract | Fix Return-to-Base & Sweep Crash** — Prevents null-pointer SIGSEGV in `ActivityManager.OnBattleGiveUp` when returning to base or sweeping chapters.
- **Last Extract | Unlock 120 FPS** — Sets `Application.set_targetFrameRate` to `120` FPS.
- **Last Extract |10x EXP Rate** — Enables `AccountManager.get_PlayerExpRate` to `10.0f`.

## Usage in Morphe
Add `https://github.com/REP-Julian/Last-Extracted` as a patch source in Morphe / Morphe Manager, or build locally:
```bash
./gradlew :patches:build
```

## Limitations
- **Version-locked:** Targets **Last Extract v0.0.45 (`arm64-v8a`)** only (`libil2cpp.so` SHA-256 `3fafb818b6de317810d1b6cfbb0c47787eaa5d3eff43e90b130214ac84b23237`). Other versions or `armeabi-v7a` are rejected.
- **Google Play Games Sign-In:** Fails on re-signed APKs without root + LSPosed (`CorePatch`). Guest/local save works.
- **Android Support:** Requires 64-bit Android (`arm64-v8a`); tested on Android 13–16.
- **Server-side IAP:** Real-money store purchases remain server-validated.

