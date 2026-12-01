/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://gitlab.com/Paresh-Maheshwari/paresh-patches at b6cbfa41e5772285d9d9d42692f44fc44ae4fce3 (GPL-3.0),
 * and https://github.com/rahul9999xda/morphe-patches at 4ea0dfec7debfba4f2fd71a031daea9174ae4001 (GPL-3.0).
 * Keeps genuine Premium status for other users and the app's allocated account-slot limit.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.morphe.patcher.util.smali.ExternalLabel
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.extension.telegramExtensionPatch
import app.morphe.util.names.addInstructionsWithLabels
import app.morphe.util.names.origName
import app.morphe.util.names.origParameterTypes
import app.morphe.util.names.origReturnType
import app.morphe.util.names.tgMutableClassDefBy
import app.morphe.util.returnEarly
import app.morphe.util.ControlFlow
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.NarrowLiteralInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

internal const val USER = "Lorg/telegram/tgnet/TLRPC\$User;"
internal const val USER_CONFIG = "Lorg/telegram/messenger/UserConfig;"
internal const val MESSAGES_CONTROLLER = "Lorg/telegram/messenger/MessagesController;"

internal fun BytecodePatchContext.communityMethod(
    owner: String,
    name: String,
    returns: String,
    vararg parameters: String,
): MutableMethod = tgMutableClassDefBy(owner).methods.singleOrNull {
    it.origName == name && it.origReturnType == returns &&
        it.origParameterTypes == parameters.toList() && it.implementation != null
} ?: throw PatchException("Rebel6969: missing unique $owner->$name(${parameters.joinToString("")})$returns")

private fun MutableMethod.requireScratch() {
    val argumentWords = parameterTypes.sumOf { if (it == "J" || it == "D") 2 else 1 } +
        if (AccessFlags.STATIC.isSet(accessFlags)) 0 else 1
    check(implementation!!.registerCount > argumentWords) { "No scratch register in $definingClass->$name" }
}

@Suppress("unused")
val plusPremiumPatch = bytecodePatch(
    name = "Local Premium features",
    description = "Enables Plus Messenger's local Premium UI for your own account. Other users retain their real " +
        "Premium status. Keeps the native account-slot allocation. Server subscriptions, upload limits and paid " +
        "services still require Telegram's entitlement.",
    default = true,
) {
    category("Settings")
    compatibleWith(*AppCompatibilities.telegram().filter { it.packageName == AppCompatibilities.PLUS_PACKAGE }.toTypedArray())
    dependsOn(telegramExtensionPatch)
    execute {
        val account = communityMethod(USER_CONFIG, "isPremium", "Z")
        val blocked = communityMethod(MESSAGES_CONTROLLER, "premiumFeaturesBlocked", "Z")
        val user = communityMethod(MESSAGES_CONTROLLER, "isPremiumUser", "Z", USER)
        val premiumAccounts = communityMethod(USER_CONFIG, "hasPremiumOnAccounts", "Z")
        val body = account.implementation!!.instructions.toList()
        val current = (body.getOrNull(0) as? ReferenceInstruction)?.reference as? FieldReference
        val currentRegister = (body.getOrNull(0) as? TwoRegisterInstruction)?.registerA
        val falseRegister = (body.getOrNull(1) as? OneRegisterInstruction)?.registerA
        val premium = (body.getOrNull(4) as? ReferenceInstruction)?.reference as? FieldReference
        val read = body.getOrNull(4) as? TwoRegisterInstruction
        check(body.size >= 5 && body[0].opcode == Opcode.IGET_OBJECT &&
            current != null && current.definingClass == account.definingClass && current.origName == "currentUser" && current.type == USER &&
            body[1].opcode == Opcode.CONST_4 && (body[1] as? NarrowLiteralInstruction)?.narrowLiteral == 0 &&
            falseRegister != null && falseRegister != currentRegister &&
            body[2].opcode == Opcode.IF_NEZ && (body[2] as? OneRegisterInstruction)?.registerA == currentRegister &&
            body[3].opcode == Opcode.RETURN && (body[3] as? OneRegisterInstruction)?.registerA == falseRegister &&
            body[4].opcode == Opcode.IGET_BOOLEAN && premium != null && premium.definingClass == USER && premium.name == "premium" &&
            premium.type == "Z" && read != null && currentRegister != null && read.registerB == currentRegister &&
            ControlFlow.of(account).normal[2].toSet() == setOf(3, 4)) {
            "Own-account Premium getter no longer has its verified null-account guard"
        }
        check(premiumAccounts.implementation!!.instructions.count {
            val call = (it as? ReferenceInstruction)?.reference as? MethodReference
            call != null && call.definingClass == account.definingClass && call.name == account.name &&
                call.parameterTypes.isEmpty() && call.returnType == "Z"
        } == 1) { "Native Premium account scan no longer calls the account getter" }
        user.requireScratch()
        val userParameter = if (AccessFlags.STATIC.isSet(user.accessFlags)) "p0" else "p1"
        check(user.implementation!!.instructions.any {
            val field = (it as? ReferenceInstruction)?.reference as? FieldReference
            field?.definingClass == USER && field.name == "premium" && field.type == "Z"
        }) { "Premium user helper no longer reads the user's real Premium flag" }
        // Validate every required target before changing any of them.
        blocked.requireScratch()
        // Preserve the native null guard and account scan. Only a configured account's Premium
        // flag changes; an unconfigured account still returns false before reaching this read.
        account.replaceInstruction(4, "const/16 v${read!!.registerA}, 0x1")
        blocked.returnEarly(false)
        user.addInstructionsWithLabels(0, """
            if-eqz $userParameter, :rebel_stock_premium
            iget-boolean v0, $userParameter, $USER->self:Z
            if-eqz v0, :rebel_stock_premium
            const/4 v0, 0x1
            return v0
        """, ExternalLabel("rebel_stock_premium", user.getInstruction(0)))
    }
}
