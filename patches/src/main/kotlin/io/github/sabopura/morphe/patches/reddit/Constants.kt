/*
 * Adapted from https://github.com/sabopura/sabopura-morphe-patches/blob/790a72042ee38b32be37974f5d18f4f2a9ad77f0/patches/src/main/kotlin/io/github/sabopura/morphe/patches/reddit/Constants.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package io.github.sabopura.morphe.patches.reddit

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    /** The official Morphe patches' stable and newest Reddit targets plus the newest store version. */
    val REDDIT = Compatibility(
        name = "Reddit",
        packageName = "com.reddit.frontpage",
        description = "Official Reddit Android app, pinned to verified bytecode anchors.",
        apkFileType = ApkFileType.APKS,
        appIconColor = 0xFF4500,
        signatures = setOf(
            "970b91143813b4c9d5f3634f672c9fcaa5621b4efaaedafd6c235cbbb869736f",
        ),
        targets = listOf(AppTarget(version = "2026.50.0", minSdk = 29), AppTarget(version = "2026.48.0", minSdk = 29),
            AppTarget(
                version = "2026.40.0",
                versionCode = 2640091,
                minSdk = 32,
                description = "Official Morphe patches' stable target; patched and launched logged out on the dedicated Android API 36 emulator (the sign-in screen blocks public feeds). Its post callbacks build the translation event in a separate method; the output DEX has six post, two comment, one accessibility comment and two post detail translation hooks.",
            ),
            AppTarget(
                version = "2026.46.0",
                versionCode = 2646001,
                minSdk = 32,
                description = "Official Morphe patches' newest target and the newest store version; applied without changes and launched logged out on the dedicated Android API 36 emulator (the sign-in screen blocks public feeds), with the same ten translation call sites as the earlier 2026.45.0 in the output DEX (four post, two comment, one accessibility comment, two post detail and the extension's own queue), each hooked class having the same constructor shape as its 2026.45.0 counterpart.",
            ),
        ),
    )
}
