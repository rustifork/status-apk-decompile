package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.Ad;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1018 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f2942;

    public C1018(C1023 c1023) {
        this.f2942 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f2942;
        Ad ad = (Ad) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c1023.getClass();
        return ad.getAssetUrl(str);
    }
}
