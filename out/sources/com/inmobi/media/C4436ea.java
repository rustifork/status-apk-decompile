package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;

/* JADX INFO: renamed from: com.inmobi.media.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4436ea {
    public static C4493ga a(Interceptor[] interceptors, Dispatcher dispatcher, Interceptor[] networkInterceptors, Cm timeoutConfig, int i) {
        if ((i & 1) != 0) {
            interceptors = new Interceptor[0];
        }
        if ((i & 2) != 0) {
            dispatcher = AbstractC4664ma.b;
        }
        if ((i & 4) != 0) {
            networkInterceptors = new Interceptor[0];
        }
        if ((i & 8) != 0) {
            timeoutConfig = new Cm(60L, 60L, 60L);
        }
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(networkInterceptors, "networkInterceptors");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        return new C4493ga(interceptors, networkInterceptors, dispatcher, timeoutConfig);
    }
}
