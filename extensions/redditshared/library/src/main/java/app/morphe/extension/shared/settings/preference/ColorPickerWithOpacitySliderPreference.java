/*
 * Adapted from https://github.com/MorpheApp/morphe-patches at 6cad6cf73467cf2985881e00644330fd1bffac4a.
 * Original notices are preserved below; licenses are in docs/upstream-reddit/.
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
