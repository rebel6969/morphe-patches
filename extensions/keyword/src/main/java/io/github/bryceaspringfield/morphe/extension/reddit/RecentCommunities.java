/*
 * Adapted from https://github.com/bryceaspringfield/morphe-reddit-keyword-filter/blob/d442065d5f6084b097e7945a3fce5ec0757e1488/extensions/extension/src/main/java/io/github/bryceaspringfield/morphe/extension/reddit/RecentCommunities.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package io.github.bryceaspringfield.morphe.extension.reddit;

import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.RECENT_COMMUNITIES;
import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.getString;
import static io.github.bryceaspringfield.morphe.extension.reddit.FilterSettings.putString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class RecentCommunities {

    private static final int MAX_KEPT = 30;
    private static volatile String last = "";

    private RecentCommunities() {
    }

    static void visited(String community) {
        if (community == null) return;
        String trimmed = community.trim();
        String name = trimmed.regionMatches(true, 0, "r/", 0, 2) ? trimmed.substring(2) : trimmed;
        if (name.isEmpty() || name.equalsIgnoreCase(last)) return;
        last = name;
        List<String> names = list();
        names.removeIf(n -> n.equalsIgnoreCase(name));
        names.add(0, name);
        while (names.size() > MAX_KEPT) names.remove(names.size() - 1);
        putString(RECENT_COMMUNITIES, String.join("\n", names));
    }

    static List<String> list() {
        List<String> names = new ArrayList<>();
        for (String line : getString(RECENT_COMMUNITIES, "").split("\n")) {
            if (!line.trim().isEmpty()) names.add(line.trim());
        }
        return names;
    }
}
