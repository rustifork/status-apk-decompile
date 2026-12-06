package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.warren.model.Advertisement;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5083s0 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5089v0 f549;

    public C5083s0(C5089v0 c5089v0) {
        this.f549 = c5089v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5089v0 c5089v0 = this.f549;
        Advertisement advertisement = (Advertisement) arrayList.get(0);
        c5089v0.getClass();
        return advertisement.getAdMarketId();
    }
}
