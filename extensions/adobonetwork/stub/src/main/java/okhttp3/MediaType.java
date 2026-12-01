/* Adapted from https://github.com/jkennethcarino/adobo at ec5267aa466c9c975bda56ec4ab9e204787a15c9.
 * Upstream license and notices: docs/upstream-reddit/adobo-LICENSE.
 * Modified by Rebel6969: network filtering only; ad presentation uses the canonical official patch. */
package okhttp3;

import java.nio.charset.Charset;

public final class MediaType {

    public String subtype() {
        throw new UnsupportedOperationException("Stub");
    }

    public Charset charset(Charset defaultValue) {
        throw new UnsupportedOperationException("Stub");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("Stub");
    }
}
