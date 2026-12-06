package com.ironsource.adqualitysdk.sdk.i;

import com.moloco.sdk.publisher.Banner;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮂ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1228 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1184 f3743;

    public C1228(C1184 c1184) {
        this.f3743 = c1184;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1184 c1184 = this.f3743;
        Banner banner = (Banner) arrayList.get(0);
        c1184.getClass();
        return banner.getAdShowListener();
    }
}
