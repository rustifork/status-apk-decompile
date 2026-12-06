package com.facebook.ads.redexgen.core;

import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3993lD extends GQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3993lD(final C2829Gh c2829Gh, int i, long j, long j2) {
        super(new GL() { // from class: com.facebook.ads.redexgen.X.lF
            @Override // com.facebook.ads.redexgen.core.GL
            public final long AJf(long j3) {
                return c2829Gh.A07(j3);
            }
        }, new C3994lE(c2829Gh, i), c2829Gh.A06(), 0L, c2829Gh.A09, j, j2, c2829Gh.A05(), Math.max(6, c2829Gh.A06));
        Objects.requireNonNull(c2829Gh);
    }
}
