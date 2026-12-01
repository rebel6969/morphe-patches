/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/shared/util/BytecodeUtils.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.shared.util

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.fieldAccess
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import dev.jkcarino.adobo.util.toHexString

fun Fingerprint.overrideFieldValue(value: Any?) {
    val fieldReference = instructionMatches.last().fieldReference

    val overridenValue =
        when (value) {
            is Boolean, null -> value.toHexString()
            else -> throw IllegalArgumentException("Unsupported value type: ${value.javaClass}")
        }

    val constructorFingerprint =
        Fingerprint(
            definingClass = classDef.type,
            name = "<init>",
            filters = listOf(
                fieldAccess(fieldReference)
            )
        )
    val constructor = constructorFingerprint.method
    val classFieldIndex = constructorFingerprint.instructionMatches.first().index

    val paramRegister = constructor
        .getInstruction<TwoRegisterInstruction>(classFieldIndex)
        .registerA

    constructor.addInstruction(
        index = classFieldIndex,
        smaliInstructions = "const/4 v$paramRegister, $overridenValue"
    )
}
