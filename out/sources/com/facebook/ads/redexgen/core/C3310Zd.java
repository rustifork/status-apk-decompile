package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3310Zd implements InterfaceC3149Su {
    public final SQ A00;

    public C3310Zd(SQ sq) {
        this.A00 = sq;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void A4A(Throwable th) {
        C3144Sp.A0E(th);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void A9v(String str) {
        C3183Ud.A08(this.A00, str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void A9w(String str) {
        C3183Ud.A09(this.A00, str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void AAy(String str, int i, C3151Sw c3151Sw) {
        C3144Sp.A06(this.A00, str, i, c3151Sw);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void AAz(String str, int i, C3151Sw c3151Sw) {
        C3144Sp.A06(this.A00, str, i, c3151Sw);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void ABI(long j, long j2, long j3, long j4, int i, Exception exc) {
        T0.A03(this.A00, j, j2, j3, j4, i, exc);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void ABR(String str, int i, C3151Sw c3151Sw) {
        C3144Sp.A07(this.A00, str, i, c3151Sw);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void ABZ(String str, int i, C3151Sw c3151Sw) {
        C3144Sp.A08(this.A00, str, i, c3151Sw);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3149Su
    public final void ABq() {
        this.A00.A04().ABq();
    }
}
