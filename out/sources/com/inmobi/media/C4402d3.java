package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: renamed from: com.inmobi.media.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4402d3 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4402d3 f6388a = new C4402d3();

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String str = AbstractC4429e3.f6405a;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        String str2 = "Intercepting request " + request;
        try {
            Response responseProceed = chain.proceed(request);
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            String str3 = "Intercepting response " + responseProceed;
            Intrinsics.checkNotNull(request);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            String str4 = "Broadcasted response " + request + ServerSentEventKt.SPACE + responseProceed;
            Intrinsics.checkNotNull(responseProceed);
            return responseProceed;
        } catch (Exception e) {
            String str5 = AbstractC4429e3.f6405a;
            String str6 = "Exception occurred while intercepting response " + request;
            Intrinsics.checkNotNull(request);
            Intrinsics.checkNotNullParameter(request, "request");
            throw e;
        }
    }
}
