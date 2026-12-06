package com.facebook.ads.redexgen.core;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3620eh {
    public C3624el A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C3620eh A00(C3624el c3624el) {
        this.A00 = c3624el;
        return this;
    }

    public final C3620eh A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C3620eh A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C3620eh A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C3620eh A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C3621ei A05() {
        return new C3621ei(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
