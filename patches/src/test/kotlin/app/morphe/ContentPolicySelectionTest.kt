/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.morphe

import app.morphe.patcher.patch.PatchException
import app.rebel6969.reddit.util.ContentPolicy
import app.rebel6969.reddit.util.ContentPolicySelection
import org.junit.Assert.*
import org.junit.Test

class ContentPolicySelectionTest {
    @Test fun `opposite forced policies are rejected in either execution order`() {
        val pairs = listOf(
            ContentPolicy.BLOCK to ContentPolicy.BYPASS,
            ContentPolicy.BYPASS to ContentPolicy.BLOCK,
            ContentPolicy.PERMANENT_DISABLE to ContentPolicy.BYPASS,
            ContentPolicy.BYPASS to ContentPolicy.PERMANENT_DISABLE,
            ContentPolicy.BLOCK to ContentPolicy.PERMANENT_DISABLE,
            ContentPolicy.PERMANENT_DISABLE to ContentPolicy.BLOCK,
        )
        for ((first, second) in pairs) {
            ContentPolicySelection.reset()
            ContentPolicySelection.select(first)
            val failure = runCatching { ContentPolicySelection.select(second) }.exceptionOrNull()
            assertTrue(failure is PatchException)
            assertTrue(failure!!.message!!.contains("preserve current Reddit settings"))
        }
    }
    @Test fun `a new patching run can choose a different policy`() {
        ContentPolicySelection.reset()
        ContentPolicySelection.select(ContentPolicy.BLOCK)
        ContentPolicySelection.select(ContentPolicy.BLOCK)
        ContentPolicySelection.reset()
        ContentPolicySelection.select(ContentPolicy.BYPASS)
        ContentPolicySelection.reset()
    }
}
