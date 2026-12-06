package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ງ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0773 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f2098;

    public C0773(C0642 c0642) {
        this.f2098 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f2098.getClass();
        AdManagerAdView adManagerAdView = (AdManagerAdView) AbstractC1111.m11219(arrayList, 0, AdManagerAdView.class);
        this.f2098.getClass();
        adManagerAdView.setAdListener((AdListener) AbstractC1111.m11219(arrayList, 1, AdListener.class));
        return null;
    }
}
