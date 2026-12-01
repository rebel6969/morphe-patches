/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/layout/homeswipe/DisableHomeSwipePatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.layout.homeswipe

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.removeInstruction
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import dev.jkcarino.adobo.patches.reddit.misc.firebase.spoofCertificateHashPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT

@Suppress("unused")
val disableHomeSwipePatch = patch(
    name = "Disable home feed swipe",
    description = "Disables the horizontal page swipe gesture used to switch feeds.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    dependsOn(spoofCertificateHashPatch)

    execute {
        ComposePagerScrollFingerprint.method.apply {
            val userScrollEnabledIndex =
                ComposePagerScrollFingerprint.instructionMatches.last().index
            val userScrollEnabledInstruction =
                getInstruction<TwoRegisterInstruction>(userScrollEnabledIndex)
            val userScrollEnabledRegister = userScrollEnabledInstruction.registerB

            addInstruction(
                index = 0,
                smaliInstructions = "const/16 v$userScrollEnabledRegister, 0x0"
            )
        }

        // Applicable only to version 2026.23.0 and earlier
        SwipingVariantFingerprint.methodOrNull?.apply {
            val isVariantEnabledIndex =
                SwipingVariantFingerprint.instructionMatches.first().index
            val variantIndex =
                SwipingVariantFingerprint.instructionMatches[4].index

            removeInstruction(variantIndex)
            removeInstruction(isVariantEnabledIndex)
        }
    }
}
