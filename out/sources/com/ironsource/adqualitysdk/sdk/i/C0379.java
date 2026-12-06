package com.ironsource.adqualitysdk.sdk.i;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.č, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0379 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0377 f796;

    public C0379(C0377 c0377) {
        this.f796 = c0377;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0377 c0377 = this.f796;
        PAGBannerAd pAGBannerAd = (PAGBannerAd) arrayList.get(0);
        c0377.getClass();
        return pAGBannerAd.getBannerView();
    }
}
