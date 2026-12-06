package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3784hR extends AbstractRunnableC3224Vt {
    public final /* synthetic */ AbstractC3783hQ A00;
    public final /* synthetic */ V1 A01;

    public C3784hR(AbstractC3783hQ abstractC3783hQ, V1 v1) {
        this.A00 = abstractC3783hQ;
        this.A01 = v1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        this.A00.A0B.A0F().A5Y(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}
