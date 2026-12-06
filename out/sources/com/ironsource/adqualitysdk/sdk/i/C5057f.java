package com.ironsource.adqualitysdk.sdk.i;

import com.qq.e.ads.rewardvideo.RewardVideoAD;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5057f implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5063i f413;

    public C5057f(C5063i c5063i) {
        this.f413 = c5063i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5063i c5063i = this.f413;
        RewardVideoAD rewardVideoAD = (RewardVideoAD) arrayList.get(0);
        c5063i.getClass();
        return Integer.valueOf(rewardVideoAD.getRewardAdType());
    }
}
