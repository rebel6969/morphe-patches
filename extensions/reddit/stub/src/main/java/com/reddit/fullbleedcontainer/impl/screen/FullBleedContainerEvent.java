/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/fullbleedcontainer/impl/screen/FullBleedContainerEvent.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.fullbleedcontainer.impl.screen;

@SuppressWarnings("unused")
public abstract class FullBleedContainerEvent {
    public static final class OnVideoClicked extends FullBleedContainerEvent {
        public OnVideoClicked(String mediaId) {
            throw new UnsupportedOperationException("Stub");
        }
    }
}
