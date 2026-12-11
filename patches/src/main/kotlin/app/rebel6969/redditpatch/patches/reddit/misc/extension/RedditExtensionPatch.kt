/*
 * Adapted from https://github.com/nullfieldloop/redditpatch/blob/aa8b4095353eb673fbf7ebce2420137f481c3083/patches/src/main/kotlin/app/morphe/patches/reddit/misc/extension/RedditExtensionPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
/*
 * Copyright 2026 nullfieldloop.
 *
 * Licensed under the GNU General Public License v3.0 (see LICENSE).
 */

package app.rebel6969.redditpatch.patches.reddit.misc.extension

import app.morphe.patcher.patch.patch

/**
 * Bundles the `extensions/redditpatch.mpe` runtime helper extension into the patched APK.
 */
internal val redditExtensionPatch = patch(default = false) {
    extendWith("extensions/redditpatch.mpe")
}
