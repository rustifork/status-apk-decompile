package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1235 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3811;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3812;

    public C1235(C1205 c1205, Activity activity) {
        this.f3811 = c1205;
        this.f3812 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f3811, this.f3812)) {
            this.f3811.f3686.onActivityPaused(this.f3812);
        }
    }
}
