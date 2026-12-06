package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1063 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ ViewOnLayoutChangeListenerC1074 f3126;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1066 f3127;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f3128;

    public C1063(ViewGroup viewGroup, C1066 c1066, ViewOnLayoutChangeListenerC1074 viewOnLayoutChangeListenerC1074) {
        this.f3128 = viewGroup;
        this.f3127 = c1066;
        this.f3126 = viewOnLayoutChangeListenerC1074;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f3128.addView(this.f3127, new ViewGroup.LayoutParams(-1, -1));
        this.f3128.removeOnLayoutChangeListener(this.f3126);
        this.f3128.addOnLayoutChangeListener(this.f3126);
    }
}
