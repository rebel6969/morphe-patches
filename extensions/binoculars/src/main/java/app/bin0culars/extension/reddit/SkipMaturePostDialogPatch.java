/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/extensions/extension/src/main/java/app/bin0culars/extension/reddit/SkipMaturePostDialogPatch.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.extension.reddit;

import app.bin0culars.extension.reddit.settings.BinocularsMods;

public final class SkipMaturePostDialogPatch {

    private SkipMaturePostDialogPatch() {}

    public static boolean skipDialog(boolean shown) {
        return shown || BinocularsMods.isEnabled("skip_mature_post_dialog");
    }
}
