/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/patches/reddit/layout/moderation/autoenforcebanner/HideAutoEnforceBannerPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.patches.reddit.layout.moderation.autoenforcebanner

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.addInstructionsAtControlFlowLabel
import app.rebel6969.reddit.util.withoutTargetVersion
import dev.jkcarino.adobo.patches.reddit.misc.firebase.spoofCertificateHashPatch
import dev.jkcarino.adobo.patches.reddit.shared.COMPATIBILITY_REDDIT
import dev.jkcarino.adobo.patches.shared.UnitFingerprint

@Suppress("unused")
val hideAutoEnforceBannerPatch = patch(
    name = "Hide mod queue's auto-enforce banner",
    description = "Hide the auto-enforce promotion banner in the mod queue.",
    default = false
) {
    compatibleWith(COMPATIBILITY_REDDIT.withoutTargetVersion("2026.50.0", "2026.48.0"))

    dependsOn(spoofCertificateHashPatch)

    execute {
        AutoEnforceBannerFingerprint.method.apply {
            val unit = UnitFingerprint.instructionMatches.last().fieldReference
            val bannerBranchIndex = AutoEnforceBannerFingerprint.instructionMatches[1].index

            addInstructionsAtControlFlowLabel(
                insertIndex = bannerBranchIndex,
                instructions = """
                    sget-object v1, ${unit.definingClass}->${unit.name}:${unit.type}
                    return-object v1
                """
            )
        }
    }
}
