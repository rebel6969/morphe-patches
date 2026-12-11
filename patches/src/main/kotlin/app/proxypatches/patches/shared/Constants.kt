/*
 * Adapted from https://github.com/TahmidSummy/proxy-patches/blob/f142cc1226cb8a124b695db6f468ed1e0f54c80e/patches/src/main/kotlin/app/proxypatches/patches/shared/Constants.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.proxypatches.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_REDDIT = Compatibility(
        name = "Reddit",
        packageName = "com.reddit.frontpage",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xFF4500,
        targets = listOf(AppTarget(version = "2026.50.0", minSdk = 29), AppTarget(version = "2026.48.0", minSdk = 29),
            // Tested end to end (traffic capture on a real device).
            AppTarget(version = "2026.40.0"),
            AppTarget(version = "2026.24.0"),
            // The patch only touches stable, non-obfuscated classes, so newer versions
            // are expected to work.
            AppTarget(version = null, isExperimental = true),
        ),
    )
}
