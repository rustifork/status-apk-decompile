package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class K0 implements InterfaceC3321Zo {
    public final WeakReference<C25595h> A00;

    public K0(C25595h c25595h) {
        this.A00 = new WeakReference<>(c25595h);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3321Zo
    public final void ADT(C3320Zn c3320Zn) {
        C25595h c25595h = this.A00.get();
        if (c25595h != null) {
            c25595h.A04 = c3320Zn.A00() != null;
            c25595h.A02();
        }
    }
}
