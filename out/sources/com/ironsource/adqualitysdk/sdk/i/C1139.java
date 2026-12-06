package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ⅽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1139 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f3357;

    public C1139(C0642 c0642) {
        this.f3357 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f3357.getClass();
        PublisherAdView publisherAdView = (PublisherAdView) AbstractC1111.m11219(arrayList, 0, PublisherAdView.class);
        this.f3357.getClass();
        publisherAdView.setAdListener((AdListener) AbstractC1111.m11219(arrayList, 1, AdListener.class));
        return null;
    }
}
