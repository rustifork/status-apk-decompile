package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class D implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f8786a;
    public final BannerAdShowListener b;

    public D(BannerAdShowListener bannerAdShowListener, InterfaceC5130f appLifecycleTrackerService, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, Function0<com.moloco.sdk.internal.ortb.model.D> provideSdkEvents, Function0<C5121k> provideBUrlData, AdFormatType adType, MetricsRecorder metricsRecorder, Function0<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> function0) {
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(provideSdkEvents, "provideSdkEvents");
        Intrinsics.checkNotNullParameter(provideBUrlData, "provideBUrlData");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f8786a = C.a(bannerAdShowListener, appLifecycleTrackerService, customUserEventBuilderService, provideSdkEvents, provideBUrlData, null, null, adType, metricsRecorder, null, function0, 608, null);
        this.b = bannerAdShowListener;
    }

    @Override // com.moloco.sdk.internal.publisher.A
    public void a(com.moloco.sdk.internal.t internalError) {
        Intrinsics.checkNotNullParameter(internalError, "internalError");
        this.f8786a.a(internalError);
    }

    public final BannerAdShowListener b() {
        return this.b;
    }

    @Override // com.moloco.sdk.internal.publisher.A
    public void onAdClicked(MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f8786a.onAdClicked(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.A
    public void onAdHidden(MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f8786a.onAdHidden(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.A
    public void a(MolocoAd molocoAd, String str) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f8786a.a(molocoAd, str);
    }

    @Override // com.moloco.sdk.internal.publisher.A
    public void a() {
        this.f8786a.a();
    }

    public /* synthetic */ D(BannerAdShowListener bannerAdShowListener, InterfaceC5130f interfaceC5130f, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, Function0 function0, Function0 function02, AdFormatType adFormatType, MetricsRecorder metricsRecorder, Function0 function03, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bannerAdShowListener, interfaceC5130f, aVar, function0, function02, adFormatType, metricsRecorder, (i & 128) != 0 ? null : function03);
    }
}
