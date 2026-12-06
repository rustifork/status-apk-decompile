package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.device.ads.DTBAdSize;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｸ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1345 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f4061;

    public C1345(C1181 c1181) {
        this.f4061 = c1181;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1181 c1181 = this.f4061;
        DTBAdSize dTBAdSize = (DTBAdSize) arrayList.get(0);
        c1181.getClass();
        return Boolean.valueOf(dTBAdSize.isInterstitialAd());
    }
}
