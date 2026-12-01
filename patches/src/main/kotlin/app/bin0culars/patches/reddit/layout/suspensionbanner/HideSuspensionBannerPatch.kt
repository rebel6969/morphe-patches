/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/suspensionbanner/HideSuspensionBannerPatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.suspensionbanner

import app.bin0culars.patches.reddit.misc.settings.BinocularsModsSection.FEED
import app.bin0culars.patches.reddit.misc.settings.BinocularsModsSetting
import app.bin0culars.patches.reddit.misc.settings.addBinocularsModsSetting
import app.bin0culars.patches.reddit.misc.settings.binocularsModsSettingsPatch
import app.bin0culars.patches.reddit.shared.Constants.COMPATIBILITY_REDDIT
import app.morphe.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.smali.ExternalLabel

private const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/HideSuspensionBannerPatch;"

@Suppress("unused")
val hideSuspensionBannerPatch =
    patch(
        name = "Hide suspension banner",
        description = "Adds an option to hide the banner Reddit shows while your account is suspended or permanently banned. Turn it on in Settings → bin0culars mods.",
        default = true,
    ) {
        compatibleWith(COMPATIBILITY_REDDIT)
        dependsOn(binocularsModsSettingsPatch)
        extendWith("extensions/binoculars.mpe")

        execute {
            addBinocularsModsSetting(
                BinocularsModsSetting(
                    key = "hide_suspension_banner",
                    section = FEED,
                    title = "Hide suspension banner",
                    summary = "Hides the banner shown while your account is suspended or permanently banned. The suspension itself still applies.",
                    default = false,
                ),
            )

            val method = ShouldShowSuspendedBannerFingerprint.method
            val showBanner = method.getInstruction(0)

            val smali =
                """
                    invoke-static {}, $EXTENSION_CLASS->isEnabled()Z
                    move-result v0
                    if-eqz v0, :show_banner
                    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
                    return-object v0
                """.trimIndent()

            method.addInstructionsWithLabels(
                0,
                smali,
                ExternalLabel("show_banner", showBanner),
            )
        }
    }
