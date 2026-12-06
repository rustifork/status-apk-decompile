package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3962kW implements InterfaceC2844Gw {
    public final /* synthetic */ C3961kV A00;

    public C3962kW(C3961kV c3961kV) {
        this.A00 = c3961kV;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final long A7l() {
        return this.A00.A0B.A05(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final C2843Gv A8t(long j) {
        long jA06 = this.A00.A0B.A06(j);
        long j2 = this.A00.A09;
        long j3 = this.A00.A08;
        long targetGranule = this.A00.A09;
        long j4 = (j3 - targetGranule) * jA06;
        long targetGranule2 = this.A00.A07;
        long estimatedPosition = AbstractC25264a.A0T((j2 + (j4 / targetGranule2)) - 30000, this.A00.A09, this.A00.A08 - 1);
        return new C2843Gv(new C2845Gx(j, estimatedPosition));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final boolean AAa() {
        return true;
    }
}
