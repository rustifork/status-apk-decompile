package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.video.vast.model.VastScenario;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ו, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0624 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f1586;

    public C0624(C0997 c0997) {
        this.f1586 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f1586;
        VastScenario vastScenario = (VastScenario) arrayList.get(0);
        c0997.getClass();
        return vastScenario.vastMediaFileScenario;
    }
}
