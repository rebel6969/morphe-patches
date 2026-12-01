/* Adapted from https://github.com/jkennethcarino/adobo at ec5267aa466c9c975bda56ec4ab9e204787a15c9.
 * Upstream license and notices: docs/upstream-reddit/adobo-LICENSE.
 * Modified by Rebel6969: network filtering only; ad presentation uses the canonical official patch. */
package okio;

import java.io.IOException;
import java.nio.charset.Charset;

public interface BufferedSource extends Source {

    Buffer getBuffer();

    boolean request(long byteCount) throws IOException;

    String readString(Charset charset) throws IOException;
}
