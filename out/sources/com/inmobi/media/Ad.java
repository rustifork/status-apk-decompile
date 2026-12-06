package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ad extends AbstractC4510h implements Pi, Pm, Fq, InterfaceC4479fo {
    public volatile Ok c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad(C4768q1 adManagerComponent, Hd nativeCallbacks) {
        super(adManagerComponent.e);
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(nativeCallbacks, "nativeCallbacks");
        this.c = new Td(adManagerComponent, nativeCallbacks, this);
    }

    @Override // com.inmobi.media.Rk
    public final Ok a() {
        return this.c;
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void b() {
        Ok ok = this.c;
        InterfaceC4479fo interfaceC4479fo = ok instanceof InterfaceC4479fo ? (InterfaceC4479fo) ok : null;
        if (interfaceC4479fo != null) {
            interfaceC4479fo.b();
        }
    }

    @Override // com.inmobi.media.Pm
    public final void d() {
        Ok ok = this.c;
        Pm pm = ok instanceof Pm ? (Pm) ok : null;
        if (pm != null) {
            pm.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void f() {
        Ok ok = this.c;
        InterfaceC4479fo interfaceC4479fo = ok instanceof InterfaceC4479fo ? (InterfaceC4479fo) ok : null;
        if (interfaceC4479fo != null) {
            interfaceC4479fo.f();
        }
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void h() {
        Ok ok = this.c;
        InterfaceC4479fo interfaceC4479fo = ok instanceof InterfaceC4479fo ? (InterfaceC4479fo) ok : null;
        if (interfaceC4479fo != null) {
            interfaceC4479fo.h();
        }
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void i() {
        Ok ok = this.c;
        InterfaceC4479fo interfaceC4479fo = ok instanceof InterfaceC4479fo ? (InterfaceC4479fo) ok : null;
        if (interfaceC4479fo != null) {
            interfaceC4479fo.i();
        }
    }

    @Override // com.inmobi.media.Fq
    public final String a(int i, double d) {
        String strA;
        Ok ok = this.c;
        Fd fd = ok instanceof Ce ? ((Ce) ok).j : ok instanceof C4753pe ? ((C4753pe) ok).h : ok instanceof C4866tf ? ((C4866tf) ok).f : ok instanceof C5003yf ? ((C5003yf) ok).f6840a : null;
        return (fd == null || (strA = fd.a(i, d)) == null) ? "Ad not ready for Win/Loss notification. AdUnit must be inflated first." : strA;
    }

    @Override // com.inmobi.media.Fq
    public final String a(double d) {
        Fd fd;
        String strA;
        Ok ok = this.c;
        if (ok instanceof Ce) {
            fd = ((Ce) ok).j;
        } else if (ok instanceof C4753pe) {
            fd = ((C4753pe) ok).h;
        } else if (ok instanceof C4866tf) {
            fd = ((C4866tf) ok).f;
        } else {
            fd = ok instanceof C5003yf ? ((C5003yf) ok).f6840a : null;
        }
        return (fd == null || (strA = fd.a(d)) == null) ? "Ad not ready for Win/Loss notification. AdUnit must be inflated first." : strA;
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void a(boolean z) {
        Ok ok = this.c;
        InterfaceC4479fo interfaceC4479fo = ok instanceof InterfaceC4479fo ? (InterfaceC4479fo) ok : null;
        if (interfaceC4479fo != null) {
            interfaceC4479fo.a(z);
        }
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
