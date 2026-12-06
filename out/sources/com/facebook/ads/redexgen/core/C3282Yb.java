package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3282Yb {
    public int A00;
    public XX A01;
    public InterfaceC3286Yf A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C3537dL A0C;
    public boolean A0A = true;
    public boolean A0B = true;
    public boolean A09 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    public C3282Yb(C3537dL c3537dL, InterfaceC3286Yf interfaceC3286Yf) {
        this.A0C = c3537dL;
        this.A02 = interfaceC3286Yf;
    }

    public final C3282Yb A0D(int i) {
        this.A00 = i;
        return this;
    }

    public final C3282Yb A0E(XX xx) {
        this.A01 = xx;
        return this;
    }

    public final C3282Yb A0F(String str) {
        this.A03 = str;
        return this;
    }

    public final C3282Yb A0G(String str) {
        this.A04 = str;
        return this;
    }

    public final C3282Yb A0H(String str) {
        this.A05 = str;
        return this;
    }

    public final C3282Yb A0I(String str) {
        this.A06 = str;
        return this;
    }

    public final C3282Yb A0J(boolean z) {
        this.A09 = z;
        return this;
    }

    public final C3282Yb A0K(boolean z) {
        this.A0A = z;
        return this;
    }

    public final C3282Yb A0L(boolean z) {
        this.A0B = z;
        return this;
    }

    public final C3283Yc A0M() {
        return new C3283Yc(this, null);
    }
}
