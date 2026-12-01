/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/dynamiccolors/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.dynamiccolors

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import app.morphe.patcher.resource.ResourceType
import app.morphe.patcher.resourceLiteral
import app.morphe.patcher.string

internal const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/DynamicColorsPatch;"

object ColorPaletteFingerprint : Fingerprint(
    name = "<clinit>",
    returnType = "V",
    filters = listOf(
        literal(0xFFF7F8FDL),
        literal(0xFF1870F4L),
        literal(0xFFFF4500L),
    ),
)

object BrandColorsToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    filters = listOf(
        string("Brand(background="),
    ),
)

object PrimaryColorsToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    filters = listOf(
        string("Primary(background="),
    ),
)

object SearchSnooLogoFingerprint : Fingerprint(
    filters = listOf(
        resourceLiteral(ResourceType.DRAWABLE, "icon_global_search_snoo"),
    ),
)

object BrandFullColorLogoFingerprint : Fingerprint(
    filters = listOf(
        resourceLiteral(ResourceType.DRAWABLE, "icon_brand_full_color"),
    ),
)

object SnooLogoFingerprint : Fingerprint(
    filters = listOf(
        resourceLiteral(ResourceType.DRAWABLE, "icon_snoo_logo"),
    ),
)

object ThemeDelegateOnCreateFingerprint : Fingerprint(
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
    filters = listOf(
        string("RedditThemeDelegate.onPreCreate"),
        methodCall(definingClass = "Landroid/content/Context;", name = "setTheme"),
    ),
)
