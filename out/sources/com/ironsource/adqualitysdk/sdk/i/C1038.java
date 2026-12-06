package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵟ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1038 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1015 f3090;

    public C1038(C1015 c1015) {
        this.f3090 = c1015;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        HashSet hashSet;
        C1007.m11163(this.f3090.f2937, true);
        C1007 c1007 = this.f3090.f2937;
        synchronized (c1007) {
            hashSet = new HashSet(c1007.f2924);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC0623) it.next()).mo10969();
        }
    }
}
