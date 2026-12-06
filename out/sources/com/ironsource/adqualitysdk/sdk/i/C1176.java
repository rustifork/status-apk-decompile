package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.乁, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1176 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3460;

    public C1176(C1165 c1165) {
        this.f3460 = c1165;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        ArrayList<m1> arrayList = new ArrayList(this.f3460.f3432.values());
        this.f3460.f3432.clear();
        for (m1 m1Var : arrayList) {
            m1Var.f3423 = null;
            C0896.m11050().m11051(m1Var);
        }
    }
}
