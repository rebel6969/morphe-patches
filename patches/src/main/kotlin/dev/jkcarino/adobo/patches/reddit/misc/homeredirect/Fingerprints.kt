/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/misc/homeredirect/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.misc.homeredirect

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall

internal object AppResumeRedirectFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("L"),
    filters = listOf(
        fieldAccess(
            definingClass = "Lcom/reddit/screen/AppResumeAction;",
            name = "REDIRECT_TO_HOME"
        ),
        literal(0x10008000)
    )
)

internal object OnResumeFingerprint : Fingerprint(
    returnType = "V",
    name = "onResume",
    filters = listOf(
        methodCall(
            name = "onResume",
            location = InstructionLocation.MatchFirst()
        ),
        fieldAccess(
            definingClass = "Lcom/reddit/screen/AppResumeAction;",
            name = "REDIRECT_TO_HOME"
        ),
        literal(0x10008000)
    )
)
