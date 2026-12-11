/*
 * Adapted from https://github.com/bryceaspringfield/morphe-reddit-keyword-filter/blob/06dd403fdb877768ccf080241e0704900c887abf/extensions/reddit/src/main/java/io/github/bryceaspringfield/morphe/extension/reddit/Features.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package io.github.bryceaspringfield.morphe.extension.reddit;

final class Features {

    private Features() {
    }

    static boolean filters() {
        return false;
    }

    static boolean navigation() {
        return false;
    }

    static boolean startPage() {
        return false;
    }

    static boolean trending() {
        return false;
    }

    static boolean media() {
        return false;
    }

    static boolean refreshRate() {
        return false;
    }

    static boolean network() {
        return false;
    }

    static boolean gold() {
        return false;
    }

    static boolean goldEffects() {
        return false;
    }

    static boolean hidePremiumPromos() {
        return false;
    }
}
