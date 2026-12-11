/*
 * Adapted from https://github.com/bryceaspringfield/morphe-reddit-keyword-filter/blob/06dd403fdb877768ccf080241e0704900c887abf/extensions/reddit/src/main/java/io/github/bryceaspringfield/morphe/extension/reddit/GoldEffects.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package io.github.bryceaspringfield.morphe.extension.reddit;

import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.NO_GOLD_EFFECTS;
import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.getBoolean;

final class GoldEffects {

    private GoldEffects() {
    }

    static boolean goldFlashEnabled(boolean gilded) {
        return gilded && !getBoolean(NO_GOLD_EFFECTS);
    }
}
