package com.ironsource.adqualitysdk.sdk.i;

import com.hyprmx.android.sdk.api.data.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0882 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0758 f2442;

    public C0882(C0758 c0758) {
        this.f2442 = c0758;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0758 c0758 = this.f2442;
        Ad ad = (Ad) arrayList.get(0);
        c0758.getClass();
        return ad.type;
    }
}
