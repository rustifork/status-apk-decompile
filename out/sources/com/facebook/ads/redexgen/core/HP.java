package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HP implements InterfaceC3233Wc {
    public final /* synthetic */ C25394n A00;

    public HP(C25394n c25394n) {
        this.A00 = c25394n;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3233Wc
    public final void ACp() {
        this.A00.A0M.ACy(this.A00.A0C);
        this.A00.A0M.ACZ();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3233Wc
    public final void AEn(float f) {
        int i;
        float totalForce = (this.A00.A0C - f) + (this.A00.A0a ? 0 : this.A00.A0P.getDuration());
        if (this.A00.A0a) {
            i = this.A00.A0C;
        } else {
            i = this.A00.A0B;
        }
        float seenTime = i;
        this.A00.A0M.AJs(totalForce / seenTime);
    }
}
