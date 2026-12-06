package com.ironsource.adqualitysdk.sdk.i;

import com.explorestack.protobuf.adcom.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ԏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0609 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0533 f1556;

    public C0609(C0533 c0533) {
        this.f1556 = c0533;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0533 c0533 = this.f1556;
        Ad.Display display = (Ad.Display) arrayList.get(0);
        c0533.getClass();
        return display.getAdm();
    }
}
