package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import java.util.Collections;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓒ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0862 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0821 f2334;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2335;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2336;

    public C0862(C0821 c0821, String str, Activity activity) {
        this.f2334 = c0821;
        this.f2336 = str;
        this.f2335 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1212.m11287(this.f2334.f2210, this.f2336, false, false, Collections.singletonList(this.f2335));
    }
}
