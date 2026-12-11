/*
 * Adapted from https://github.com/heval99/Heval-Morphe-Patches
 * at a15ce1783a49be96bc8747df307fc08bca12fb88 (GPL-3.0).
 * Truecaller integration by Rebel6969; original notices retained below.
 */
package app.template.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_TRUECALLER = Compatibility(
        name = "Truecaller",
        packageName = "com.truecaller",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x0087FF,
        signatures = setOf("7712b5f255f2c85b8b164519116ac4381bb9a3582dcdd2b73ac06ee7464913ae"), // CN=truecaller
        targets = listOf(AppTarget(version = "26.49.9", versionCode = 2649009, minSdk = 29))
    )
}
