package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.ads.AdContainer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1371 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f4148;

    public C1371(C1299 c1299) {
        this.f4148 = c1299;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f4148;
        AdContainer adContainer = (AdContainer) arrayList.get(0);
        c1299.getClass();
        return adContainer.getDataModel();
    }
}
