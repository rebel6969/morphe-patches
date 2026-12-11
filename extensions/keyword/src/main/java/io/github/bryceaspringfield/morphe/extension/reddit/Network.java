/*
 * Adapted from https://github.com/bryceaspringfield/morphe-reddit-keyword-filter/blob/06dd403fdb877768ccf080241e0704900c887abf/extensions/reddit/src/main/java/io/github/bryceaspringfield/morphe/extension/reddit/Network.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package io.github.bryceaspringfield.morphe.extension.reddit;

import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.DISABLE_QUIC;
import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.getBoolean;

final class Network {

    private Network() {
    }

    static boolean quicEnabled(boolean requested) {
        return requested && !getBoolean(DISABLE_QUIC);
    }
}
