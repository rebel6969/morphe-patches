/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/screen/dialog/ModalBackdropView.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.screen.dialog;

import android.content.Context;
import android.view.ViewGroup;

/**
 * A ConstraintLayout in the app.
 */
@SuppressWarnings("unused")
public abstract class ModalBackdropView extends ViewGroup {
    public ModalBackdropView(Context context) {
        super(context);
        throw new UnsupportedOperationException("Stub");
    }

    public void setBackdropAlpha(float alpha) {
        throw new UnsupportedOperationException("Stub");
    }
}
