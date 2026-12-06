package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ľ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0397 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1338 f842;

    public C0397(C1338 c1338) {
        this.f842 = c1338;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1338 c1338 = this.f842;
        if (c1338.f4029 == null) {
            c1338.f4029 = new C0435(this);
            c1338.f4031.post(new C0410(this));
        }
    }
}
