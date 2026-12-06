package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.media.ads.network.common.model.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻩ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1307 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f3978;

    public C1307(C1299 c1299) {
        this.f3978 = c1299;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f3978;
        Ad ad = (Ad) arrayList.get(0);
        c1299.getClass();
        return ad.getContextData();
    }
}
