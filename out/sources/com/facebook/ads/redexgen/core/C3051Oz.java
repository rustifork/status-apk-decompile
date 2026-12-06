package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3051Oz extends AbstractRunnableC3224Vt {
    public final /* synthetic */ C3234Wd A00;

    public C3051Oz(C3234Wd c3234Wd) {
        this.A00 = c3234Wd;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        if (!this.A00.A05()) {
            return;
        }
        this.A00.A02();
        this.A00.A05.postDelayed(this, this.A00.A02);
    }
}
