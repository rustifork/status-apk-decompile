package com.inmobi.media;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes13.dex */
public final class A7 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A7 f5760a = new A7();

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = "Gdpr " + AbstractC5023z7.a() + " Intercepting request " + chain.request();
        if (AbstractC5023z7.a()) {
            Response responseProceed = chain.proceed(chain.request());
            Intrinsics.checkNotNull(responseProceed);
            return responseProceed;
        }
        Response.Builder builderProtocol = new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1);
        C5022z6 c5022z6 = B6.b;
        Response responseBuild = builderProtocol.code(192).message("GDPR_COMPLIANCE_ENFORCED").body(ResponseBody.create((MediaType) null, "")).build();
        Intrinsics.checkNotNull(responseBuild);
        return responseBuild;
    }
}
