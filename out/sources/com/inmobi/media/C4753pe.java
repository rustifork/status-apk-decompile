package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4753pe extends AbstractC5014z implements Pi, Ok, J, InterfaceC4482g {
    public final Fd b;
    public final C4987y c;
    public final AbstractC4880u1 d;
    public final Ad e;
    public final C4386cf f;
    public final C4987y g;
    public final Fd h;
    public final Hd i;
    public final Ad j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4753pe(C4386cf nativePubData, C4987y adComponent, Fd adUnit, AbstractC4880u1 adUnitTimeout, Hd nativeCallback, Ad stateMachine) {
        super(adComponent);
        Intrinsics.checkNotNullParameter(nativePubData, "nativePubData");
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(nativeCallback, "nativeCallback");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = adUnit;
        this.c = adComponent;
        this.d = adUnitTimeout;
        this.e = stateMachine;
        this.f = nativePubData;
        this.g = adComponent;
        this.h = adUnit;
        this.i = nativeCallback;
        this.j = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeLoadedState", "Initialize Called - ad ready for display");
        }
        Y9 y9L2 = l();
        if (y9L2 != null) {
            ((Z9) y9L2).a("AUM-LoadedState", "Initialize Called");
        }
        this.d.e();
        C4399d0 c4399d0 = this.f6852a.f6827a.d;
        c4399d0.getClass();
        c4399d0.g = SystemClock.elapsedRealtime();
        AbstractC4772q5.a(k(), new C4725oe(this, null));
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.J
    public final void g() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadedState", "onAdDisplayed");
        }
        Y9 y9L2 = l();
        if (y9L2 != null) {
            ((Z9) y9L2).a("AUM-NativeLoadedState", "transitionToRenderedState - ad is being displayed");
        }
        this.j.a(new C4866tf(this.h, this.g, this.i, this.j), this);
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadedState", "onDestroy");
        }
        this.e.a(new S5(this.b, this.d, this.c), this);
    }

    @Override // com.inmobi.media.Pi
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeLoadedState", "registerViewForTracking - delegating to ad unit");
        }
        Fd fd = this.h;
        fd.getClass();
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        fd.b.a(inMobiNativeViewData);
    }
}
