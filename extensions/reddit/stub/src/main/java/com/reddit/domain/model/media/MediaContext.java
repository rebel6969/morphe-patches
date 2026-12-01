/*
 * Adapted from https://github.com/MorpheApp/morphe-patches at 6cad6cf73467cf2985881e00644330fd1bffac4a.
 * Original notices are preserved below; licenses are in docs/upstream-reddit/.
 */
package com.reddit.domain.model.media;

import com.reddit.listing.common.ListingType;

import java.util.List;

@SuppressWarnings("unused")
public final class MediaContext {
    public List<String> getSeedSubredditIds() {
        throw new UnsupportedOperationException("Stub");
    }

    public ListingType getListingType() {
        throw new UnsupportedOperationException("Stub");
    }
}
