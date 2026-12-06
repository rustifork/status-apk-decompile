package com.ironsource.adqualitysdk.sdk.i;

import com.five_corp.ad.FiveAdInterface;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ע, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0635 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0578 f1617;

    public C0635(C0578 c0578) {
        this.f1617 = c0578;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0578 c0578 = this.f1617;
        FiveAdInterface fiveAdInterface = (FiveAdInterface) arrayList.get(0);
        c0578.getClass();
        return fiveAdInterface.getAdParameter();
    }
}
