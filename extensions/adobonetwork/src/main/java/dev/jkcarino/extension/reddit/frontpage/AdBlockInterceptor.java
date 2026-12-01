/* Adapted from https://github.com/jkennethcarino/adobo at ec5267aa466c9c975bda56ec4ab9e204787a15c9.
 * Upstream license and notices: docs/upstream-reddit/adobo-LICENSE.
 * Modified by Rebel6969: network filtering only; ad presentation uses the canonical official patch. */
package dev.jkcarino.extension.reddit.frontpage;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;

import java.io.IOException;
import java.net.ConnectException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.List;

@SuppressWarnings("unused")
public final class AdBlockInterceptor implements Interceptor {

    private static AdBlockInterceptor instance;

    private AdBlockInterceptor() {
    }

    public static AdBlockInterceptor getInstance() {
        if (instance == null) {
            instance = new AdBlockInterceptor();
        }
        return instance;
    }

    public void inject(List<Interceptor> interceptors) {
        if (!interceptors.contains(this)) {
            interceptors.add(this);
        }
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        String host = request.url().host();

        if (AdBlocker.isRequestBlocked(request)) {
            throw new ConnectException("Failed to connect to " + host);
        }

        return chain.proceed(request);
    }
}
