package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3706g7 implements QI {
    public final /* synthetic */ C25846g A00;

    public C3706g7(C25846g c25846g) {
        this.A00 = c25846g;
    }

    @Override // com.facebook.ads.redexgen.core.QI
    public final void ACK(AbstractC3084Qg abstractC3084Qg) {
        abstractC3084Qg.A0d(true);
        if (abstractC3084Qg.A06 != null && abstractC3084Qg.A07 == null) {
            abstractC3084Qg.A06 = null;
        }
        abstractC3084Qg.A07 = null;
        if (!abstractC3084Qg.A0G() && !this.A00.A1x(abstractC3084Qg.A0H) && abstractC3084Qg.A0i()) {
            this.A00.removeDetachedView(abstractC3084Qg.A0H, false);
        }
    }
}
