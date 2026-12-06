package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3175Tv implements InterfaceC3321Zo {
    public final /* synthetic */ TD A00;

    public C3175Tv(TD td) {
        this.A00 = td;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3321Zo
    public final void ADT(C3320Zn c3320Zn) {
        this.A00.A0D.set(c3320Zn.A00() != null);
        if (this.A00.A0E.get() && this.A00.A02 != null) {
            this.A00.A02.AEW(c3320Zn.A00() != null);
        }
    }
}
