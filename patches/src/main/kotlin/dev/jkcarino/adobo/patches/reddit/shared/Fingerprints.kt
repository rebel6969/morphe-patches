/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/shared/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string

internal object LinkToStringFingerprint : Fingerprint(
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    filters = listOf(
        string("Link(id=")
    )
)
