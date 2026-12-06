package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.mediationsdk.model.Placement;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ｌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1314 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1200 f3988;

    public C1314(C1200 c1200) {
        this.f3988 = c1200;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1200 c1200 = this.f3988;
        Placement placement = (Placement) arrayList.get(0);
        c1200.getClass();
        if (placement != null) {
            return placement.getPlacementName();
        }
        return null;
    }
}
