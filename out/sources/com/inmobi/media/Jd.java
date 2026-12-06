package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Jd extends Rk implements Pi, Pm, InterfaceC4454f {
    public volatile Ok c;

    /* JADX WARN: Illegal instructions before constructor call */
    public Jd(Ed nativeAdUnitComponent) {
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        C4987y adComponent = nativeAdUnitComponent.f5846a;
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        super(adComponent.f6827a.e);
        this.c = new Ud(nativeAdUnitComponent, this);
    }

    @Override // com.inmobi.media.Rk
    public final Ok a() {
        return this.c;
    }

    @Override // com.inmobi.media.Pm
    public final void d() {
        Ok ok = this.c;
        Pm pm = ok instanceof Pm ? (Pm) ok : null;
        if (pm != null) {
            pm.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC4454f
    public final Object a(Continuation continuation) {
        Ok ok = this.c;
        InterfaceC4454f interfaceC4454f = ok instanceof InterfaceC4454f ? (InterfaceC4454f) ok : null;
        if (interfaceC4454f == null) {
            return Unit.INSTANCE;
        }
        Object objA = interfaceC4454f.a(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // com.inmobi.media.Pi
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        Ok ok = this.c;
        Pi pi = ok instanceof Pi ? (Pi) ok : null;
        if (pi != null) {
            pi.a(inMobiNativeViewData);
        }
    }

    @Override // com.inmobi.media.Rk
    public final void a(Ok ok) {
        Intrinsics.checkNotNullParameter(ok, "<set-?>");
        this.c = ok;
    }
}
