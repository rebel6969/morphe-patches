/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.rebel6969.reddit.util

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch

internal enum class ContentPolicy { BLOCK, PERMANENT_DISABLE, BYPASS }

/** Forced content policies are alternatives, never two layers to apply together. */
internal object ContentPolicySelection {
    private var selected: ContentPolicy? = null
    fun reset() { selected = null }
    fun select(policy: ContentPolicy) {
        if (selected != null && selected != policy) {
            throw PatchException(
                "Block NSFW content, Permanently disable NSFW content, and Local content gates " +
                    "are conflicting policies. Select at most one, or leave all unselected to " +
                    "preserve current Reddit settings.",
            )
        }
        selected = policy
    }
}

internal val contentPolicyGuardPatch = patch {
    execute { ContentPolicySelection.reset() }
}
