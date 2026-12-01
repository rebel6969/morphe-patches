/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/util/ResourceUtils.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.util

import app.morphe.patcher.xml.ResourceXml
import app.morphe.patcher.xml.XmlElement

/**
 * Returns the first element in the [ResourceXml] with the specified tag name.
 */
operator fun ResourceXml.get(tagName: String): XmlElement = elements(tagName).first()

/**
 * Returns the value of the specified attribute of the [XmlElement].
 */
operator fun XmlElement.get(attrName: String): String = attribute(attrName)!!

/**
 * Sets the value of the specified attribute of the [XmlElement].
 */
operator fun XmlElement.set(
    attrName: String,
    attrValue: String,
): Unit = setAttribute(attrName, attrValue)
