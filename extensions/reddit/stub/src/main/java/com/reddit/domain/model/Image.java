/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/domain/model/Image.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.domain.model;

import com.reddit.domain.image.model.ImageResolution;

@SuppressWarnings("unused")
public final class Image {
    public ImageResolution getSource() {
        throw new UnsupportedOperationException("Stub");
    }
}
