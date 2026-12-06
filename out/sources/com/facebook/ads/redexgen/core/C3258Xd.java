package com.facebook.ads.redexgen.core;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3258Xd {
    public static C3258Xd A02;
    public final C3038Om A00;
    public final C3260Xf A01;

    public C3258Xd(C3537dL c3537dL, Executor executor, TE te) {
        this.A01 = new C3260Xf(c3537dL);
        this.A00 = new C3038Om(executor, te, c3537dL);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C3537dL c3537dL, Executor executor, TE te) {
        if (!U7.A1X(c3537dL)) {
            return;
        }
        if (A02 == null) {
            A02 = new C3258Xd(c3537dL, executor, te);
            A02.A00();
        } else {
            A02.A02(te);
        }
    }

    private void A02(TE te) {
        this.A00.A07(te);
    }
}
