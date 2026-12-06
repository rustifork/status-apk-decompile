package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵤ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1043 implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0918 f3097;

    public C1043(C0918 c0918) {
        this.f3097 = c0918;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10832() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3097.f2498);
            this.f3097.f2498.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
