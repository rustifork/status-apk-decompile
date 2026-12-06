package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3157Tc implements InterfaceC3190Uk {
    public WeakReference<C3080Qc> A00;

    public C3157Tc(C3080Qc c3080Qc) {
        this.A00 = new WeakReference<>(c3080Qc);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3190Uk
    public final void AEW(boolean z) {
        if (this.A00.get() != null) {
            this.A00.get().A1f(z, false);
        }
    }
}
