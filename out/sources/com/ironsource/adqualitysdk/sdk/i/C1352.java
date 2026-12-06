package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1352 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f4097;

    public C1352(C1299 c1299) {
        this.f4097 = c1299;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f4097;
        AdResponse adResponse = (AdResponse) arrayList.get(0);
        c1299.getClass();
        return Long.valueOf(adResponse.getPlacementId());
    }
}
