package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ۅ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0693 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f1832;

    public C0693(C0642 c0642) {
        this.f1832 = c0642;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        this.f1832.getClass();
        AdView adView = (AdView) AbstractC1111.m11219(arrayList, 0, AdView.class);
        this.f1832.getClass();
        adView.setAdListener((AdListener) AbstractC1111.m11219(arrayList, 1, AdListener.class));
        return null;
    }
}
