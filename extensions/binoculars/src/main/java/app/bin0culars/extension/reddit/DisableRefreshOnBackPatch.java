/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/extensions/extension/src/main/java/app/bin0culars/extension/reddit/DisableRefreshOnBackPatch.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.extension.reddit;

import app.bin0culars.extension.reddit.settings.BinocularsMods;

public final class DisableRefreshOnBackPatch {

    private DisableRefreshOnBackPatch() {}

    public static boolean feedScrolled(boolean scrolled) {
        if (BinocularsMods.isEnabled("disable_refresh_on_back")) {
            return false;
        }
        return scrolled;
    }

    public static boolean alwaysShowExitHint(boolean show) {
        if (BinocularsMods.isEnabled("disable_refresh_on_back")) {
            return true;
        }
        return show;
    }
}
