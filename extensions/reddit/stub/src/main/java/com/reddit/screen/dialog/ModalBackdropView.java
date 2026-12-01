/*
 * Adapted from https://github.com/MorpheApp/morphe-patches at 6cad6cf73467cf2985881e00644330fd1bffac4a.
 * Original notices are preserved below; licenses are in docs/upstream-reddit/.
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
