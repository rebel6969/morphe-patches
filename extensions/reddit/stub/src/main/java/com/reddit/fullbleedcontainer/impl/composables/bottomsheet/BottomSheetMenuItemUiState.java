/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/fullbleedcontainer/impl/composables/bottomsheet/BottomSheetMenuItemUiState.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.fullbleedcontainer.impl.composables.bottomsheet;

import com.reddit.fullbleedcontainer.impl.screen.FullBleedContainerEvent;
import com.reddit.fullbleedplayer.composables.IconType;

@SuppressWarnings("unused")
public final class BottomSheetMenuItemUiState {
    public BottomSheetMenuItemUiState(IconType icon, String title, boolean destructive,
                                      FullBleedContainerEvent event) {
        throw new UnsupportedOperationException("Stub");
    }
}
