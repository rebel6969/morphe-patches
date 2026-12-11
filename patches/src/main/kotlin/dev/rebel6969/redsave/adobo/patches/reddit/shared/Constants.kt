/*
 * Adapted from https://github.com/beepboopmachine/redsave/blob/7ece9a0dcd34a2776e655295add418290b1787fb/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/shared/Constants.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.rebel6969.redsave.adobo.patches.reddit.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

val COMPATIBILITY_REDDIT =
    Compatibility(
        name = "Reddit",
        packageName = "com.reddit.frontpage",
        apkFileType = ApkFileType.APKM,
        signatures = setOf(
            "970b91143813b4c9d5f3634f672c9fcaa5621b4efaaedafd6c235cbbb869736f",
        ),
        targets = listOf(AppTarget(version = "2026.50.0", minSdk = 29), AppTarget(version = "2026.48.0", minSdk = 29),
            AppTarget(
                version = "2026.47.0",
                minSdk = 29
            )
        )
    )
