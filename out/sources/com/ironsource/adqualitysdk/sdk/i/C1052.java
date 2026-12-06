package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ḭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1052 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0984 f3111;

    public C1052(C0984 c0984) {
        this.f3111 = c0984;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0984 c0984 = this.f3111;
        WeakHashMap weakHashMap = (WeakHashMap) arrayList.get(0);
        c0984.getClass();
        return new C1010(c0984, weakHashMap, c0765);
    }
}
