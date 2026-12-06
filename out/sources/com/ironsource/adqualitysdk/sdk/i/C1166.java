package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ヶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1166 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3434;

    public C1166(C1165 c1165) {
        this.f3434 = c1165;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        ArrayList arrayList = new ArrayList(this.f3434.f3431.values());
        this.f3434.f3431.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C5074n0) it.next()).m10823();
        }
    }
}
