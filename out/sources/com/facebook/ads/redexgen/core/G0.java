package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class G0 implements InterfaceC3484cT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2820Fy A01;

    public G0(C2820Fy c2820Fy, int i) {
        this.A01 = c2820Fy;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void ABr() {
        this.A01.A0E();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void ACZ() {
        this.A01.A0V(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void ACy(int i) {
        C2820Fy.A02(this.A01, i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void ADI(float f) {
        if (!this.A01.A08) {
            this.A01.A0J(f);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void AFE(boolean z) {
        this.A01.A0U(z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void AFg(String str) {
        this.A01.A0D.A0F().A3S(str);
        this.A01.A0I.A4b(this.A01.A0J.A7t());
        this.A01.A0K(3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void AJr() {
        this.A01.setUnskippableSecondsComplete(false);
        this.A01.A0H.setProgressImmediate(0.0f);
        this.A01.A0H.setToolbarActionMode(2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3484cT
    public final void AJs(float f) {
        this.A01.A0H.setProgress(100.0f * f);
    }
}
