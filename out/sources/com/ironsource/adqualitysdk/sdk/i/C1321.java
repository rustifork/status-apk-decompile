package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.aps.ads.ApsAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1321 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f4006;

    public C1321(C1181 c1181) {
        this.f4006 = c1181;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1181 c1181 = this.f4006;
        ApsAd apsAd = (ApsAd) arrayList.get(0);
        c1181.getClass();
        return apsAd.getSlotUuid();
    }
}
