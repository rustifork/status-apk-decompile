package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.reward.RewardItem;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.น, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0751 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f2021;

    public C0751(C0642 c0642) {
        this.f2021 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f2021.getClass();
        return Integer.valueOf(((RewardItem) AbstractC1111.m11219(arrayList, 0, RewardItem.class)).getAmount());
    }
}
