/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/shared/Constants.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.shared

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
            ),
            AppTarget(
                version = "2026.46.0",
                minSdk = 29
            ),
            AppTarget(
                version = "2026.45.0",
                minSdk = 29
            ),
            AppTarget(
                version = "2026.44.0",
                minSdk = 29
            ),
            AppTarget(
                version = "2026.24.0",
                minSdk = 29
            )
        )
    )
