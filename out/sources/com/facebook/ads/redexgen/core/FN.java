package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FN implements InterfaceC3495ce {
    public final /* synthetic */ C25173r A00;

    public FN(C25173r c25173r) {
        this.A00 = c25173r;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3495ce
    public final void A9d() {
        if (this.A00.A03 instanceof C25555d) {
            ((C25555d) this.A00.A03).A1W();
            C3180Ua.A02(UZ.A0e, null, ((G2) this.A00).A02.A25(), ((G2) this.A00).A04.A0A());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3495ce
    public final void AJF() {
        if (this.A00.A03 instanceof C25555d) {
            ((C25555d) this.A00.A03).A1a(this.A00.A0M);
            C3180Ua.A02(UZ.A0e, null, ((G2) this.A00).A02.A25(), ((G2) this.A00).A04.A0A());
        }
        this.A00.A0k();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3495ce
    public final void AJT() {
        this.A00.A0c();
        if (this.A00.A03 instanceof C25555d) {
            ((C25555d) this.A00.A03).getAdDetailsView().setVisibility(8);
        }
    }
}
