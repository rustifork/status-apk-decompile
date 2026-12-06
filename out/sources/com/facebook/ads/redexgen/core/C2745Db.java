package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2745Db implements InterfaceC3551dZ {
    public final View A00;
    public final C3537dL A01;

    public C2745Db(C3537dL c3537dL, View view) {
        this.A01 = c3537dL;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3551dZ
    public final double A9N() {
        C3611eY result = C3610eX.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
