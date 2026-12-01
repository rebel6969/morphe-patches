/*
 * Adapted from https://github.com/ineednotitle/Proteus-Patches/blob/9d5c9a1bd4704ffaf77ed48f59775e44ed4b9651/patches/src/main/kotlin/app/template/patches/reddit/filters/HideCrosspostsPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.proteus.patches.reddit.filters

import app.morphe.patcher.patch.bytecodePatch
import app.rebel6969.proteus.patches.shared.Constants.REDDIT_COMPATIBILITY
import app.rebel6969.proteus.patches.reddit.shared.injectListingChildrenFilter

/**
 * Hide crossposts — Reddit (com.reddit.frontpage)
 *
 * Drops crosspost rows by checking the model's crosspost parent list and
 * crosspost count. Ordinary posts, ads and comments are kept. Off by default.
 */
@Suppress("unused")
val redditHideCrosspostsPatch = bytecodePatch(
    name = "Hide crossposts",
    description = "Hides crossposts in feeds and listings, keeping ordinary posts and comments. " +
        "Client-side only; included by default.",
    default = true,
) {
    compatibleWith(REDDIT_COMPATIBILITY)

    extendWith("extensions/proteus.mpe")

    execute {
        injectListingChildrenFilter(
            helperMethod = "hideCrossposts",
            logTag = "Hide crossposts",
        )
    }
}
