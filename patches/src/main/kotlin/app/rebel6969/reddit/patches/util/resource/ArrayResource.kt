/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/patches/src/main/kotlin/app/morphe/patches/util/resource/ArrayResource.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.util.resource

import app.morphe.patcher.xml.XmlElement

/**
 *  An array resource.
 *
 *  @param name The name of the array resource.
 *  @param items The items of the array resource.
 */
class ArrayResource(
    name: String,
    val items: List<String>,
) : BaseResource(name, "string-array") {
    override fun serialize(parent: XmlElement, resourceCallback: (BaseResource) -> Unit) =
        super.serialize(parent, resourceCallback).apply {
            items.forEach { item ->
                appendChild("item") { text = item }
            }
        }

    companion object {
        @Suppress("unused")
        fun fromElement(element: XmlElement) =
            ArrayResource(element.attribute("name")!!, element.children.map { it.text })
    }
}
