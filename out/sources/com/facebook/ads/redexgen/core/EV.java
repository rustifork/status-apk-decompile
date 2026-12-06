package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EV implements InterfaceC3635ew {
    public final /* synthetic */ C3534dI A00;

    public EV(C3534dI c3534dI) {
        this.A00 = c3534dI;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3635ew
    public final void AGQ() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3635ew
    public final void AGS(C3637ey c3637ey) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c3637ey != null && c3637ey.A00()) {
            this.A00.A02.A4b(this.A00.A03.A8x());
        } else {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }
}
