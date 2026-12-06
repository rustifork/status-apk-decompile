package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3797hg implements S7 {
    public final /* synthetic */ AbstractC3812hy A00;
    public final /* synthetic */ NG A01;
    public final /* synthetic */ NH A02;
    public final /* synthetic */ C3537dL A03;
    public final /* synthetic */ boolean A04;

    public C3797hg(NH nh, C3537dL c3537dL, boolean z, AbstractC3812hy abstractC3812hy, NG ng) {
        this.A02 = nh;
        this.A03 = c3537dL;
        this.A04 = z;
        this.A00 = abstractC3812hy;
        this.A01 = ng;
    }

    private void A00(boolean z) {
        if (z) {
            if (U7.A1l(this.A03) && this.A04) {
                this.A02.A02.add(AbstractC3449bu.A01(this.A03, this.A00, 1, new C3798hh(this)));
                return;
            } else {
                this.A01.ACG();
                return;
            }
        }
        this.A01.ACF(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.S7
    public final void ACh() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.core.S7
    public final void ACq() {
        A00(true);
    }
}
