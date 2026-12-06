package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7E extends AbstractC3787hU {
    public final /* synthetic */ C7B A00;
    public final /* synthetic */ AbstractC3820iA A01;
    public final /* synthetic */ AnonymousClass73 A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7E(C7B c7b, boolean z, boolean z2, AnonymousClass73 anonymousClass73, AbstractC3820iA abstractC3820iA) {
        super(z);
        this.A00 = c7b;
        this.A03 = z2;
        this.A02 = anonymousClass73;
        this.A01 = abstractC3820iA;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3787hU
    public final void A00() {
        this.A00.A01.AF7(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3787hU
    public final void A01(boolean z) {
        if (!U7.A1o(this.A00.A04) || !this.A03) {
            if (this.A00.A05 == EnumC3207Vb.A0I) {
                this.A00.A04.A0F().ADn();
            }
            this.A00.A0C.set(true);
            this.A00.A01.AF4(this.A01);
            return;
        }
        this.A00.A06 = AbstractC3449bu.A01(this.A00.A04, this.A02, 0, new C3829iJ(this));
    }
}
