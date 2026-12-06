package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.core.ad.AdPresenter;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵀ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1008 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f2927;

    public C1008(C0997 c0997) {
        this.f2927 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f2927;
        AdPresenter adPresenter = (AdPresenter) arrayList.get(0);
        c0997.getClass();
        return adPresenter.getSessionId();
    }
}
