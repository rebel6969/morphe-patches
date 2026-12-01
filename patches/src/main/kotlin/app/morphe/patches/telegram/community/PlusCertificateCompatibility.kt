/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://github.com/rushiranpise/morphe-patches at 13b8a3d714ab048101da69a358f42ac7932c34e9 (GPL-3.0).
 * Uses Plus Messenger's own verified signer and follows JSON result registers instead of instruction offsets.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.util.returnEarly
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.extension.patchLog
import app.morphe.util.names.tgMutableClassDefBy
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference

internal fun BytecodePatchContext.applyPlusCertificateCompatibility() {
    if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return
    val android = tgMutableClassDefBy("Lorg/telegram/messenger/AndroidUtilities;")
    val certificate = android.methods.filter { method ->
        if (method.returnType != "Ljava/lang/String;") return@filter false
        val references = method.implementation?.instructions?.filterIsInstance<ReferenceInstruction>()
            ?.map { it.reference }.orEmpty()
        references.any { it is StringReference && it.string == "SHA-256" } &&
            references.any { it is MethodReference && it.definingClass == "Landroid/content/pm/Signature;" && it.name == "toByteArray" }
    }
    check(certificate.size <= 1) { "Plus compatibility: ambiguous certificate helper" }
    certificate.singleOrNull()?.let { method ->
        check(method.implementation!!.registerCount >= 1)
        method.returnEarly(AppCompatibilities.PLUS_SIGNER_SHA256.uppercase())
    }

    var checks = 0
    classDefForEach { owner ->
        for (method in owner.methods) {
            val body = method.implementation?.instructions?.toList() ?: continue
            val insertions = mutableListOf<Pair<Int, Int>>()
            for ((index, instruction) in body.withIndex()) {
                val text = (instruction as? ReferenceInstruction)?.reference as? StringReference ?: continue
                if (text.string !in setOf("basicIntegrity", "ctsProfileMatch")) continue
                val keyRegister = (instruction as? OneRegisterInstruction)?.registerA ?: continue
                val call = (index + 1..minOf(index + 6, body.lastIndex)).firstOrNull { next ->
                    val invoke = body[next] as? FiveRegisterInstruction
                    val reference = (body[next] as? ReferenceInstruction)?.reference as? MethodReference
                    invoke != null && invoke.registerCount >= 2 && invoke.registerD == keyRegister &&
                        reference?.definingClass == "Lorg/json/JSONObject;" &&
                        reference.name in setOf("getBoolean", "optBoolean") && reference.returnType == "Z"
                } ?: continue
                val result = body.getOrNull(call + 1) as? OneRegisterInstruction ?: continue
                check(body[call + 1].opcode == Opcode.MOVE_RESULT) { "Plus integrity: JSON boolean has no result" }
                insertions += (call + 2) to result.registerA
            }
            if (insertions.isEmpty()) continue
            val mutable = mutableClassDefBy(owner.type).methods.single {
                it.name == method.name && it.parameterTypes == method.parameterTypes && it.returnType == method.returnType
            }
            for ((index, register) in insertions.distinct().sortedByDescending { it.first }) {
                mutable.addInstructions(index, "const/16 v$register, 0x1")
                checks++
            }
        }
    }
    patchLog.info("Rebel6969: ${certificate.size} legacy certificate helper and $checks local SafetyNet JSON checks; Firebase push uses its dedicated repair")
}
