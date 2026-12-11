/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/patches/src/main/kotlin/app/morphe/patches/shared/misc/settings/preference/InputType.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.shared.misc.settings.preference

enum class InputType(val type: String) {
    TEXT("text"),
    TEXT_CAP_CHARACTERS("textCapCharacters"),
    TEXT_MULTI_LINE("textMultiLine"),
    TEXT_PASSWORD("textPassword"),
    NUMBER("number"),
    NUMBER_DECIMAL("numberDecimal"),
}
