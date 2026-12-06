package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class J6 extends AbstractRunnableC3224Vt {
    public final /* synthetic */ C2891Is A00;
    public final /* synthetic */ boolean A01;

    public J6(C2891Is c2891Is, boolean z) {
        this.A00 = c2891Is;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        AbstractC3267Xm abstractC3267XmA0C = this.A00.A0c.A0C();
        if (abstractC3267XmA0C == null) {
            return;
        }
        abstractC3267XmA0C.setPageDetailsVisible((this.A01 || abstractC3267XmA0C.A0B()) ? false : true);
        abstractC3267XmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
