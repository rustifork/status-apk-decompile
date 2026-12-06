package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.model.AdPayload;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5097z0 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ G0 f624;

    public C5097z0(G0 g0) {
        this.f624 = g0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        G0 g0 = this.f624;
        AdPayload adPayload = (AdPayload) arrayList.get(0);
        g0.getClass();
        return adPayload.adUnit();
    }
}
