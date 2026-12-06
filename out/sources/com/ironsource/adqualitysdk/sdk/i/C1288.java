package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺬ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1288 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1200 f3921;

    public C1288(C1200 c1200) {
        this.f3921 = c1200;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1200 c1200 = this.f3921;
        ImpressionDataListener impressionDataListener = (ImpressionDataListener) arrayList.get(0);
        c1200.getClass();
        IronSource.removeImpressionDataListener(impressionDataListener);
        return null;
    }
}
