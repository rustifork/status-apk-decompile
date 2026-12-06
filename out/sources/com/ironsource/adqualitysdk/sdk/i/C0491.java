package com.ironsource.adqualitysdk.sdk.i;

import com.tapjoy.TJPlacementData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0491 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0501 f1127;

    public C0491(C0501 c0501) {
        this.f1127 = c0501;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0501 c0501 = this.f1127;
        TJPlacementData tJPlacementData = (TJPlacementData) arrayList.get(0);
        c0501.getClass();
        return tJPlacementData.getHttpResponse();
    }
}
