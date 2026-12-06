package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.fairbid.internal.Constants;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓺ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0886 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0823 f2448;

    public C0886(C0823 c0823) {
        this.f2448 = c0823;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0823 c0823 = this.f2448;
        Constants.AdType adType = (Constants.AdType) arrayList.get(0);
        c0823.getClass();
        return adType.getPlacementType();
    }
}
