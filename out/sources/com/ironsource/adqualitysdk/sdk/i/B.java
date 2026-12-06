package com.ironsource.adqualitysdk.sdk.i;

import com.unity3d.services.banners.BannerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class B implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Y f164;

    public B(Y y) {
        this.f164 = y;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        Y y = this.f164;
        BannerView bannerView = (BannerView) arrayList.get(0);
        y.getClass();
        return bannerView.getPlacementId();
    }
}
