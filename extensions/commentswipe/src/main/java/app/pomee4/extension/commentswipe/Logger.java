/*
 * Adapted from https://github.com/pomee4/morphe-patches/blob/02f9fb7bad2303e46d825e1edfdf3f67899911c4/extensions/commentswipe/src/main/java/app/pomee4/extension/commentswipe/Logger.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.pomee4.extension.commentswipe;

import android.util.Log;

final class Logger {
    private static final String TAG = "pomee4: CommentSwipe";

    interface LogMessage {
        String build();
    }

    private Logger() {
    }

    static void printDebug(LogMessage message) {
        if (Log.isLoggable(TAG, Log.DEBUG)) Log.d(TAG, message.build());
    }

    static void printException(LogMessage message, Throwable ex) {
        Log.e(TAG, message.build(), ex);
    }
}
