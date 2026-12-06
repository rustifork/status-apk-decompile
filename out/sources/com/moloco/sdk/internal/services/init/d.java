package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.MediationInfo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes14.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9011a = a.f9012a;
    public static final long b = 3000;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f9012a = new a();
        public static final long b = 3000;
    }

    Object a(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, Continuation<? super x<Init.SDKInitResponse, j>> continuation);
}
