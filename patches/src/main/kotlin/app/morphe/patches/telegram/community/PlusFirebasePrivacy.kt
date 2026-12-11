/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://github.com/rahul9999xda/morphe-patches at 4ea0dfec7debfba4f2fd71a031daea9174ae4001 (GPL-3.0).
 * Firebase initialization, Installations and Messaging remain intact for push registration.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patcher.patch.resourcePatch
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.extension.patchLog
import app.morphe.util.returnEarly
import com.android.tools.smali.dexlib2.AccessFlags
import org.w3c.dom.Element

internal val plusTelemetryManifestPatch = resourcePatch {
    execute {
        if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return@execute
        document("AndroidManifest.xml").use { document ->
            val adPermissions = setOf(
                "com.google.android.gms.permission.AD_ID",
                "android.permission.ACCESS_ADSERVICES_ATTRIBUTION",
                "android.permission.ACCESS_ADSERVICES_AD_ID",
                "android.permission.ACCESS_ADSERVICES_TOPICS",
            )
            val usesPermissions = document.getElementsByTagName("uses-permission")
            for (i in usesPermissions.length - 1 downTo 0) {
                val elem = usesPermissions.item(i) as? Element ?: continue
                if (elem.getAttribute("android:name") in adPermissions) {
                    elem.parentNode.removeChild(elem)
                }
            }
            val usesLibraries = document.getElementsByTagName("uses-library")
            for (i in usesLibraries.length - 1 downTo 0) {
                val elem = usesLibraries.item(i) as? Element ?: continue
                if (elem.getAttribute("android:name") == "android.ext.adservices") {
                    elem.parentNode.removeChild(elem)
                }
            }
            val application = document.getElementsByTagName("application").item(0) as? Element
                ?: error("Plus privacy: missing application element")
            val values = mapOf(
                "firebase_analytics_collection_enabled" to "false",
                "firebase_analytics_collection_deactivated" to "true",
                "google_analytics_adid_collection_enabled" to "false",
                "firebase_crashlytics_collection_enabled" to "false",
            )
            for ((name, value) in values) {
                val children = application.childNodes
                val matching = (0 until children.length).mapNotNull { children.item(it) as? Element }
                    .filter { it.tagName == "meta-data" && it.getAttribute("android:name") == name }
                check(matching.size <= 1) { "Duplicate Firebase metadata: $name" }
                val element = matching.singleOrNull() ?: document.createElement("meta-data").also {
                    application.appendChild(it)
                }
                element.setAttribute("android:name", name)
                element.setAttribute("android:value", value)
            }
        }
    }
}

internal fun BytecodePatchContext.applyPlusFirebasePrivacy() {
    if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return
    val analytics = classDefByOrNull("Lcom/google/firebase/analytics/FirebaseAnalytics;")
        ?: error("Plus privacy: FirebaseAnalytics is missing; review this app version")
    val signatures = mapOf(
        "logEvent" to listOf("Ljava/lang/String;", "Landroid/os/Bundle;"),
        "setUserProperty" to listOf("Ljava/lang/String;", "Ljava/lang/String;"),
        "setCurrentScreen" to listOf("Landroid/app/Activity;", "Ljava/lang/String;", "Ljava/lang/String;"),
        "setAnalyticsCollectionEnabled" to listOf("Z"),
    )
    // Resolve and validate the whole group before making changes.
    val methods = signatures.mapNotNull { (name, parameters) ->
        val matches = analytics.methods.filter {
            it.returnType == "V" && it.parameterTypes.map(CharSequence::toString) == parameters &&
                AccessFlags.PUBLIC.isSet(it.accessFlags) && !AccessFlags.STATIC.isSet(it.accessFlags)
        }
        check(matches.size <= 1) { "Plus privacy: ambiguous FirebaseAnalytics.$name descriptor" }
        // R8 removes unused SDK APIs. This target retains event logging and screen reporting;
        // the collection/property setters are absent, and manifest flags disable collection too.
        if (name == "logEvent" || name == "setCurrentScreen") {
            check(matches.size == 1) { "Plus privacy: missing FirebaseAnalytics.$name descriptor" }
        }
        matches.singleOrNull()
    }
    val mutable = mutableClassDefBy(analytics.type)
    for (method in methods) {
        val target = mutable.methods.single {
            it.name == method.name && it.parameterTypes == method.parameterTypes && it.returnType == method.returnType
        }
        check(target.implementation != null) { "Plus privacy: abstract analytics entry point" }
        target.returnEarly()
    }
    patchLog.info("Rebel6969: blocked ${methods.size} Firebase Analytics entry points; push initialization preserved")
}
