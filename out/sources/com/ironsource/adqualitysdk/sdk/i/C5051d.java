package com.ironsource.adqualitysdk.sdk.i;

import com.qq.e.comm.managers.status.APPStatus;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5051d implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5063i f399;

    public C5051d(C5063i c5063i) {
        this.f399 = c5063i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5063i c5063i = this.f399;
        APPStatus aPPStatus = (APPStatus) arrayList.get(0);
        c5063i.getClass();
        return aPPStatus.getAPPID();
    }
}
