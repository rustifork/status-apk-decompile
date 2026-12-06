package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.banner.widget.BannerView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˤ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0513 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f1218;

    public C0513(C0997 c0997) {
        this.f1218 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f1218;
        BannerView bannerView = (BannerView) arrayList.get(0);
        c0997.getClass();
        return bannerView.getAdSpaceId();
    }
}
