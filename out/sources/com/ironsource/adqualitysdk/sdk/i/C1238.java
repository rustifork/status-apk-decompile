package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1238 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3815;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f3816;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3817;

    public C1238(C1205 c1205, Activity activity, Bundle bundle) {
        this.f3815 = c1205;
        this.f3817 = activity;
        this.f3816 = bundle;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f3815, this.f3817)) {
            this.f3815.f3686.getClass();
            Bundle bundle = this.f3816;
            if (bundle != null) {
                bundle.putBoolean(C1205.f3678, this.f3815.f3684);
            }
            this.f3815.f3682 = true;
        }
    }
}
