/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/deeplink/PostSubmitDeeplinkModule.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.deeplink;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

@SuppressWarnings("unused")
public final class PostSubmitDeeplinkModule {
    public static Intent submit(Context context, Bundle extras) {
        throw new UnsupportedOperationException("Stub");
    }
}
