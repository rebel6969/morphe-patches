/*
 * Adapted from https://github.com/MorpheApp/morphe-patches-library/blob/4a72e9970c7c65d8314646099f76aff543a19d7c/patch-library/src/main/kotlin/app/morphe/patches/all/misc/extension/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.all.misc.extension

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object MorpheUtilsPatchesVersionFingerprint : Fingerprint(
    definingClass = SHARED_UTILS_EXTENSION_CLASS,
    name = "getPatchesReleaseVersion",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
)

internal fun getMainOnCreateFingerprint(activityClassType: String, targetBundleMethod: Boolean = true): Fingerprint {
    require(activityClassType.endsWith(';')) {
        "Class type must end with a semicolon: $activityClassType"
    }

    return Fingerprint(
        name = "onCreate",
        definingClass = activityClassType,
        returnType = "V",
        parameters = if (targetBundleMethod) { listOf("Landroid/os/Bundle;") } else { listOf() },
    )
}