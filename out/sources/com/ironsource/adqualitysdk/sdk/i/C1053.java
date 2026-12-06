package com.ironsource.adqualitysdk.sdk.i;

import com.facebook.ads.internal.adapters.AdAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1053 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0984 f3112;

    public C1053(C0984 c0984) {
        this.f3112 = c0984;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0984 c0984 = this.f3112;
        AdAdapter adAdapter = (AdAdapter) arrayList.get(0);
        c0984.getClass();
        return adAdapter.getPlacementType();
    }
}
