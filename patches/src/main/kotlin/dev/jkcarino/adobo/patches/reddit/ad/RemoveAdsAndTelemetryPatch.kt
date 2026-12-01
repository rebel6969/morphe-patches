/* Adapted from https://github.com/jkennethcarino/adobo at ec5267aa466c9c975bda56ec4ab9e204787a15c9.
 * Upstream license and notices: docs/upstream-reddit/adobo-LICENSE.
 * Modified by Rebel6969: network filtering only; ad presentation uses the canonical official patch. */
package dev.jkcarino.adobo.patches.reddit.ad

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import dev.jkcarino.adobo.patches.reddit.misc.firebase.spoofCertificateHashPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT

@Suppress("unused")
val removeAdsAndTelemetryPatch = patch(
    name = null,
    description = "Removes ads and telemetry everywhere."
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    extendWith("extensions/adobonetwork.mpe")

    dependsOn(spoofCertificateHashPatch)

    execute {
        OkHttpConstructorFingerprint.method.apply {
            val interceptorsIndex = OkHttpConstructorFingerprint.instructionMatches.last().index
            val interceptorsInstruction = getInstruction<OneRegisterInstruction>(interceptorsIndex)
            val interceptorsRegister = interceptorsInstruction.registerA
            val adBlockInterceptorRegister = interceptorsRegister + 1

            addInstructions(
                index = interceptorsIndex + 1,
                smaliInstructions = """
                    invoke-static {}, $EXTENSION_CLASS_DESCRIPTOR->getInstance()$EXTENSION_CLASS_DESCRIPTOR
                    move-result-object v$adBlockInterceptorRegister
                    invoke-virtual {v$adBlockInterceptorRegister, v$interceptorsRegister}, $EXTENSION_CLASS_DESCRIPTOR->inject(Ljava/util/List;)V
                """
            )
        }

    }
}
