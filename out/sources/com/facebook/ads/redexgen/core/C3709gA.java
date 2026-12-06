package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3709gA implements InterfaceC3091Qn {
    public final /* synthetic */ C25846g A00;

    public C3709gA(C25846g c25846g) {
        this.A00 = c25846g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3091Qn
    public final void AGP(AbstractC3084Qg abstractC3084Qg, QJ qj, QJ qj2) {
        this.A00.A1l(abstractC3084Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3091Qn
    public final void AGR(AbstractC3084Qg abstractC3084Qg, QJ qj, QJ qj2) {
        this.A00.A0r.A0Y(abstractC3084Qg);
        this.A00.A1m(abstractC3084Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3091Qn
    public final void AGT(AbstractC3084Qg abstractC3084Qg, QJ qj, QJ qj2) {
        abstractC3084Qg.A0d(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0R(abstractC3084Qg, abstractC3084Qg, qj, qj2)) {
                this.A00.A1O();
            }
        } else {
            if (!this.A00.A05.A0Q(abstractC3084Qg, qj, qj2)) {
                return;
            }
            this.A00.A1O();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3091Qn
    public final void AJo(AbstractC3084Qg abstractC3084Qg) {
        this.A00.A06.A1F(abstractC3084Qg.A0H, this.A00.A0r);
    }
}
