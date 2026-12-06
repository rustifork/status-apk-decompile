package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.De, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2748De extends AbstractC3026Nz {
    public final /* synthetic */ C2746Dc A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2748De(C2746Dc c2746Dc, double d, double d2, double d3, boolean z) {
        super(d, d2, d3, z);
        this.A00 = c2746Dc;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3026Nz
    public final void A00(boolean z, boolean z2, O1 o1) {
        if ((!U7.A0z(this.A00.A0D) || !this.A00.A09) && z2) {
            this.A00.A09 = true;
            this.A00.A0R(this.A00.A0J, this.A00.A0J(EnumC3544dS.A03));
        }
    }
}
