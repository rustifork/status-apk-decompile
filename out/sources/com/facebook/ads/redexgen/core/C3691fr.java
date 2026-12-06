package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3691fr extends AbstractRunnableC3211Vg {
    public final /* synthetic */ C3690fq A00;

    public C3691fr(C3690fq c3690fq) {
        this.A00 = c3690fq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3211Vg
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
