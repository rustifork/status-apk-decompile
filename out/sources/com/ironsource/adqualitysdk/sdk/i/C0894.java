package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔂ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0894 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0823 f2457;

    public C0894(C0823 c0823) {
        this.f2457 = c0823;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0823 c0823 = this.f2457;
        InterstitialListener interstitialListener = (InterstitialListener) arrayList.get(0);
        c0823.getClass();
        Interstitial.setInterstitialListener(interstitialListener);
        return null;
    }
}
