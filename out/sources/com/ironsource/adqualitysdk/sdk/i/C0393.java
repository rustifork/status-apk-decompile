package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.media.ads.network.common.model.ContextData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ĺ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0393 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f838;

    public C0393(C1299 c1299) {
        this.f838 = c1299;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f838;
        ContextData contextData = (ContextData) arrayList.get(0);
        c1299.getClass();
        return contextData.getAdvertisedContent();
    }
}
