/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.morphe

import com.google.gson.JsonObject
import com.google.gson.JsonParser
import java.io.File
import org.junit.Assert.*
import org.junit.Test

/** Cross-app identity, deduplication and user-selected content policy are release contracts. */
class CombinedCatalogTest {
    private fun json(path: String) = JsonParser.parseString(File(RepoFiles.root, path).readText())
    private fun rows() = json("patches-list.json").asJsonObject.getAsJsonArray("patches").map { it.asJsonObject }
    private fun targets(row: JsonObject): Set<String> = row.get("compatiblePackages")
        ?.takeUnless { it.isJsonNull }?.asJsonObject?.keySet().orEmpty()

    @Test fun `adding Reddit preserves every original Plus catalog entry`() {
        val baseline = json("patches/src/test/resources/plus-catalog-1.0.2.json").asJsonArray
            .map { it.asJsonObject }
        val actual = rows().filter { "com.reddit.frontpage" !in targets(it) && "com.truecaller" !in targets(it) }
        assertEquals(baseline.map { it["name"].asString }, actual.map { it["name"].asString })
        assertEquals(baseline.associate { it["name"].asString to it["use"].asBoolean },
            actual.associate { it["name"].asString to it["use"].asBoolean })
        val plusRows = actual.filter { "org.telegram.plus" in targets(it) }
        assertEquals(79, plusRows.size)
        plusRows.forEach { row ->
            assertEquals(listOf("13.4.3.0"),
                row.getAsJsonObject("compatiblePackages").getAsJsonArray("org.telegram.plus").map { it.asString })
        }
    }

    @Test fun `each app has unique choices and no selectable identity replacement`() {
        val all = rows()
        for (pkg in all.flatMap { targets(it) }.toSet()) {
            val names = all.filter { targets(it).isEmpty() || pkg in targets(it) }.map { it["name"].asString }
            assertEquals("duplicate patch names for $pkg", names.size, names.toSet().size)
        }
        val forbidden = setOf("HushTelegram icon and name", "Black and white launch logo", "App icon",
            "Custom branding name for Reddit", "Morphe branding", "Clone app", "Change package name",
            "Disable Play Store updates", "Reroute API calls")
        assertTrue(all.none { it["name"].asString in forbidden })
    }

    @Test fun `every reviewed Reddit entry has an accountable outcome`() {
        val coverage = json("docs/reddit-provider-coverage.json").asJsonObject
        val entries = coverage.getAsJsonArray("entries")
        assertEquals(177, entries.size())
        val names = rows().filter { "com.reddit.frontpage" in targets(it) }.map { it["name"].asString }.toSet()
        val mapped = mutableSetOf<String>()
        entries.forEach {
            val entry = it.asJsonObject
            if (entry["status"].asString == "excluded") {
                assertTrue(entry["reason"].asString.length > 20)
            } else {
                val canonical = entry.getAsJsonArray("canonical_patches").map { p -> p.asString }
                assertTrue(canonical.isNotEmpty())
                assertTrue("unavailable mapping $canonical", names.containsAll(canonical))
                mapped.addAll(canonical)
            }
        }
        assertEquals(names, mapped)
    }

    @Test fun `conflicting content policies and unconfigured proxy remain opt-in`() {
        val kept = setOf("Block NSFW content", "Permanently disable NSFW content", "Local content gates", "Proxy", "Employee Debug Flags")
        val choices = rows().filter { "com.reddit.frontpage" in targets(it) }.associateBy { it["name"].asString }
        kept.forEach { assertFalse("$it must be opt-in", choices.getValue(it)["use"].asBoolean) }
        val excluded = json("docs/reddit-provider-coverage.json").asJsonObject
            .getAsJsonObject("verification_selection_exclusions").keySet()
        assertEquals(kept, excluded)
    }
}
