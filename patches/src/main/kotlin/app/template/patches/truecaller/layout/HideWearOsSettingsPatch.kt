/*
 * Adapted from https://github.com/heval99/Heval-Morphe-Patches
 * at a15ce1783a49be96bc8747df307fc08bca12fb88 (GPL-3.0).
 * Truecaller integration by Rebel6969; original notices retained below.
 */
package app.template.patches.truecaller.layout

import app.morphe.patcher.patch.bytecodePatch
import app.template.patches.shared.Constants.COMPATIBILITY_TRUECALLER

@Suppress("unused")
val hideWearOsSettingsPatch = bytecodePatch(
    name = "Hide Wear OS settings",
    description = "Hides the Wear OS entry in settings.",
) {
    compatibleWith(COMPATIBILITY_TRUECALLER)

    execute {
        // Only the Settings row (#53). The "featurePromptWearApp" toggle behind it also gates the
        // menu's ANDROID_WATCH entry and a background work action, which are left alone.
        hideSettingsCategory("isWatchItemVisible")
    }
}
