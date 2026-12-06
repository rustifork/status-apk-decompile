package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.fairbid.ads.ImpressionData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0974 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0823 f2675;

    public C0974(C0823 c0823) {
        this.f2675 = c0823;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0823 c0823 = this.f2675;
        ImpressionData impressionData = (ImpressionData) arrayList.get(0);
        c0823.getClass();
        return impressionData.getAdvertiserDomain();
    }
}
