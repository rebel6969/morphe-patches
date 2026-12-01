/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://github.com/newuser7171/telegram-morphe-patches- at 289893a1b4700158d067f851c58c3e6bb552bec1 (GPL-3.0).
 * Uses HushTelegram's audited name translation instead of assuming unobfuscated app classes.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.settings.settingsPatch
import app.morphe.patches.telegram.misc.translate.hideTranslateBarPatch
import app.morphe.util.returnEarly

@Suppress("unused")
val translationRestrictionsPatch = bytecodePatch(
    name = "Bypass translation restrictions",
    description = "Keeps Plus Messenger's message translation available when a chat's hidden-translation flag " +
        "would suppress it. Separate from the configurable translate bar and outside translation service.",
    default = true,
) {
    category("Conversations")
    compatibleWith(*AppCompatibilities.telegram().filter { it.packageName == AppCompatibilities.PLUS_PACKAGE }.toTypedArray())
    dependsOn(settingsPatch, hideTranslateBarPatch)
    execute {
        val target = communityMethod("Lorg/telegram/messenger/TranslateController;", "isTranslateDialogHidden", "Z", "J")
        // This function returns immediately, so v0 may safely replace a dead parameter register too.
        check(target.implementation!!.registerCount >= 1) { "Translation helper has no register" }
        target.returnEarly(false)
    }
}
