/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/doubletapupvote/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.doubletapupvote

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.newInstance

internal const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/DoubleTapUpvotePatch;"

object VoteButtonLambdaFingerprint : Fingerprint(
    filters = listOf(
        newInstance("Lcom/reddit/feeds/ui/events/OnVoteClicked;"),
        methodCall(definingClass = "Lcom/reddit/feeds/ui/events/OnVoteClicked;", name = "<init>"),
        methodCall(definingClass = "Lkotlin/jvm/functions/Function1;", name = "invoke"),
    ),
)

object OnClickLinkCtorFingerprint : Fingerprint(
    definingClass = "Lcom/reddit/feeds/ui/events/OnClickLink;",
    name = "<init>",
    parameters = listOf(
        "Ljava/lang/String;", "Ljava/lang/String;", "Z", "L", "Z",
        "Lcom/reddit/ads/analytics/ClickLocation;", "L", "Ljava/lang/Integer;", "I",
    ),
)
