/*
 * Adapted from https://github.com/nullfieldloop/redditpatch/blob/aa8b4095353eb673fbf7ebce2420137f481c3083/patches/src/main/kotlin/app/morphe/patches/reddit/AppCompatibility.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
/*
 * Copyright 2026 nullfieldloop.
 *
 * Licensed under the GNU General Public License v3.0 (see LICENSE).
 */

package app.rebel6969.redditpatch.patches.reddit

import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object AppCompatibility {
    internal const val REDDIT_VERSION = "2026.50.0"

    internal val Reddit = Compatibility(
        name = "Reddit",
        packageName = "com.reddit.frontpage",
        targets = listOf(
            AppTarget(
                version = REDDIT_VERSION,
                minSdk = 29,
            ),
        ),
    )
}
