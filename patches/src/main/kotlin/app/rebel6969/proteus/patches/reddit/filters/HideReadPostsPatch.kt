/*
 * Adapted from https://github.com/ineednotitle/Proteus-Patches/blob/9d5c9a1bd4704ffaf77ed48f59775e44ed4b9651/patches/src/main/kotlin/app/template/patches/reddit/filters/HideReadPostsPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.proteus.patches.reddit.filters

import app.morphe.patcher.patch.bytecodePatch
import app.rebel6969.proteus.patches.shared.Constants.REDDIT_COMPATIBILITY
import app.rebel6969.proteus.patches.reddit.shared.injectListingChildrenFilter

/**
 * Hide read posts — Reddit (com.reddit.frontpage)
 *
 * Drops post rows that Reddit has marked as read/visited (`Link.isRead()`).
 * The client still receives the post, so the feed can show gaps until the next
 * refresh; this is a render-time filter, not a server-side query change.
 *
 * The helper resolves the model reflectively, so renamed R8 model classes do
 * not break the patch. If the read getter cannot be resolved the row is kept
 * (fail-safe). Off by default because hiding rows changes the reading flow.
 */
@Suppress("unused")
val redditHideReadPostsPatch = bytecodePatch(
    name = "Hide read posts",
    description = "Hides posts Reddit has marked as read/visited in feeds and listings. " +
        "Client-side only; included by default.",
    default = true,
) {
    compatibleWith(REDDIT_COMPATIBILITY)

    extendWith("extensions/proteus.mpe")

    execute {
        injectListingChildrenFilter(
            helperMethod = "hideReadPosts",
            logTag = "Hide read posts",
        )
    }
}
