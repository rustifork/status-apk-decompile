package com.inmobi.media;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5003yf implements Ok, Pi, J, InterfaceC4482g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fd f6840a;
    public final C4987y b;
    public final PublisherCallbacks c;
    public final Rk d;

    public C5003yf(Fd adUnit, C4987y adComponent, PublisherCallbacks publisherCallbacks, Rk stateMachine) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f6840a = adUnit;
        this.b = adComponent;
        this.c = publisherCallbacks;
        this.d = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Z9 z9 = this.b.f6827a.c;
        if (z9 != null) {
            z9.a("AUM-NativeUnTrackedState", "Initialize Called");
        }
        this.f6840a.b.d();
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.J
    public final void g() {
        Z9 z9 = this.b.f6827a.c;
        if (z9 != null) {
            z9.a("AUM-NativeUnTrackedState", "onAdDisplayed");
        }
        this.d.a(new C4866tf(this.f6840a, this.b, this.c, this.d), this);
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        this.d.a(new S5(this.f6840a, null, this.b), this);
    }

    @Override // com.inmobi.media.Pi
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        Z9 z9 = this.b.f6827a.c;
        if (z9 != null) {
            z9.a("AUM-NativeUnTrackedState", "registerViewForTracking");
        }
        Fd fd = this.f6840a;
        fd.getClass();
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        fd.b.a(inMobiNativeViewData);
    }
}
