package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.খ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0720 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f1875;

    public C0720(C0642 c0642) {
        this.f1875 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f1875.getClass();
        return ((NativeAdView) AbstractC1111.m11219(arrayList, 0, NativeAdView.class)).getPriceView();
    }
}
