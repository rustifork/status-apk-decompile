package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0986 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0934 f2718;

    public C0986(C0934 c0934) {
        this.f2718 = c0934;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0934 c0934 = this.f2718;
        InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity = (InneractiveFullscreenAdActivity) arrayList.get(0);
        c0934.getClass();
        return inneractiveFullscreenAdActivity.getLayout();
    }
}
