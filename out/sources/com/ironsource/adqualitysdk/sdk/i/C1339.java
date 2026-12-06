package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.ng.models.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1339 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f4034;

    public C1339(C0997 c0997) {
        this.f4034 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f4034;
        Ad ad = (Ad) arrayList.get(0);
        c0997.getClass();
        return ad.isEndCardEnabled();
    }
}
