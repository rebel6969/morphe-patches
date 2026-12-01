/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/extensions/extension/src/main/java/app/bin0culars/extension/reddit/settings/DrawerModsShortcut.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.extension.reddit.settings;

import java.util.ArrayList;
import java.util.List;

public final class DrawerModsShortcut {

    private DrawerModsShortcut() {
    }

    private static Object modsItem(Object presenter) {
        // Modified during patching.
        return null;
    }

    private static List<?> drawerItems(Object presenter) {
        // Modified during patching.
        return null;
    }

    private static void setDrawerItems(Object presenter, List<?> items) {
        // Modified during patching.
    }

    public static void onDrawerListBuilt(Object presenter) {
        try {
            if (presenter == null) {
                return;
            }
            List<?> list = drawerItems(presenter);
            Object mods = modsItem(presenter);
            if (list != null && mods != null) {
                int index = -1;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i) == mods) {
                        index = i;
                        break;
                    }
                }
                if (index != 0) {
                    List<Object> copy = new ArrayList<>(list);
                    if (index > 0) {
                        copy.remove(index);
                    }
                    copy.add(0, mods);
                    setDrawerItems(presenter, copy);
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
