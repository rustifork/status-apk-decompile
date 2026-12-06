package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ゥ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1160 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f3419;

    public C1160(C0642 c0642) {
        this.f3419 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0642 c0642 = this.f3419;
        c0642.getClass();
        return new C0668(c0642, (AdListener) AbstractC1111.m11219(arrayList, 0, AdListener.class), c0765);
    }
}
