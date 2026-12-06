package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.model.AdPayload;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class C0 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ G0 f168;

    public C0(G0 g0) {
        this.f168 = g0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        G0 g0 = this.f168;
        AdPayload.AdUnit adUnit = (AdPayload.AdUnit) arrayList.get(0);
        g0.getClass();
        return adUnit.getCampaign();
    }
}
