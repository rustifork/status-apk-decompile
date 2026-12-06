package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒮ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0843 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0841 f2295;

    public C0843(C0841 c0841) {
        this.f2295 = c0841;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean zMo11179;
        C0617 c0617 = this.f2295.f2287;
        String str = C0617.f1564;
        synchronized (c0617) {
            zMo11179 = AbstractC1094.m11178().mo11179();
        }
        if (zMo11179) {
            AbstractC5073n.m10818(new C0844(this), AbstractC1094.m11178().mo11195());
        }
    }
}
