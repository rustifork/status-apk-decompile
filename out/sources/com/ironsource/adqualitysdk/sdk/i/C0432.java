package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ȉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0432 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0404 f959;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ MotionEvent f960;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ View f961;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ViewOnTouchListenerC1244 f962;

    public C0432(C0404 c0404, ViewOnTouchListenerC1244 viewOnTouchListenerC1244, View view, MotionEvent motionEvent) {
        this.f959 = c0404;
        this.f962 = viewOnTouchListenerC1244;
        this.f961 = view;
        this.f960 = motionEvent;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f959.f906.mo10871(this.f962, this.f961, this.f960);
    }
}
