package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0456 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0453 f988;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ View f989;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ViewOnClickListenerC0400 f990;

    public C0456(C0453 c0453, ViewOnClickListenerC0400 viewOnClickListenerC0400, View view) {
        this.f988 = c0453;
        this.f990 = viewOnClickListenerC0400;
        this.f989 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f988.f984.mo10870(this.f990, this.f989);
    }
}
