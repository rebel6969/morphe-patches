/*
 * Adapted from https://github.com/MorpheApp/morphe-patches-library/blob/2f57b25a39e9587fbc92000b92a6492304c06586/patch-library/src/main/kotlin/app/morphe/patches/all/misc/fix/openurllinks/RemoveLinkVerificationPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.all.misc.fix.openurllinks

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

/**
 * Removes `autoVerify` from all intents. This fixes 'open link with' that are impossible
 * to manually enable on some devices.
 */
@Suppress("unused")
val removeLinkVerification = patch {
    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            manifest.elements("intent-filter").forEach { intentFilter ->
                intentFilter.removeAttribute("android:autoVerify")
            }
        }
    }
}
