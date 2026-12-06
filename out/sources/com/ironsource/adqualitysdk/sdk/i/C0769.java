package com.ironsource.adqualitysdk.sdk.i;

import com.hyprmx.android.sdk.model.PreloadedVastData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ใ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0769 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0758 f2093;

    public C0769(C0758 c0758) {
        this.f2093 = c0758;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0758 c0758 = this.f2093;
        PreloadedVastData preloadedVastData = (PreloadedVastData) arrayList.get(0);
        c0758.getClass();
        return preloadedVastData.getParameters();
    }
}
