package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﭴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1226 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3740;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3741;

    public C1226(C1205 c1205, Activity activity) {
        this.f3740 = c1205;
        this.f3741 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f3740, this.f3741)) {
            AbstractC5073n.m10819(new C1227(this));
            C1205 c1205 = this.f3740;
            if (c1205.f3683 && !c1205.f3682 && this.f3741.isFinishing()) {
                C1205 c12052 = this.f3740;
                c12052.m10914(this.f3741);
                c12052.f3684 = false;
            }
        }
    }
}
