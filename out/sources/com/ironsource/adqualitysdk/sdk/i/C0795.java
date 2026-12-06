package com.ironsource.adqualitysdk.sdk.i;

import com.tapjoy.TJPlacement;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0795 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0501 f2147;

    public C0795(C0501 c0501) {
        this.f2147 = c0501;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0501 c0501 = this.f2147;
        TJPlacement tJPlacement = (TJPlacement) arrayList.get(0);
        c0501.getClass();
        return tJPlacement.getListener();
    }
}
