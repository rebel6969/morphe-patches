/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/domain/model/Comment.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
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

    public AccountType getAccountType() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getStickied() {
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
