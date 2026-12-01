/* Copyright 2026 HushTelegram contributors. GPL-3.0 notices retained. */
package app.morphe.patches.telegram.misc.theme

import app.morphe.patcher.patch.resourcePatch
import app.morphe.patches.shared.compat.AppCompatibilities

@Suppress("unused")
val blackAndWhiteLaunchLogoPatch = resourcePatch(
    name = "Black and white launch logo",
    description = "With AMOLED black on and your phone in dark mode, the launch screen shows Telegram's logo in white " +
        "on black instead of the blue one. It follows the switch on Android 13 and up. When Android reopens a " +
        "Telegram it closed in the background, it shows the black screen in dark mode even with the switch off, " +
        "since nothing can run that early. It isn't selected by default, since it has Morphe rebuild Telegram's " +
        "resources. Turn on Expert mode in Morphe Manager to pick it.",
    default = false,
) {
    category("Theme")
    dependsOn(amoledBlackPatch)
    // Plus Messenger's launch themes name no animated icon, so Android shows Plus's own launcher
    // icon there and there's no Telegram logo to turn white.
    compatibleWith(*AppCompatibilities.telegramOnly())
    // Patcher 2.0 decodes only the files a patch asks for, and an undecoded file doesn't exist yet,
    // so each file the logo reads or checks is asked for first.
    execute { addLaunchLogo(get("res", false)) { decode("res/$it") } }
}

