package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.appopen.AppOpenAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ꮭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0792 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f2145;

    public C0792(C0642 c0642) {
        this.f2145 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0642 c0642 = this.f2145;
        c0642.getClass();
        return new C0667(c0642, (AppOpenAd.AppOpenAdLoadCallback) AbstractC1111.m11219(arrayList, 0, AppOpenAd.AppOpenAdLoadCallback.class), c0765);
    }
}
