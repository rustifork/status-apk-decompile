package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.כּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1201 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1200 f3661;

    public C1201(C1200 c1200) {
        this.f3661 = c1200;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1200 c1200 = this.f3661;
        LevelPlayNativeAd levelPlayNativeAd = (LevelPlayNativeAd) arrayList.get(0);
        LevelPlayNativeAdListener levelPlayNativeAdListener = (LevelPlayNativeAdListener) arrayList.get(1);
        c1200.getClass();
        levelPlayNativeAd.setListener(levelPlayNativeAdListener);
        return null;
    }
}
