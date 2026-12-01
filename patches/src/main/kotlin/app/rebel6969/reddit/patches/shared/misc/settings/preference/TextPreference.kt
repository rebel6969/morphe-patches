/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/6cad6cf73467cf2985881e00644330fd1bffac4a/patches/src/main/kotlin/app/morphe/patches/shared/misc/settings/preference/TextPreference.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.shared.misc.settings.preference

import app.rebel6969.reddit.patches.util.resource.BaseResource
import app.morphe.patcher.xml.XmlElement

/**
 * A text preference.
 *
 * @param key The preference key. If null, other parameters must be specified.
 * @param titleKey The preference title key.
 * @param summaryKey The preference summary key.
 * @param icon The preference icon resource name.
 * @param layout Layout declaration.
 * @param tag The preference tag.
 * @param inputType The preference input type.
 */
class TextPreference(
    key: String? = null,
    titleKey: String = "${key}_title",
    summaryKey: String? = "${key}_summary",
    icon: String? = null,
    iconBold: String? = null,
    layout: String? = null,
    tag: String = "app.morphe.extension.shared.settings.preference.ResettableEditTextPreference",
    val inputType: InputType = InputType.TEXT,
) : BasePreference(key, titleKey, summaryKey, icon, iconBold, layout, tag) {

    override fun serialize(parent: XmlElement, index: Int, resourceCallback: (BaseResource) -> Unit) =
        super.serialize(parent, index, resourceCallback).apply {
            setAttribute("android:inputType", inputType.type)
        }
}
