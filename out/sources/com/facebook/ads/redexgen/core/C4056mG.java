package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4056mG implements EN {
    public long A00;
    public long A01;
    public C4056mG A02;
    public EM A03;

    public C4056mG(long j, int i) {
        A02(j, i);
    }

    public final int A00(long j) {
        return ((int) (j - this.A01)) + this.A03.A00;
    }

    public final C4056mG A01() {
        this.A03 = null;
        C4056mG c4056mG = this.A02;
        this.A02 = null;
        return c4056mG;
    }

    public final void A02(long j, int i) {
        C3M.A08(this.A03 == null);
        this.A01 = j;
        this.A00 = ((long) i) + j;
    }

    public final void A03(EM em, C4056mG c4056mG) {
        this.A03 = em;
        this.A02 = c4056mG;
    }

    @Override // com.facebook.ads.redexgen.core.EN
    public final EM A6m() {
        return (EM) C3M.A01(this.A03);
    }

    @Override // com.facebook.ads.redexgen.core.EN
    public final C4056mG AC3() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}
