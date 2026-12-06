package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.device.ads.DTBAdResponse;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.בֿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1209 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f3693;

    public C1209(C1181 c1181) {
        this.f3693 = c1181;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1181 c1181 = this.f3693;
        DTBAdResponse dTBAdResponse = (DTBAdResponse) arrayList.get(0);
        c1181.getClass();
        return dTBAdResponse.getDTBAds();
    }
}
