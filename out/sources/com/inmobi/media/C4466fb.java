package com.inmobi.media;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.inmobi.media.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4466fb implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4466fb f6431a = new C4466fb();

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        B6 b6A = Sf.a();
        if (b6A != null) {
            new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(b6A.f5781a).message(b6A.toString()).body(ResponseBody.create((MediaType) null, "")).build();
        }
        Response responseProceed = chain.proceed(chain.request());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
        return responseProceed;
    }
}
