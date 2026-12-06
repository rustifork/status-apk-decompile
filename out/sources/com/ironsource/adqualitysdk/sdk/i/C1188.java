package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﬤ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1188 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3563;

    public C1188(C1165 c1165) {
        this.f3563 = c1165;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        ArrayList<C1205> arrayList = new ArrayList(this.f3563.f3433.values());
        this.f3563.f3433.clear();
        for (C1205 c1205 : arrayList) {
            c1205.f3423 = null;
            c1205.f3686 = null;
            AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
            synchronized (abstractC1240M11298) {
                abstractC1240M11298.f3821.remove(c1205);
            }
        }
    }
}
