package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0K extends C24310h {
    public C25705s A00;
    public List<C3504cn> A01;

    public C0K(C3537dL c3537dL) {
        super(c3537dL);
        this.A00 = new C25705s(this, 1, null, null, null);
    }

    public final void A20(C3610eX c3610eX) {
        if (this.A00 != null) {
            this.A00.A0c(c3610eX);
        }
    }

    public C25705s getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}
