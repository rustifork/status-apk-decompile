package com.ironsource.adqualitysdk.sdk.i;

import com.applovin.sdk.AppLovinAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ถ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0749 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0738 f2019;

    public C0749(C0738 c0738) {
        this.f2019 = c0738;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0738 c0738 = this.f2019;
        AppLovinAd appLovinAd = (AppLovinAd) arrayList.get(0);
        c0738.getClass();
        return appLovinAd.getType();
    }
}
