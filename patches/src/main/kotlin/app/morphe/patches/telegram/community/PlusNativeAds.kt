/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://github.com/rahul9999xda/morphe-patches at 4ea0dfec7debfba4f2fd71a031daea9174ae4001 (GPL-3.0).
 * Uses the existing ads switch at the verified Plus native-ad request boundary.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.extension.EXTENSION_PACKAGE
import app.morphe.patches.telegram.misc.extension.returnEarlyWhen
import app.morphe.patches.telegram.misc.extension.patchLog
import app.morphe.util.names.origName
import app.morphe.util.names.origReturnType
import app.morphe.util.names.tgMutableClassDefBy
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

internal fun BytecodePatchContext.applyPlusNativeAds() {
    if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return
    val loader = tgMutableClassDefBy("Lorg/telegram/messenger/ApplicationLoader;")
    val methods = loader.methods.filter {
        it.origName == "loadAds" && it.origReturnType == "V" && it.implementation != null
    }
    // 22740 moved requests out of ApplicationLoader. Match the native-ad builder and Plus's
    // publisher ID together, then require the exact (Context,boolean,callback)boolean boundary.
    val requests = mutableListOf<Method>()
    classDefForEach { cls ->
        if (cls.type.startsWith("Lcom/google/")) return@classDefForEach
        cls.methods.filterTo(requests) { method ->
            val parameters = method.parameterTypes.map(CharSequence::toString)
            val references = method.implementation?.instructions?.mapNotNull { (it as? ReferenceInstruction)?.reference }.orEmpty()
            method.returnType == "Z" && parameters.size == 3 &&
                parameters.take(2) == listOf("Landroid/content/Context;", "Z") && parameters[2].startsWith("L") &&
                references.any { it is StringReference && it.string.startsWith("ca-app-pub-6698320528297151/") } &&
                references.any { it is MethodReference && it.definingClass == "Lq7/d;" && it.name == "<init>" &&
                    it.parameterTypes.map(CharSequence::toString) == listOf("Landroid/content/Context;", "Ljava/lang/String;") }
        }
    }
    check(requests.size == 1) { "Plus native ads: expected one verified native-ad request boundary, found ${requests.size}" }
    for (method in methods) {
        method.returnEarlyWhen("Plus native ads", "$EXTENSION_PACKAGE/ads/Ads;->skipSponsoredMessages()Z", "return-void")
    }
    val request = requests.single()
    mutableClassDefBy(request.definingClass).methods.single {
        it.name == request.name && it.parameterTypes == request.parameterTypes && it.returnType == request.returnType
    }.returnEarlyWhen("Plus native ad request", "$EXTENSION_PACKAGE/ads/Ads;->skipSponsoredMessages()Z", "const/4 v0, 0x0\nreturn v0")
    patchLog.info("Rebel6969: guarded ${methods.size + requests.size} Plus native ad-loader entry points with the existing ads switch")
}
