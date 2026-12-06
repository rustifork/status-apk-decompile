package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2939Ko extends AbstractRunnableC3224Vt {
    public final WeakReference<C3610eX> A00;

    public C2939Ko(C3610eX c3610eX) {
        this.A00 = new WeakReference<>(c3610eX);
    }

    public C2939Ko(WeakReference<C3610eX> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        C3610eX viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
