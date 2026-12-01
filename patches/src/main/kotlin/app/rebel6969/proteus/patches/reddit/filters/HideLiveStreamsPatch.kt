/*
 * Adapted from https://github.com/ineednotitle/Proteus-Patches/blob/9d5c9a1bd4704ffaf77ed48f59775e44ed4b9651/patches/src/main/kotlin/app/template/patches/reddit/filters/HideLiveStreamsPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.proteus.patches.reddit.filters

import app.morphe.patcher.patch.bytecodePatch
import app.rebel6969.proteus.patches.shared.Constants.REDDIT_COMPATIBILITY
import app.rebel6969.proteus.patches.reddit.shared.injectListingChildrenFilter

/**
 * Hide live streams — Reddit (com.reddit.frontpage)
 *
 * Drops live/broadcast post rows. Detection is conservative: a non-empty
 * websocket playback URL, a live update/thread GraphQL typename, or a
 * `/live/` permalink. Regular posts whose title merely mentions "live" are
 * kept. Off by default.
 */
@Suppress("unused")
val redditHideLiveStreamsPatch = bytecodePatch(
    name = "Hide live streams",
    description = "Hides live streams and broadcasts in feeds and listings. " +
        "Client-side only; included by default.",
    default = true,
) {
    compatibleWith(REDDIT_COMPATIBILITY)

    extendWith("extensions/proteus.mpe")

    execute {
        injectListingChildrenFilter(
            helperMethod = "hideLiveStreams",
            logTag = "Hide live streams",
        )
    }
}
