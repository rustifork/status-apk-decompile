package com.inmobi.media;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes13.dex */
public final class Xc implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        if (responseProceed.isRedirect()) {
            Intrinsics.checkNotNull(responseProceed);
            Intrinsics.checkNotNullParameter(responseProceed, "<this>");
            String strHeader = responseProceed.isRedirect() ? responseProceed.header("Location") : null;
            if (strHeader != null) {
                Intrinsics.checkNotNullParameter(strHeader, "<this>");
                try {
                    new URL(strHeader);
                } catch (MalformedURLException unused) {
                }
            }
            chain.call().cancel();
            throw new MalformedURLException("Invalid URL in Location header: " + strHeader);
        }
        Intrinsics.checkNotNull(responseProceed);
        return responseProceed;
    }
}
