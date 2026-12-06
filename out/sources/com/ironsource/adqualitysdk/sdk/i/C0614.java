package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ո, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0614 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0569 f1560;

    public C0614(C0569 c0569) {
        this.f1560 = c0569;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f1560.getClass();
        return ((AdView) AbstractC1111.m11219(arrayList, 0, AdView.class)).getBannerAd();
    }
}
