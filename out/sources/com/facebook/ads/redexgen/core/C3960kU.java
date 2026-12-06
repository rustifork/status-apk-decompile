package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3960kU implements InterfaceC2895Iw {
    public long A00 = -1;
    public long A01 = -1;
    public C2828Gg A02;
    public C2829Gh A03;

    public C3960kU(C2829Gh c2829Gh, C2828Gg c2828Gg) {
        this.A03 = c2829Gh;
        this.A02 = c2828Gg;
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2895Iw
    public final InterfaceC2844Gw A5R() {
        C3M.A08(this.A00 != -1);
        return new C4000lK(this.A03, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2895Iw
    public final long AGd(InterfaceC4003lN interfaceC4003lN) {
        if (this.A01 < 0) {
            return -1L;
        }
        long result = -(this.A01 + 2);
        this.A01 = -1L;
        return result;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2895Iw
    public final void AJR(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[AbstractC25264a.A0L(jArr, j, true, true)];
    }
}
