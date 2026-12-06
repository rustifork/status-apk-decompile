package com.ironsource.adqualitysdk.sdk.i;

import com.qq.e.ads.LiteAbstractAD;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5054e implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5063i f410;

    public C5054e(C5063i c5063i) {
        this.f410 = c5063i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5063i c5063i = this.f410;
        LiteAbstractAD liteAbstractAD = (LiteAbstractAD) arrayList.get(0);
        c5063i.getClass();
        return liteAbstractAD.getExtraInfo();
    }
}
