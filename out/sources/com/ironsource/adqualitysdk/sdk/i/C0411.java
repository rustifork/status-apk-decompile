package com.ironsource.adqualitysdk.sdk.i;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ŷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0411 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0377 f922;

    public C0411(C0377 c0377) {
        this.f922 = c0377;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0377 c0377 = this.f922;
        BannerExpressView bannerExpressView = (BannerExpressView) arrayList.get(0);
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = (PAGBannerAdWrapperListener) arrayList.get(1);
        c0377.getClass();
        bannerExpressView.setExpressInteractionListener(pAGBannerAdWrapperListener);
        return null;
    }
}
