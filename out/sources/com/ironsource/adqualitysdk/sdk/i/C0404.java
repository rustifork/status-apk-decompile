package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ŕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0404 implements InterfaceC1248 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1248 f906;

    public C0404(InterfaceC1248 interfaceC1248) {
        this.f906 = interfaceC1248;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1248
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean mo10871(ViewOnTouchListenerC1244 viewOnTouchListenerC1244, View view, MotionEvent motionEvent) {
        AbstractC5073n.m10816(new C0432(this, viewOnTouchListenerC1244, view, motionEvent));
        return false;
    }
}
