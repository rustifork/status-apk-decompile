package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EB extends AbstractRunnableC3224Vt {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ E1 A02;

    public EB(E1 e1, int i, int i2) {
        this.A02 = e1;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        this.A02.A0C.A02(new DL(this.A00, this.A01));
    }
}
