/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/bottombar/DisableBottomBarAutoHidePatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.bottombar

import app.bin0culars.patches.reddit.misc.settings.BinocularsModsGroup.NAV_BEHAVIOUR
import app.bin0culars.patches.reddit.misc.settings.BinocularsModsSection.NAVIGATION
import app.bin0culars.patches.reddit.misc.settings.BinocularsModsSetting
import app.bin0culars.patches.reddit.misc.settings.addBinocularsModsSetting
import app.bin0culars.patches.reddit.misc.settings.binocularsModsSettingsPatch
import app.bin0culars.patches.reddit.shared.Constants.COMPATIBILITY_REDDIT
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

private const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/DisableBottomBarAutoHidePatch;"

@Suppress("unused")
val disableBottomBarAutoHidePatch =
    patch(
        name = null,
        description = "Keeps the bottom navigation bar visible while scrolling. Turn it on in Settings → bin0culars mods.",
        default = true,
    ) {
        compatibleWith(COMPATIBILITY_REDDIT)
        dependsOn(binocularsModsSettingsPatch)
        extendWith("extensions/binoculars.mpe")

        execute {
            addBinocularsModsSetting(
                BinocularsModsSetting(
                    key = "disable_bottom_bar_auto_hide",
                    section = NAVIGATION,
                    title = "Keep bar visible while scrolling",
                    summary = "Stops the navigation bar from sliding away when you scroll.",
                    default = false,
                    group = NAV_BEHAVIOUR,
                ),
            )

            val smali =
                """
                    invoke-static {p1}, $EXTENSION_CLASS->barFraction(F)F
                    move-result p1
                """.trimIndent()

            BottomBarStateChangeFingerprint.method.addInstructions(0, smali)
        }
    }
