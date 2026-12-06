package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0890 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0823 f2455;

    public C0890(C0823 c0823) {
        this.f2455 = c0823;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0823 c0823 = this.f2455;
        RewardedListener rewardedListener = (RewardedListener) arrayList.get(0);
        c0823.getClass();
        Rewarded.setRewardedListener(rewardedListener);
        return null;
    }
}
