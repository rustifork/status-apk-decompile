package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2937Km {
    public final int A00;
    public final long A01;

    public C2937Km(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static C2937Km A00(InterfaceC4003lN interfaceC4003lN, C4J c4j) throws IOException {
        interfaceC4003lN.AG9(c4j.A0l(), 0, 8);
        c4j.A0f(0);
        int iA0C = c4j.A0C();
        long size = c4j.A0O();
        return new C2937Km(iA0C, size);
    }
}
