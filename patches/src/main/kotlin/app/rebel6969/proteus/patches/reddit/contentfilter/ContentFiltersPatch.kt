/*
 * Adapted from https://github.com/ineednotitle/Proteus-Patches/blob/9d5c9a1bd4704ffaf77ed48f59775e44ed4b9651/patches/src/main/kotlin/app/template/patches/reddit/contentfilter/ContentFiltersPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.proteus.patches.reddit.contentfilter

import app.rebel6969.reddit.util.ContentPolicy
import app.rebel6969.reddit.util.ContentPolicySelection
import app.rebel6969.reddit.util.contentPolicyGuardPatch
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.booleanOption
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.string
import app.rebel6969.proteus.patches.reddit.premium.AccountFromJsonFingerprint
import app.rebel6969.proteus.patches.reddit.premium.AccountJsonAdapterConstructorFingerprint
import app.rebel6969.proteus.patches.reddit.premium.forceAccountFlags
import app.rebel6969.proteus.patches.reddit.shared.REDDIT_CONTENT_FILTER_HELPER
import app.rebel6969.proteus.patches.reddit.shared.injectListingChildrenFilter
import app.rebel6969.proteus.patches.shared.Constants.REDDIT_COMPATIBILITY
import app.rebel6969.proteus.patches.shared.matchAllMethodIndicesForEach
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import java.util.Base64

/**
 * Content filters — Reddit (com.reddit.frontpage)
 *
 * Two behaviours in one opt-in patch:
 *
 *   1. USER FILTERS — patch-time keyword, community, author and flair rules are
 *      applied to `Listing.children` (the same deserialization choke point used
 *      by "Remove ads").  The extension reads title/body/selftext/flair/author/
 *      subreddit reflectively, so obfuscated model names do not break the
 *      build.  Flair rules may be scoped with `community::flair`.  Comments can
 *      optionally be filtered too.
 *   2. BUILT-IN GATES — locally neutralises Reddit's over-18 / NSFW / spoiler /
 *      quarantine gating: known account preference booleans are forced at the
 *      AccountJsonAdapter.fromJson choke point, and the extension clears
 *      gate-shaped boolean fields on returned models (blur, NSFW, spoiler,
 *      quarantine, filtered, etc.).  This is best-effort: R8 may rename those
 *      fields, and content that Reddit never returns (server-side filters,
 *      quarantined communities, age assurance) cannot be restored.
 *
 * Configuration is baked into the helper by rewriting every `const-string`
 * carrying [CONFIG_PLACEHOLDER] with a Base64 blob, so the listing hooks need
 * only one register (the children list).  No runtime settings UI is added;
 * repatch to change the rules.
 *
 * The helper deliberately returns the placeholder from a method rather than a
 * `static final` field: D8 encodes constant static String fields as DEX static
 * field initial values and removes their `<clinit>` assignment.  A `<clinit>`
 * fingerprint therefore failed on Patcher 2.2.0 / Reddit 2026.42.0 (device
 * report).  Replacing the string constant itself is immune to that folding.
 */
private const val CONFIG_PLACEHOLDER = "PROTEUS_REDDIT_FILTER_CONFIG_V1"

private fun encodeField(value: String?): String =
    Base64.getUrlEncoder().encodeToString((value ?: "").toByteArray(Charsets.UTF_8))

@Suppress("unused")
val redditContentFiltersPatch = bytecodePatch(
    name = "Local content gates",
    description = "Locally bypasses NSFW, spoiler and quarantine gates and over-18 flags. " +
        "Server-side filtering still applies. Opt-in: changes local mature-content policy.",
    default = false,
) {
    compatibleWith(REDDIT_COMPATIBILITY)
    dependsOn(contentPolicyGuardPatch)

    extendWith("extensions/proteus.mpe")


    execute {
        ContentPolicySelection.select(ContentPolicy.BYPASS)
        // Base64 keeps arbitrary user text out of the smali string grammar.
        // Five URL-safe fields: keywords|communities|authors|flairs|flags.
        val config = listOf(
            encodeField(""),
            encodeField(""),
            encodeField(""),
            encodeField(""),
            encodeField(
                listOf(
                    "mode=any",
                    "bypass=1",
                    "comments=0",
                ).joinToString(";"),
            ),
        ).joinToString("|")

        // D8 may keep the placeholder in patchConfig() or inline it into
        // config(); replace every occurrence so whichever one feeds
        // Config.parse() carries the real config.  The placeholder is unique to
        // the extension, so a global string scan (same as replaceStringPatch)
        // is safe and does not depend on the class/method D8 chose.
        // Indexes are visited last to first, so replacements do not invalidate
        // each other.
        var replacements = 0
        string(CONFIG_PLACEHOLDER).matchAllMethodIndicesForEach(requireMatches = false) { index ->
            val register = getInstruction<OneRegisterInstruction>(index).registerA
            replaceInstruction(index, "const-string v$register, \"$config\"")
            replacements++
        }
        if (replacements == 0) {
            throw PatchException(
                "Content filters: config placeholder '$CONFIG_PLACEHOLDER' not found in " +
                    "$REDDIT_CONTENT_FILTER_HELPER. Rebuild the extension module.",
            )
        }
        println(
            "Content filters: baked ${config.length}-character config into " +
                "$replacements helper constant(s).",
        )

        injectListingChildrenFilter(
            helperMethod = "filterContent",
            logTag = "Content filters",
        )

        if (true) {
            // Account-level content preferences.  Missing keys are skipped by
            // forceAccountFlags; the whole layer is optional so an adapter
            // layout change cannot break the user filters.
            runCatching {
                forceAccountFlags(
                    AccountFromJsonFingerprint.method,
                    AccountJsonAdapterConstructorFingerprint.method,
                    listOf(
                        "over_18" to true,
                        "search_include_over_18" to true,
                        "show_nsfw" to true,
                        "show_mature_content" to true,
                        "show_spoilers" to true,
                        "blur_nsfw" to false,
                        "blur_nsfw_images" to false,
                        "hide_nsfw" to false,
                        "hide_spoilers" to false,
                    ),
                    "Content filters",
                )
            }.onFailure {
                println("Content filters: account content-preference layer skipped: ${it.message}")
            }
        }
    }
}
