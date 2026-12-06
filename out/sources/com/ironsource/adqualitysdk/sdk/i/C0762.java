package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.อ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0762 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f2075;

    public C0762(C0642 c0642) {
        this.f2075 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f2075.getClass();
        return ((NativeAdView) AbstractC1111.m11219(arrayList, 0, NativeAdView.class)).getCallToActionView();
    }
}
