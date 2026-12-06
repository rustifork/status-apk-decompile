package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.models.vast.Wrapper;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0459 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f993;

    public C0459(C1023 c1023) {
        this.f993 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f993;
        Wrapper wrapper = (Wrapper) arrayList.get(0);
        c1023.getClass();
        return wrapper.getCreatives();
    }
}
