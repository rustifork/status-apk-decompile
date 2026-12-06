package com.inmobi.media;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.inmobi.media.h9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4520h9 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6464a;

    public C4520h9(long j) {
        this.f6464a = j;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        ResponseBody responseBodyBody = responseProceed.body();
        long contentLength = responseBodyBody != null ? responseBodyBody.getContentLength() : 0L;
        if (contentLength <= this.f6464a) {
            Intrinsics.checkNotNull(responseProceed);
            return responseProceed;
        }
        responseProceed.close();
        throw new C4326ac("Image size exceeds limit: " + contentLength + " Bytes");
    }
}
