package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.models.vast.VastAdSource;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ϊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0526 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f1248;

    public C0526(C1023 c1023) {
        this.f1248 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f1248;
        VastAdSource vastAdSource = (VastAdSource) arrayList.get(0);
        c1023.getClass();
        return vastAdSource.getCreatives();
    }
}
