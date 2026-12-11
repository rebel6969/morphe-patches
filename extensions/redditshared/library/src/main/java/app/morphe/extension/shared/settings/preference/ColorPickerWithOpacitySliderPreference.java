/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/shared/library/src/main/java/app/morphe/extension/shared/settings/preference/ColorPickerWithOpacitySliderPreference.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.morphe.extension.shared.settings.preference;

import android.content.Context;
import android.util.AttributeSet;

/**
 * Extended ColorPickerPreference that enables the opacity slider for color selection.
 */
@SuppressWarnings("unused")
public class ColorPickerWithOpacitySliderPreference extends ColorPickerPreference {

    public ColorPickerWithOpacitySliderPreference(Context context) {
        super(context);
        init();
    }

    public ColorPickerWithOpacitySliderPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ColorPickerWithOpacitySliderPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    /**
     * Initialize the preference with opacity slider enabled.
     */
    private void init() {
        // Enable the opacity slider for alpha channel support.
        setOpacitySliderEnabled(true);
    }
}
