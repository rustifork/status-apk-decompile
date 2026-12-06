package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3119Rp {
    public final long A00;
    public final EnumC3118Ro A01;
    public final String A02;
    public final boolean A03;

    public C3119Rp(String str, boolean z, EnumC3118Ro enumC3118Ro) {
        this(str, z, enumC3118Ro, System.currentTimeMillis());
    }

    public C3119Rp(String str, boolean z, EnumC3118Ro enumC3118Ro, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC3118Ro;
        this.A00 = j;
    }

    public static C3119Rp A00() {
        return new C3119Rp("", true, EnumC3118Ro.A05, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC3118Ro A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
