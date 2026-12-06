package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1320 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f4004;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f4005;

    public C1320(C1205 c1205, Activity activity) {
        this.f4004 = c1205;
        this.f4005 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f4004, this.f4005)) {
            AbstractC5073n.m10819(new C1356(this));
            C1205 c1205 = this.f4004;
            if (c1205.f3683 && c1205.f3684 && this.f4005.isFinishing()) {
                C1205 c12052 = this.f4004;
                c12052.m10914(this.f4005);
                c12052.f3684 = false;
            }
        }
    }
}
