package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ῖ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1114 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3282;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0683 f3283;

    public C1114(C1095 c1095, C0683 c0683) {
        this.f3282 = c1095;
        this.f3283 = c0683;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        C1095 c1095 = this.f3282;
        c1095.f3217 = this.f3283;
        synchronized (c1095) {
            z = c1095.f3213;
        }
        if (z) {
            this.f3283.mo10832();
        }
    }
}
