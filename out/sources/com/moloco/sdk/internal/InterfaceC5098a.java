package com.moloco.sdk.internal;

import android.content.Context;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.i;
import com.moloco.sdk.internal.publisher.C5111a;
import com.moloco.sdk.internal.services.I;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;

/* JADX INFO: renamed from: com.moloco.sdk.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public interface InterfaceC5098a {
    Banner a(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, C c, i.a aVar, MetricsRecorder metricsRecorder);

    Banner a(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, C c, i.c cVar, MetricsRecorder metricsRecorder);

    Banner a(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, C c, i iVar, MetricsRecorder metricsRecorder);

    InterstitialAd a(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, MetricsRecorder metricsRecorder);

    NativeAd a(Context context, InterfaceC5130f interfaceC5130f, com.moloco.sdk.internal.services.n nVar, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, C c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, I i, MetricsRecorder metricsRecorder);

    RewardedInterstitialAd a(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, MetricsRecorder metricsRecorder, com.moloco.sdk.internal.services.config.a aVar);

    Banner b(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, C c, i iVar, MetricsRecorder metricsRecorder);

    Banner c(Context context, InterfaceC5130f interfaceC5130f, String str, Q q, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, C c, i iVar, MetricsRecorder metricsRecorder);
}
