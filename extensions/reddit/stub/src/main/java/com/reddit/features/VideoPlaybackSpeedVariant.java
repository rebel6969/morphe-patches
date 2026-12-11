/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/features/VideoPlaybackSpeedVariant.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.features;

@SuppressWarnings("unused")
public enum VideoPlaybackSpeedVariant {
    CONTROL,
    HOLD_TO_SPEED_NO_LOCK,
    HOLD_TO_SPEED_WITH_LOCK,
    OVERFLOW_MENU,
    COMBINED_WITH_LOCK
}
