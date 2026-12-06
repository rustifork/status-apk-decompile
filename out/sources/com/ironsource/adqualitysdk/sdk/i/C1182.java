package com.ironsource.adqualitysdk.sdk.i;

import com.chartboost.sdk.Chartboost;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.忄, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1182 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1068 f3533;

    public C1182(C1068 c1068) {
        this.f3533 = c1068;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1068 c1068 = this.f3533;
        c1068.getClass();
        Chartboost.setDelegate(new C1087(c1068, Chartboost.getDelegate(), c0765));
        return null;
    }
}
