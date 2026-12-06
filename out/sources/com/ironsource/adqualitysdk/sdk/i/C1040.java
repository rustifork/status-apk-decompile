package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.Ad;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵡ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1040 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f3094;

    public C1040(C1023 c1023) {
        this.f3094 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f3094;
        Ad ad = (Ad) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c1023.getClass();
        return ad.getBeacons(str);
    }
}
