package com.ironsource.adqualitysdk.sdk.i;

import com.explorestack.protobuf.adcom.Ad;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ט, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0627 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0533 f1593;

    public C0627(C0533 c0533) {
        this.f1593 = c0533;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0533 c0533 = this.f1593;
        Ad ad = (Ad) arrayList.get(0);
        c0533.getClass();
        return ad.getExtProtoList();
    }
}
