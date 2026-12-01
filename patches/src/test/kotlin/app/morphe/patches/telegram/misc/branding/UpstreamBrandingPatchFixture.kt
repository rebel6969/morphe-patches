/* Copyright 2026 HushTelegram contributors. GPL-3.0 notices retained. */
package app.morphe.patches.telegram.misc.branding

import app.morphe.patcher.patch.resourcePatch
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patcher.patch.stringOption

@Suppress("unused")
val hushTelegramIconPatch = resourcePatch(
    name = "HushTelegram icon and name",
    description = "Gives your patched Telegram HushTelegram's own home screen icon, with a themed version on Android 13 " +
        "and up, and can change the name under it. Pick Telegram's own icon as the icon style to keep Telegram's icon " +
        "and change only the name. An alternate icon picked in Telegram's settings keeps its own " +
        "look. It isn't selected by default. Turn on Expert mode in Morphe Manager to pick it and name the app. " +
        "Only patching again without it puts Telegram's icon back.",
    default = false,
) {
    category("Interface")
    compatibleWith(*AppCompatibilities.telegram())
    val appName by stringOption(
        key = "appName", default = null, title = "App name",
        description = "The name under the icon, up to $MAX_APP_NAME characters. Leave it empty to keep Telegram.",
        required = false,
    )
    val iconStyle by stringOption(
        key = "iconStyle", default = IconStyle.HUSHTELEGRAM.key, title = "Icon style",
        values = IconStyle.entries.associate { it.label to it.key },
        description = "HushTelegram colors is the blue badge. The plain styles draw just the H and plane, white on " +
            "black or black on white, on Android 8 and up. Every style keeps the themed icon on Android 13. " +
            "Telegram's own icon leaves Telegram's icon as it is, so only the app name changes.",
        required = true,
    )
    execute { applyHushTelegramIcon(appName, iconStyle) }
}

