package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;

/* JADX INFO: renamed from: com.inmobi.media.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4493ga {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y4 f6446a;

    public C4493ga(Interceptor[] interceptors, Interceptor[] networkInterceptors, Dispatcher dispatcher, Cm timeoutConfig) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(networkInterceptors, "networkInterceptors");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        this.f6446a = new Y4(interceptors, networkInterceptors, dispatcher, timeoutConfig);
    }

    public final Deferred a(Nf request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return BuildersKt__Builders_commonKt.async$default(AbstractC4664ma.d, null, null, new C4465fa(this, request, null), 3, null);
    }
}
