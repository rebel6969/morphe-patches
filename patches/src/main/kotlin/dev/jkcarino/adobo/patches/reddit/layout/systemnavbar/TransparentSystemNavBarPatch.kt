/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/layout/systemnavbar/TransparentSystemNavBarPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.layout.systemnavbar

import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.patch
import app.rebel6969.reddit.util.addInstructionsAtControlFlowLabel
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import dev.jkcarino.adobo.patches.reddit.misc.firebase.spoofCertificateHashPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT

@Suppress("unused")
val makeSystemNavBarTransparentPatch = patch(
    name = "Make system navigation bar transparent",
    description = "Sets the system navigation bar to fully transparent.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    dependsOn(spoofCertificateHashPatch)

    execute {
        EdgeToEdgeSetUpFingerprint.method.apply {
            val setNavigationBarContrastEnforcedIndex =
                EdgeToEdgeSetUpFingerprint.instructionMatches.last().index
            val setNavigationBarContrastEnforcedRegister =
                getInstruction<FiveRegisterInstruction>(setNavigationBarContrastEnforcedIndex)
                    .registerD

            addInstructionsAtControlFlowLabel(
                insertIndex = setNavigationBarContrastEnforcedIndex,
                instructions = "const/4 v$setNavigationBarContrastEnforcedRegister, 0x0"
            )

            val setNavigationBarColorIndex =
                EdgeToEdgeSetUpFingerprint.instructionMatches.first().index
            val setNavigationBarColorRegister =
                getInstruction<FiveRegisterInstruction>(setNavigationBarColorIndex)
                    .registerD

            addInstructionsAtControlFlowLabel(
                insertIndex = setNavigationBarColorIndex,
                instructions = "const/4 v$setNavigationBarColorRegister, 0x0"
            )
        }
    }
}
