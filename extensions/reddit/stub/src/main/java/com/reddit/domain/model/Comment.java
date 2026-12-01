/*
 * Adapted from https://github.com/MorpheApp/morphe-patches at 6cad6cf73467cf2985881e00644330fd1bffac4a.
 * Original notices are preserved below; licenses are in docs/upstream-reddit/.
 */
package com.reddit.domain.model;

@SuppressWarnings("unused")
public final class Comment extends IComment {
    public String getKindWithId() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getCollapsed() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getAuthor() {
        throw new UnsupportedOperationException("Stub");
    }

    /**
     * Added during patching by the Remember collapsed comments and AutoModerator comments patches.
     */
    public void patch_setCollapsed(boolean collapsed) {
        throw new UnsupportedOperationException("Stub");
    }

    /**
     * Copy of the original getCollapsed(), added during patching by the Remember collapsed comments patch.
     */
    public boolean patch_getRawCollapsed() {
        throw new UnsupportedOperationException("Stub");
    }
}
