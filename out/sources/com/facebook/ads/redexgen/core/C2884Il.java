package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2884Il implements InterfaceC3321Zo {
    public final WeakReference<C5Q> A00;

    public C2884Il(C5Q c5q) {
        this.A00 = new WeakReference<>(c5q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3321Zo
    public final void ADT(C3320Zn c3320Zn) {
        C5Q c5q = this.A00.get();
        if (c5q != null) {
            c5q.A06 = c3320Zn.A00() != null;
            c5q.A02();
        }
    }
}
