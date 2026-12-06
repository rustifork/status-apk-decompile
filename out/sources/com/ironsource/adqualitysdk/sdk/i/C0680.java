package com.ironsource.adqualitysdk.sdk.i;

import io.bidmachine.AdRequestParameters;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ړ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0680 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0533 f1807;

    public C0680(C0533 c0533) {
        this.f1807 = c0533;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0533 c0533 = this.f1807;
        AdRequestParameters adRequestParameters = (AdRequestParameters) arrayList.get(0);
        c0533.getClass();
        return adRequestParameters.getPlacementId();
    }
}
