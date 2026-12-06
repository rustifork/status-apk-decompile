package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.AdData;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1017 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f2941;

    public C1017(C1023 c1023) {
        this.f2941 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f2941;
        AdData adData = (AdData) arrayList.get(0);
        c1023.getClass();
        return adData.getHtml();
    }
}
