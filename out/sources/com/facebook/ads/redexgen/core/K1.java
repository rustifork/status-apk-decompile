package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class K1 extends AbstractRunnableC3224Vt {
    public final /* synthetic */ AbstractC3342aB A00;

    public K1(AbstractC3342aB abstractC3342aB) {
        this.A00 = abstractC3342aB;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A09, this.A00.A08);
    }
}
