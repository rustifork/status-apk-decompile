package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3998lI implements InterfaceC2844Gw {
    public final long A00;
    public final C2843Gv A01;

    public C3998lI(long j) {
        this(j, 0L);
    }

    public C3998lI(long j, long j2) {
        this.A00 = j;
        this.A01 = new C2843Gv(j2 == 0 ? C2845Gx.A04 : new C2845Gx(0L, j2));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final C2843Gv A8t(long j) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final boolean AAa() {
        return false;
    }
}
