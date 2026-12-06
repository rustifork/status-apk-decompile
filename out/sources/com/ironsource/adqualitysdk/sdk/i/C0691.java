package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ۂ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0691 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1829;

    public C0691(C0617 c0617) {
        this.f1829 = c0617;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        ArrayList arrayList;
        C0617 c0617 = this.f1829;
        Iterator it = (c0617.f1576 != null ? new ArrayList(c0617.f1576) : new ArrayList()).iterator();
        while (it.hasNext()) {
            ((C1128) it.next()).m11234();
        }
        C0617 c06172 = this.f1829;
        synchronized (c06172) {
            arrayList = c06172.f1576;
        }
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f1829.f1576 = null;
        this.f1829.f1571 = null;
    }
}
