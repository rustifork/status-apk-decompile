package com.ironsource.adqualitysdk.sdk.i;

import com.yandex.mobile.ads.common.ImpressionData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class t1 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1 f555;

    public t1(C1 c1) {
        this.f555 = c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1 c1 = this.f555;
        ImpressionData impressionData = (ImpressionData) arrayList.get(0);
        c1.getClass();
        return impressionData.getRawData();
    }
}
