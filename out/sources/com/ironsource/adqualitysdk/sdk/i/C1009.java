package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.AdData;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵁ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1009 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f2928;

    public C1009(C1023 c1023) {
        this.f2928 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f2928;
        AdData adData = (AdData) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c1023.getClass();
        return adData.getStringField(str);
    }
}
