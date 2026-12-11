/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.morphe

import com.google.gson.JsonParser
import java.io.File
import org.junit.Assert.*
import org.junit.Test

/** Manager reads Patch.default; desktop-only options must not hide incomplete Manager defaults. */
class RedditDefaultSelectionPolicyTest {
    @Test fun `Manager defaults include every tested latest Reddit choice`() {
        val root = RepoFiles.root
        val catalog = JsonParser.parseString(File(root, "patches-list.json").readText())
            .asJsonObject.getAsJsonArray("patches").map { it.asJsonObject }
        val reddit = catalog.filter { row -> row.get("compatibility")?.takeUnless { it.isJsonNull }?.asJsonArray?.any {
            it.asJsonObject["packageName"].asString == "com.reddit.frontpage"
        } == true }
        assertEquals(124, reddit.size)
        val ledger = JsonParser.parseString(File(root, "docs/reddit-provider-coverage.json").readText()).asJsonObject
        val excluded = ledger.getAsJsonObject("verification_selection_exclusions").keySet() +
            ledger.getAsJsonObject("latest_version_unavailable").keySet()
        assertEquals(7, excluded.size)
        assertEquals(excluded, reddit.filter { !it["use"].asBoolean }.map { it["name"].asString }.toSet())
        val latest = reddit.filter { row -> row.getAsJsonArray("compatibility").any { c ->
            val compatibility = c.asJsonObject
            compatibility["packageName"].asString == "com.reddit.frontpage" &&
                compatibility.getAsJsonArray("targets").any { it.asJsonObject["version"].asString == "2026.50.0" }
        } }
        assertEquals(122, latest.size)
        assertEquals(117, latest.count { it["use"].asBoolean })
        assertTrue(reddit.filter { it["use"].asBoolean }.all { it in latest })
    }
}
