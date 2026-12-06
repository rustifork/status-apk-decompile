package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.device.ads.DTBAdResponse;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1293 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f3927;

    public C1293(C1181 c1181) {
        this.f3927 = c1181;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1181 c1181 = this.f3927;
        DTBAdResponse dTBAdResponse = (DTBAdResponse) arrayList.get(0);
        c1181.getClass();
        return dTBAdResponse.getBidId();
    }
}
