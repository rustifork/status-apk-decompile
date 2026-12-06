package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.丿, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1174 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3459;

    public C1174(C1095 c1095) {
        this.f3459 = c1095;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1095 c1095 = this.f3459;
        synchronized (c1095) {
            c1095.f3213 = true;
        }
        C0683 c0683 = this.f3459.f3217;
        if (c0683 != null) {
            c0683.mo10832();
        }
        Iterator it = new ArrayList(this.f3459.f3216).iterator();
        while (it.hasNext()) {
            ((InterfaceC1278) it.next()).mo10832();
        }
        this.f3459.f3216.clear();
        Iterator it2 = new ArrayList(this.f3459.f3215).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1278) it2.next()).mo10832();
        }
    }
}
