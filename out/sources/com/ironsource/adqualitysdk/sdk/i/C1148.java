package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.〱, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1148 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3408;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1278 f3409;

    public C1148(C1095 c1095, InterfaceC1278 interfaceC1278) {
        this.f3408 = c1095;
        this.f3409 = interfaceC1278;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        this.f3408.f3215.add(this.f3409);
        C1095 c1095 = this.f3408;
        synchronized (c1095) {
            z = c1095.f3213;
        }
        if (z) {
            this.f3409.mo10832();
        }
    }
}
