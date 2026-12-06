package com.ironsource.adqualitysdk.sdk.i;

import com.explorestack.protobuf.adcom.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.к, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0565 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0533 f1408;

    public C0565(C0533 c0533) {
        this.f1408 = c0533;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0533 c0533 = this.f1408;
        Ad.Display.Banner banner = (Ad.Display.Banner) arrayList.get(0);
        c0533.getClass();
        return banner.getExtProtoList();
    }
}
