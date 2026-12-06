package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1O, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1O {
    public int A01 = 0;
    public int A02 = 0;
    public int A04 = 1;
    public int A00 = 1;
    public int A03 = 0;

    public final C1O A00(int i) {
        this.A00 = i;
        return this;
    }

    public final C1O A01(int i) {
        this.A01 = i;
        return this;
    }

    public final C1O A02(int i) {
        this.A02 = i;
        return this;
    }

    public final C1O A03(int i) {
        this.A03 = i;
        return this;
    }

    public final C1O A04(int i) {
        this.A04 = i;
        return this;
    }

    public final C4220oy A05() {
        return new C4220oy(this.A01, this.A02, this.A04, this.A00, this.A03);
    }
}
