/*
 * Adapted from https://github.com/Alastor-Kaneki/Morphe-Patches/blob/b99843d5145c4ac8b8e3cf17d807dc8df5b96c9d/patches/src/main/kotlin/dev/alastorkaneki/morphe/patches/reddit/Constants.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.alastorkaneki.morphe.patches.reddit

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    val REDDIT = Compatibility(
        name = "Reddit",
        packageName = "com.reddit.frontpage",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xFF4500,
        targets = listOf(AppTarget(version = "2026.50.0", minSdk = 29), AppTarget(version = "2026.48.0", minSdk = 29),
            // Self-contained Java extension; avoids version-specific/obfuscated hooks.
            AppTarget(version = null, isExperimental = true)
        )
    )
}
