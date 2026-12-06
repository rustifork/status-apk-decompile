package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.service_locator.a;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes14.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8974a = a.f8975a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8975a = new a();

        public final q a() {
            return new r(a.h.f9081a.i(), o.f8959a.a(), com.moloco.sdk.internal.services.encryption.a.f8993a.a(), com.moloco.sdk.internal.services.bidtoken.providers.l.f8967a.a());
        }
    }

    Object a(MetricsRecorder metricsRecorder, String str, f fVar, Continuation<? super Result<String>> continuation);
}
