/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/all/firebase/installations/SpoofAndroidCertPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.all.firebase.installations

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.stringOption

@Suppress("unused")
val spoofAndroidCertPatch = patch(
    name = null,
    description = "Spoofs the app's package certificate hash used by Firebase Installations " +
        "so that push notifications, remote config, and other Firebase services continue to " +
        "work as expected.",
    default = false
) {
    val certificateHash by stringOption(
        key = "certificateHash",
        title = "Certificate hash",
        description = "The SHA-1 hash of the app's package certificate.",
        required = true
    ) { hash ->
        val hexPattern = """^[0-9A-Fa-f]{40}$""".toRegex()
        !hash.isNullOrEmpty() && hash.matches(hexPattern)
    }

    dependsOn(
        baseSpoofAndroidCertPatch { certificateHash!! }
    )
}
