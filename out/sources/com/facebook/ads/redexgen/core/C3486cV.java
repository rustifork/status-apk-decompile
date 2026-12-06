package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3486cV {
    public String A02;
    public String A03;
    public String A04;
    public final C2998Mw A06;
    public final N9 A07;
    public final C3537dL A08;
    public C3000My A01 = C3000My.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public C3486cV(C3537dL c3537dL, C2998Mw c2998Mw, N9 n9) {
        this.A08 = c3537dL;
        this.A06 = c2998Mw;
        this.A07 = n9;
    }

    public final C3486cV A09(int i) {
        this.A00 = i;
        return this;
    }

    public final C3486cV A0A(C3000My c3000My) {
        this.A01 = c3000My;
        return this;
    }

    public final C3486cV A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final C3486cV A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final C3486cV A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final C3486cV A0E(boolean z) {
        this.A05 = z;
        return this;
    }

    public final C3488cX A0F() {
        return new C3488cX(this, null);
    }
}
