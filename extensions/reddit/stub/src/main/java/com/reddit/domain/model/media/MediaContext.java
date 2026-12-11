/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/domain/model/media/MediaContext.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.domain.model.media;

import com.reddit.listing.common.ListingType;

import java.util.List;

@SuppressWarnings("unused")
public class MediaContext {
    public List<String> getSeedSubredditIds() {
        throw new UnsupportedOperationException("Stub");
    }

    public ListingType getListingType() {
        throw new UnsupportedOperationException("Stub");
    }
}
