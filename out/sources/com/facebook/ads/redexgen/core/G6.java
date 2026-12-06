package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class G6 implements InterfaceC3233Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC3224Vt A01;
    public final /* synthetic */ G2 A02;
    public final /* synthetic */ C2740Cw A03;

    public G6(G2 g2, int i, C2740Cw c2740Cw, AbstractRunnableC3224Vt abstractRunnableC3224Vt) {
        this.A02 = g2;
        this.A00 = i;
        this.A03 = c2740Cw;
        this.A01 = abstractRunnableC3224Vt;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3233Wc
    public final void ACp() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3233Wc
    public final void AEn(float f) {
        this.A02.A08.setProgress(100.0f * (1.0f - (f / this.A00)));
        if (this.A03 != null) {
            C2740Cw c2740Cw = this.A03;
            float percentage = this.A00;
            c2740Cw.A07((int) ((percentage - f) * 1000.0f));
        }
    }
}
