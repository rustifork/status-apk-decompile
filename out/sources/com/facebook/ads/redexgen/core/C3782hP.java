package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3782hP extends AbstractRunnableC3224Vt {
    public final /* synthetic */ C3838iS A00;
    public final /* synthetic */ NU A01;
    public final /* synthetic */ C26026y A02;

    public C3782hP(C26026y c26026y, NU nu, C3838iS c3838iS) {
        this.A02 = c26026y;
        this.A01 = nu;
        this.A00 = c3838iS;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        V1 v1A00 = V1.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A5Y(v1A00.A03().getErrorCode(), v1A00.A04());
        this.A02.A07.A0G(v1A00);
    }
}
