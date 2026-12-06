package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1302 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1200 f3975;

    public C1302(C1200 c1200) {
        this.f3975 = c1200;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1200 c1200 = this.f3975;
        ImpressionData impressionData = (ImpressionData) arrayList.get(0);
        c1200.getClass();
        return impressionData.getAllData();
    }
}
