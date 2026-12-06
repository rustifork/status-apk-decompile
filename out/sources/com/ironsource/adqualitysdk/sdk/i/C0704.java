package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.models.vast.VideoClicks;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ܙ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0704 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f1847;

    public C0704(C1023 c1023) {
        this.f1847 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f1847;
        VideoClicks videoClicks = (VideoClicks) arrayList.get(0);
        c1023.getClass();
        return videoClicks.getClickTrackingList();
    }
}
