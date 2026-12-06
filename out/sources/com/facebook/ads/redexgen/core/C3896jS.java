package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3896jS implements InterfaceC2844Gw {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C2936Kl A04;

    public C3896jS(C2936Kl c2936Kl, int i, long j, long j2) {
        this.A04 = c2936Kl;
        this.A00 = i;
        this.A03 = j;
        this.A01 = (j2 - j) / ((long) c2936Kl.A02);
        this.A02 = A00(this.A01);
    }

    private long A00(long j) {
        return AbstractC25264a.A0U(j * ((long) this.A00), 1000000L, this.A04.A04);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final long A7l() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final C2843Gv A8t(long j) {
        long jA0T = AbstractC25264a.A0T((((long) this.A04.A04) * j) / (((long) this.A00) * 1000000), 0L, this.A01 - 1);
        long j2 = this.A03 + (((long) this.A04.A02) * jA0T);
        long jA00 = A00(jA0T);
        C2845Gx c2845Gx = new C2845Gx(jA00, j2);
        if (jA00 >= j || jA0T == this.A01 - 1) {
            return new C2843Gv(c2845Gx);
        }
        long j3 = 1 + jA0T;
        return new C2843Gv(c2845Gx, new C2845Gx(A00(j3), this.A03 + (((long) this.A04.A02) * j3)));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2844Gw
    public final boolean AAa() {
        return true;
    }
}
