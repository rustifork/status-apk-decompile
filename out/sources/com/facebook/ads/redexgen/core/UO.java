package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UO {
    public double A00;
    public UU A01;
    public UV A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final UO A00(double d) {
        this.A00 = d;
        return this;
    }

    public final UO A01(UU uu) {
        this.A01 = uu;
        return this;
    }

    public final UO A02(UV uv) {
        this.A02 = uv;
        return this;
    }

    public final UO A03(String str) {
        this.A03 = str;
        return this;
    }

    public final UO A04(String str) {
        this.A04 = str;
        return this;
    }

    public final UO A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final UO A06(boolean z) {
        this.A06 = z;
        return this;
    }

    public final UP A07(SQ sq) {
        return new UP(sq, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
