package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC3541dP implements View.OnTouchListener {
    public final /* synthetic */ E1 A00;

    public ViewOnTouchListenerC3541dP(E1 e1) {
        this.A00 = e1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0C.A02(new DH(view, motionEvent));
        return false;
    }
}
