package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3411bI extends AbstractRunnableC3224Vt {
    public final /* synthetic */ C3511cu A00;

    public C3411bI(C3511cu c3511cu) {
        this.A00 = c3511cu;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        for (C3145Sq c3145Sq : C3144Sp.A02()) {
            C3144Sp.A0A(this.A00, c3145Sq.A02(), c3145Sq.A00(), c3145Sq.A01(), false);
        }
        C3144Sp.A02().clear();
    }
}
