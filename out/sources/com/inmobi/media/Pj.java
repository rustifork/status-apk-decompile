package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Pj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4431e5 f6099a;
    public final Wn b;
    public final Ed c;

    public Pj(C4431e5 contextualDataHandler, Wn videoAdEventsInterface, Ed nativeAdUnitComponent) {
        Intrinsics.checkNotNullParameter(contextualDataHandler, "contextualDataHandler");
        Intrinsics.checkNotNullParameter(videoAdEventsInterface, "videoAdEventsInterface");
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        this.f6099a = contextualDataHandler;
        this.b = videoAdEventsInterface;
        this.c = nativeAdUnitComponent;
    }
}
