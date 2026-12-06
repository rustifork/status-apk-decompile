package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1330 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1200 f4021;

    public C1330(C1200 c1200) {
        this.f4021 = c1200;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1200 c1200 = this.f4021;
        AdData adData = (AdData) arrayList.get(0);
        c1200.getClass();
        return adData.getServerData();
    }
}
