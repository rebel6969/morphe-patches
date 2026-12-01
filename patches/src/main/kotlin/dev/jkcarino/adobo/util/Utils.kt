/*
 * Adapted from https://github.com/jkennethcarino/adobo/blob/ec5267aa466c9c975bda56ec4ab9e204787a15c9/patches/src/main/kotlin/dev/jkcarino/adobo/util/Utils.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package dev.jkcarino.adobo.util

/**
 * Converts a nullable Boolean to its Dex hex string representation.
 *
 * @receiver Boolean? The nullable boolean value to convert.
 * @return "0x1" if true, "0x0" if false or null.
 */
internal fun Boolean?.toHexString(): String =
    if (this == true) "0x1" else "0x0"
