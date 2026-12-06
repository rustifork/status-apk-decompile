package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺙ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1279 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3909;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f3910;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3911;

    public C1279(C1205 c1205, Activity activity, Bundle bundle) {
        this.f3909 = c1205;
        this.f3911 = activity;
        this.f3910 = bundle;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f3909, this.f3911)) {
            this.f3909.f3686.getClass();
            this.f3909.getClass();
            C1205 c1205 = this.f3909;
            c1205.f3683 = false;
            Bundle bundle = this.f3910;
            if (bundle == null) {
                c1205.f3684 = false;
                return;
            }
            c1205.f3684 = bundle.getBoolean(C1205.f3678);
            C1205 c12052 = this.f3909;
            if (c12052.f3684) {
                c12052.f3683 = true;
            }
            c12052.f3681 = true;
        }
    }
}
