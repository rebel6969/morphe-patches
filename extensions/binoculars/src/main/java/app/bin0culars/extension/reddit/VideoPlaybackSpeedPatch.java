/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/extensions/extension/src/main/java/app/bin0culars/extension/reddit/VideoPlaybackSpeedPatch.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.extension.reddit;

import app.bin0culars.extension.reddit.settings.BinocularsMods;

public final class VideoPlaybackSpeedPatch {

    private static Class<?> variantClass;

    private VideoPlaybackSpeedPatch() {}

    public static Object variant(Object original) {
        try {
            if (!BinocularsMods.isEnabled("video_playback_speed")) {
                return original;
            }
            if (variantClass == null) {
                variantClass = Class.forName("com.reddit.features.VideoPlaybackSpeedVariant");
            }
            String choice = BinocularsMods.getChoice("video_playback_speed_controls");
            String variantName = "menu".equals(choice) ? "OVERFLOW_MENU" : "COMBINED_WITH_LOCK";
            @SuppressWarnings({"unchecked", "rawtypes"})
            Object variant = Enum.valueOf((Class<Enum>) variantClass, variantName);
            return variant;
        } catch (Throwable ignored) {
            return original;
        }
    }
}
