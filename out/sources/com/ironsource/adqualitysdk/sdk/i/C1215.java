package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.Ad;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﭘ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1215 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f3727;

    public C1215(C1023 c1023) {
        this.f3727 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f3727;
        Ad ad = (Ad) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c1023.getClass();
        return ad.getAsset(str);
    }
}
