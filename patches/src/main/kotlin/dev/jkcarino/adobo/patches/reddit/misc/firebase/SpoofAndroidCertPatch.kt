/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/misc/firebase/SpoofAndroidCertPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.misc.firebase

import app.morphe.patcher.patch.patch
import dev.jkcarino.adobo.patches.all.firebase.installations.baseSpoofAndroidCertPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT

val spoofCertificateHashPatch = patch(
    description = "Spoofs the app's Firebase certificate hash to allow push notifications."
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    dependsOn(
        baseSpoofAndroidCertPatch(
            certificateHash = { "8bca1dda8b2418e5300fc91ac43bbf211290792e" }
        )
    )
}
