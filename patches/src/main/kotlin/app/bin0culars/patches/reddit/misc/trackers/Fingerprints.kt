/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/misc/trackers/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.misc.trackers

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall

object AppsFlyerInitFingerprint : Fingerprint(
    returnType = "V",
    filters = listOf(
        methodCall(
            definingClass = "Lcom/appsflyer/AppsFlyerLib;",
            name = "init",
        ),
    ),
)

object AppsFlyerStartFingerprint : Fingerprint(
    filters = listOf(
        methodCall(
            definingClass = "Lcom/appsflyer/AppsFlyerLib;",
            name = "start",
            parameters = listOf("Lcom/appsflyer/share/attribution/AppsFlyerRequestListener;"),
        ),
    ),
)
