package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.doubleclick.PublisherAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.へ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1154 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f3415;

    public C1154(C0642 c0642) {
        this.f3415 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f3415.getClass();
        return ((PublisherAdView) AbstractC1111.m11219(arrayList, 0, PublisherAdView.class)).getVideoController();
    }
}
