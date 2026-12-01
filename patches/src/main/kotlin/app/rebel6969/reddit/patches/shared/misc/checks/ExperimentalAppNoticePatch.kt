/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/6cad6cf73467cf2985881e00644330fd1bffac4a/patches/src/main/kotlin/app/morphe/patches/shared/misc/checks/ExperimentalAppNoticePatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.shared.misc.checks

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.rebel6969.reddit.patches.shared.misc.settings.RecommendedAppVersionUtilsFingerprint

private const val EXTENSION_CLASS = "Lapp/morphe/extension/shared/patches/ExperimentalAppNoticePatch;"

internal fun experimentalAppNoticePatch(
    mainActivityFingerprint: Fingerprint,
    recommendedAppVersion: String
) = patch(
    description = "Shows a use dialog message the first time a user launches an experimentally patched app",
) {
    execute {
        RecommendedAppVersionUtilsFingerprint.method.returnEarly(recommendedAppVersion)

        mainActivityFingerprint.method.addInstruction(
            0,
            "invoke-static/range { p0 .. p0 }, $EXTENSION_CLASS->showExperimentalNoticeIfNeeded(Landroid/app/Activity;)V",
        )
    }
}
