package com.facebook.ads.redexgen.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C26026y extends AbstractC3783hQ {
    public C26026y(C3537dL c3537dL, NT nt) {
        super(c3537dL, nt);
    }

    private C3781hO A00(Runnable runnable) {
        return new C3781hO(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3783hQ
    public final AbstractC2990Mo A0I() {
        C3838iS successfullyLoadedAdapter = (C3838iS) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3783hQ
    public final void A0P() {
        C3838iS interstitialAdapter = (C3838iS) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3783hQ
    public final void A0R(MP mp, TE te, TC tc, NU nu) {
        C3838iS c3838iS = (C3838iS) mp;
        C3782hP c3782hP = new C3782hP(this, nu, c3838iS);
        A0H().postDelayed(c3782hP, te.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c3838iS.A0A(this.A0B, A00(c3782hP), nu, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}
