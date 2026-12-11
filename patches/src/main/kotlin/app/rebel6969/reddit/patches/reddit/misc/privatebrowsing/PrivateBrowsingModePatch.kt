/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches/pull/5161
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to this code.
 */

package app.rebel6969.reddit.patches.reddit.misc.privatebrowsing

import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.addInstructionsAtControlFlowLabel
import app.rebel6969.reddit.patches.reddit.misc.settings.settingsPatch
import app.rebel6969.reddit.patches.reddit.misc.version.is_2026_43_0_or_greater
import app.rebel6969.reddit.patches.reddit.misc.version.is_2026_48_0_or_greater
import app.rebel6969.reddit.patches.reddit.misc.version.versionCheckPatch
import app.rebel6969.reddit.patches.reddit.shared.Constants.COMPATIBILITY_REDDIT
import app.rebel6969.reddit.util.findInstructionIndicesReversedOrThrow
import app.rebel6969.reddit.util.setExtensionIsPatchIncluded
import app.rebel6969.reddit.util.withoutTargetVersion
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import java.util.logging.Logger

private const val EXTENSION_CLASS =
    "Lapp/morphe/extension/reddit/patches/PrivateBrowsingModePatch;"

@Suppress("unused")
val privateBrowsingModePatch = patch(
    name = "Private browsing mode",
    description = "Adds an option to choose whether private browsing uses Anonymous Browsing or Incognito. " +
            "This patch works with Reddit 2026.43.0 to 2026.47.0 and is opt-in; Anonymous Browsing was removed in 2026.48.0.",
    default = false
) {
    compatibleWith(COMPATIBILITY_REDDIT.withoutTargetVersion("2026.50.0", "2026.49.0", "2026.48.2"))

    dependsOn(settingsPatch, versionCheckPatch)

    execute {
        if (!is_2026_43_0_or_greater) {
            return@execute Logger.getLogger(this::class.java.name).warning(
                "'Private browsing mode' requires Reddit 2026.43.0+"
            )
        }
        // Reddit 2026.48.0 removed Anonymous Browsing and always uses Incognito.
        if (is_2026_48_0_or_greater) {
            return@execute Logger.getLogger(this::class.java.name).warning(
                "'Private browsing mode' does not work with Reddit 2026.48.0 and later, which removed Anonymous Browsing"
            )
        }

        IncognitoRevampEnabledFingerprint.method.apply {
            findInstructionIndicesReversedOrThrow(Opcode.RETURN).forEach { index ->
                val register = getInstruction<OneRegisterInstruction>(index).registerA

                addInstructionsAtControlFlowLabel(
                    index,
                    """
                        invoke-static { v$register }, $EXTENSION_CLASS->isIncognitoEnabled(Z)Z
                        move-result v$register
                    """
                )
            }
        }

        setExtensionIsPatchIncluded(EXTENSION_CLASS)
    }
}
