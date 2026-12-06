package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import tv.superawesome.lib.samodelspace.saad.SAAd;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0503 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0494 f1209;

    public C0503(C0494 c0494) {
        this.f1209 = c0494;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0494 c0494 = this.f1209;
        SAAd sAAd = (SAAd) arrayList.get(0);
        c0494.getClass();
        return sAAd.writeToJson();
    }
}
