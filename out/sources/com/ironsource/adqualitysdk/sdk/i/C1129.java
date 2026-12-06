package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ℐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1129 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3328;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0670 f3329;

    public C1129(C1095 c1095, C0670 c0670) {
        this.f3328 = c1095;
        this.f3329 = c0670;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        C1095 c1095 = this.f3328;
        synchronized (c1095) {
            z = c1095.f3213;
        }
        if (z) {
            this.f3329.mo10832();
        } else {
            this.f3328.f3216.add(this.f3329);
        }
    }
}
