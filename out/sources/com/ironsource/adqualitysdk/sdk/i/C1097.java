package com.ironsource.adqualitysdk.sdk.i;

import com.chartboost.sdk.InPlay.CBInPlay;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ἷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1097 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1068 f3252;

    public C1097(C1068 c1068) {
        this.f3252 = c1068;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1068 c1068 = this.f3252;
        CBInPlay cBInPlay = (CBInPlay) arrayList.get(0);
        c1068.getClass();
        return cBInPlay.getLocation();
    }
}
