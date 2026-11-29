package app.morphe.patches.lastextract

import app.morphe.patcher.patch.rawResourcePatch

private const val LAST_EXTRACT_PACKAGE = "com.xiaomo.lastextract"

@Suppress("unused")
val lastExtractZeroCostAll = rawResourcePatch(
    name = "Last Extract | Zero Cost Shop, Upgrades, Blueprints & Skins",
    description = "Makes Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins free without breaking in-match money.",
    default = true,
) {
    compatibleWith(LAST_EXTRACT_PACKAGE)

    execute {
        val arm64 = get(LastExtractNativeEditor.ARM64)
        require(arm64.isFile) { "Missing ${LastExtractNativeEditor.ARM64}" }
        arm64.writeBytes(LastExtractNativeEditor.zeroCostShopAndUpgrades(arm64.readBytes()))
    }
}

@Suppress("unused")
val lastExtractCrashFix = rawResourcePatch(
    name = "Last Extract | Fix Return-to-Base & Sweep Crash",
    description = "Prevents null-pointer SIGSEGV in ActivityManager.OnBattleGiveUp when returning to base or sweeping chapters.",
    default = true,
) {
    compatibleWith(LAST_EXTRACT_PACKAGE)

    execute {
        val arm64 = get(LastExtractNativeEditor.ARM64)
        require(arm64.isFile) { "Missing ${LastExtractNativeEditor.ARM64}" }
        arm64.writeBytes(LastExtractNativeEditor.fixReturnToBaseCrash(arm64.readBytes()))
    }
}

@Suppress("unused")
val lastExtract120Fps = rawResourcePatch(
    name = "Last Extract | Unlock 120 FPS",
    description = "Forces UnityEngine.Application.set_targetFrameRate to 120 FPS.",
    default = true,
) {
    compatibleWith(LAST_EXTRACT_PACKAGE)

    execute {
        val arm64 = get(LastExtractNativeEditor.ARM64)
        require(arm64.isFile) { "Missing ${LastExtractNativeEditor.ARM64}" }
        arm64.writeBytes(LastExtractNativeEditor.unlock120Fps(arm64.readBytes()))
    }
}

@Suppress("unused")
val lastExtractNoAdsExp = rawResourcePatch(
    name = "Last Extract | No-Ads Premium & 10x EXP Rate",
    description = "Enables IsNoAdsPremium and sets AccountManager.get_PlayerExpRate to 10.0x.",
    default = false,
) {
    compatibleWith(LAST_EXTRACT_PACKAGE)

    execute {
        val arm64 = get(LastExtractNativeEditor.ARM64)
        require(arm64.isFile) { "Missing ${LastExtractNativeEditor.ARM64}" }
        arm64.writeBytes(LastExtractNativeEditor.noAdsAndExpBoost(arm64.readBytes()))
    }
}
