package com.ironsource.adqualitysdk.sdk.i;

import com.mbridge.msdk.out.RewardInfo;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ј, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0557 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0398 f1396;

    public C0557(C0398 c0398) {
        this.f1396 = c0398;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0398 c0398 = this.f1396;
        RewardInfo rewardInfo = (RewardInfo) arrayList.get(0);
        c0398.getClass();
        return rewardInfo.getRewardName();
    }
}
