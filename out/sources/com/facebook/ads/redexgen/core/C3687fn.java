package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3687fn extends AbstractRunnableC3224Vt {
    public final /* synthetic */ C3686fm A00;
    public final /* synthetic */ C5G A01;

    public C3687fn(C3686fm c3686fm, C5G c5g) {
        this.A00 = c3686fm;
        this.A01 = c5g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1B());
        this.A00.A02.A1f(true, true);
    }
}
