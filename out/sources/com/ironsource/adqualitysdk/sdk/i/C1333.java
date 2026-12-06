package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｪ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1333 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f4024;

    public C1333(C1299 c1299) {
        this.f4024 = c1299;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f4024;
        AdResponse adResponse = (AdResponse) arrayList.get(0);
        c1299.getClass();
        return adResponse.getAdSets();
    }
}
