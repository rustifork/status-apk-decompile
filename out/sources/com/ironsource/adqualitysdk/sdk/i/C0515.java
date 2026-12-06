package com.ironsource.adqualitysdk.sdk.i;

import com.tapjoy.TJPlacementData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ͺ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0515 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0501 f1220;

    public C0515(C0501 c0501) {
        this.f1220 = c0501;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0501 c0501 = this.f1220;
        TJPlacementData tJPlacementData = (TJPlacementData) arrayList.get(0);
        c0501.getClass();
        return tJPlacementData.getPlacementName();
    }
}
