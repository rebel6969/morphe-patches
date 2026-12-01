/* Adapted from https://github.com/jkennethcarino/adobo at ec5267aa466c9c975bda56ec4ab9e204787a15c9.
 * Upstream license and notices: docs/upstream-reddit/adobo-LICENSE.
 * Modified by Rebel6969: network filtering only; ad presentation uses the canonical official patch. */
package okhttp3;

import okio.BufferedSource;

import java.io.Closeable;

public abstract class ResponseBody implements Closeable {

    public static ResponseBody create(MediaType contentType, String content) {
        throw new UnsupportedOperationException("Stub");
    }

    public abstract MediaType contentType();

    public abstract BufferedSource source();
}
