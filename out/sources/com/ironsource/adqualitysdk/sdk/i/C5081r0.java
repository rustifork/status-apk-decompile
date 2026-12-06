package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.warren.model.Placement;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5081r0 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5089v0 f535;

    public C5081r0(C5089v0 c5089v0) {
        this.f535 = c5089v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5089v0 c5089v0 = this.f535;
        Placement placement = (Placement) arrayList.get(0);
        c5089v0.getClass();
        return Boolean.valueOf(placement.isIncentivized());
    }
}
