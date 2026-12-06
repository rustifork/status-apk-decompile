package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3778hL implements InterfaceC2981Me {
    public C3080Qc A00;

    public final void A00(C3080Qc c3080Qc) {
        this.A00 = c3080Qc;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2981Me
    public final void AEG(C3833iN c3833iN) {
        if (this.A00 != null && this.A00.A16() != null) {
            this.A00.A16().ACD();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2981Me
    public final void AEI(C3833iN c3833iN) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2981Me
    public final void AEK(C3833iN c3833iN, V1 v1) {
    }
}
