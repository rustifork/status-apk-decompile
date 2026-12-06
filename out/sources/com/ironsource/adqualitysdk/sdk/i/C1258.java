package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.ng.models.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1258 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f3856;

    public C1258(C0997 c0997) {
        this.f3856 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f3856;
        Ad ad = (Ad) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c0997.getClass();
        return ad.getAssetHtml(str);
    }
}
