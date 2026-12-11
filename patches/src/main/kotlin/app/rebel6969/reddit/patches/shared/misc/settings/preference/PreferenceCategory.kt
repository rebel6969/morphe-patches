/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/patches/src/main/kotlin/app/morphe/patches/shared/misc/settings/preference/PreferenceCategory.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.shared.misc.settings.preference

import app.rebel6969.reddit.patches.shared.misc.settings.preference.PreferenceScreenPreference.Sorting
import app.rebel6969.reddit.patches.util.resource.BaseResource
import app.morphe.patcher.xml.XmlElement

/**
 * A preference category.
 *
 * @param key The key of the preference. If null, other parameters must be specified.
 * @param titleKey The key of the preference title.
 * @param icon The preference icon resource name.
 * @param layout Layout declaration.
 * @param tag The tag or full class name of the preference.
 * @param preferences The preferences in this category.
 */
open class PreferenceCategory(
    key: String? = null,
    titleKey: String? = if (key == null) null else "${key}_title",
    icon: String? = null,
    iconBold: String? = null,
    layout: String? = null,
    sorting: Sorting = Sorting.BY_TITLE,
    tag: String = "app.morphe.extension.shared.settings.preference.TitledPreferenceCategory",
    val preferences: Set<BasePreference>
) : BasePreference(sorting.appendSortType(key), titleKey, null, icon, iconBold, layout, tag) {

    override fun serialize(parent: XmlElement, index: Int, resourceCallback: (BaseResource) -> Unit) =
        super.serialize(parent, index, resourceCallback).apply {
            preferences.forEach {
                it.serialize(this, children.size, resourceCallback)
            }
        }
}

internal fun noTitleUnsortedPreferenceCategory(
    vararg preferences: BasePreference
) = noTitleUnsortedPreferenceCategory(preferences.toSet())

internal fun noTitleUnsortedPreferenceCategory(
    preferences: Set<BasePreference>
) = PreferenceCategory(
    key = null,
    titleKey = null,
    sorting = Sorting.UNSORTED,
    tag = "app.morphe.extension.shared.settings.preference.NoTitlePreferenceCategory",
    preferences = preferences
)

/**
 * Preferences shown in a dialog from the info button of the screen toolbar.
 * Must be a direct child of the screen.
 */
internal fun screenInfoPreferenceCategory(
    key: String,
    preferences: Set<BasePreference>
) = PreferenceCategory(
    key = key,
    titleKey = null,
    sorting = Sorting.UNSORTED,
    tag = "app.morphe.extension.shared.settings.preference.ScreenInfoCategory",
    preferences = preferences
)
