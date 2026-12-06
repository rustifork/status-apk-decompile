package com.ironsource.adqualitysdk.sdk.i;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ƨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0421 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0377 f932;

    public C0421(C0377 c0377) {
        this.f932 = c0377;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0377 c0377 = this.f932;
        PAGRewardItem pAGRewardItem = (PAGRewardItem) arrayList.get(0);
        c0377.getClass();
        return pAGRewardItem.getRewardName();
    }
}
