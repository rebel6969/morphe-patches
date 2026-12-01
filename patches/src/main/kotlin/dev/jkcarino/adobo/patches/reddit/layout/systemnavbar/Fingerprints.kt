/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/layout/systemnavbar/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.layout.systemnavbar

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterImmediately
import app.morphe.patcher.methodCall

internal object EdgeToEdgeSetUpFingerprint : Fingerprint(
    filters = listOf(
        methodCall(
            definingClass = "Landroid/view/Window;",
            name = "setNavigationBarColor"
        ),
        methodCall(
            definingClass = "Landroid/view/Window;",
            name = "setStatusBarContrastEnforced",
            location = MatchAfterImmediately()
        ),
        methodCall(
            definingClass = "Landroid/view/Window;",
            name = "setNavigationBarContrastEnforced"
        )
    )
)
