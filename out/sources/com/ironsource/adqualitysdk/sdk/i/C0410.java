package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ŧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0410 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0397 f921;

    public C0410(C0397 c0397) {
        this.f921 = c0397;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
        C0435 c0435 = this.f921.f842.f4029;
        synchronized (abstractC1240M11298) {
            abstractC1240M11298.f3821.add(c0435);
        }
        AbstractC5073n.m10816(new C0423(this));
    }
}
