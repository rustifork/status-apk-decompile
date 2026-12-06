package com.facebook.ads.redexgen.core;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2696Bc implements InterfaceC3719gK {
    public static final C2696Bc A00 = new C2696Bc();

    public static C2696Bc A00() {
        return A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3719gK
    public final long AC6() {
        return SystemClock.elapsedRealtime();
    }
}
