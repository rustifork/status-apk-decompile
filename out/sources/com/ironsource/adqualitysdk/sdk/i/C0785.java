package com.ironsource.adqualitysdk.sdk.i;

import com.hyprmx.android.sdk.core.HyprMXController;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ꭸ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0785 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0758 f2126;

    public C0785(C0758 c0758) {
        this.f2126 = c0758;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0758 c0758 = this.f2126;
        HyprMXController hyprMXController = (HyprMXController) arrayList.get(0);
        c0758.getClass();
        return hyprMXController.getPlacementController();
    }
}
