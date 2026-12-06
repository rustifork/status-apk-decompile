package com.ironsource.adqualitysdk.sdk.i;

import com.mbridge.msdk.out.RewardInfo;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.с, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0570 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0398 f1448;

    public C0570(C0398 c0398) {
        this.f1448 = c0398;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0398 c0398 = this.f1448;
        RewardInfo rewardInfo = (RewardInfo) arrayList.get(0);
        c0398.getClass();
        return Boolean.valueOf(rewardInfo.isCompleteView());
    }
}
