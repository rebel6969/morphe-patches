/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/extensions/reddit/stub/src/main/java/com/reddit/domain/model/Link.java
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package com.reddit.domain.model;

import java.util.List;

@SuppressWarnings("unused")
public class Link extends ILink {
    public String getAuthor() {
        throw new UnsupportedOperationException("Stub");
    }

    public LinkMedia getMedia() {
        throw new UnsupportedOperationException("Stub");
    }

    public Preview getPreview() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getUrl() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getSelftext() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean isSelf() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getPostHint() {
        throw new UnsupportedOperationException("Stub");
    }

    public PostGallery getGallery() {
        throw new UnsupportedOperationException("Stub");
    }

    public List<Link> getCrossPostParentList() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getId() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getSubredditId() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getKindWithId() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getSubreddit() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getSubredditNamePrefixed() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getLinkFlairText() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getLinkFlairTextColor() {
        throw new UnsupportedOperationException("Stub");
    }

    public String getLinkFlairBackgroundColor() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getSaved() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getFollowed() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getSpoiler() {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean getQuarantine() {
        throw new UnsupportedOperationException("Stub");
    }
}
