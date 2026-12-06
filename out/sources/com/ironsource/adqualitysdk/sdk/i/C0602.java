package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ӵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0602 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0569 f1541;

    public C0602(C0569 c0569) {
        this.f1541 = c0569;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f1541.getClass();
        return ((RewardedInterstitialAd) AbstractC1111.m11219(arrayList, 0, RewardedInterstitialAd.class)).getAdMetadata();
    }
}
