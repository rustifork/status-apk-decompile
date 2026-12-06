package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1059 implements InterfaceC1248 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3123;

    public C1059(C1005 c1005) {
        this.f3123 = c1005;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1248
    /* JADX INFO: renamed from: ﾒ */
    public final boolean mo10871(ViewOnTouchListenerC1244 viewOnTouchListenerC1244, View view, MotionEvent motionEvent) {
        C1005.m11157(this.f3123, motionEvent);
        return true;
    }
}
