/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/misc/homeredirect/DisableHomeRedirectPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.misc.homeredirect

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import dev.jkcarino.adobo.patches.reddit.misc.firebase.spoofCertificateHashPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT

@Suppress("unused")
val disableHomeRedirectPatch = patch(
    name = "Disable home screen redirect",
    description = "Disables the automatic redirect to the home screen " +
        "after being away from the app or returning from the background."
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    dependsOn(spoofCertificateHashPatch)

    execute {
        AppResumeRedirectFingerprint.methodOrNull?.returnEarly() ?: run {
            OnResumeFingerprint.method.apply {
                val onResumeIndex = OnResumeFingerprint.instructionMatches.first().index

                addInstruction(
                    index = onResumeIndex + 1,
                    smaliInstructions = "return-void"
                )
            }
        }
    }
}
