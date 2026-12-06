package com.ironsource.adqualitysdk.sdk.i;

import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.х, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0573 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0398 f1454;

    public C0573(C0398 c0398) {
        this.f1454 = c0398;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0398 c0398 = this.f1454;
        MBridgeIds mBridgeIds = (MBridgeIds) arrayList.get(0);
        c0398.getClass();
        return mBridgeIds.getPlacementId();
    }
}
