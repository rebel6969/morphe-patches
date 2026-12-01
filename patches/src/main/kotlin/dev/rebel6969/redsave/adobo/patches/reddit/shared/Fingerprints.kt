/*
 * Adapted from https://github.com/beepboopmachine/redsave/blob/7ece9a0dcd34a2776e655295add418290b1787fb/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/shared/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.rebel6969.redsave.adobo.patches.reddit.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string

internal object LinkToStringFingerprint : Fingerprint(
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    filters = listOf(
        string("Link(id=")
    )
)
