package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Y0 implements Animation.AnimationListener {
    public final /* synthetic */ R0 A00;
    public final /* synthetic */ NI A01;
    public final /* synthetic */ NI A02;

    public Y0(NI ni, NI ni2, R0 r0) {
        this.A01 = ni;
        this.A02 = ni2;
        this.A00 = r0;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A04 = false;
        XP.A0F(this.A02);
        new Handler().postDelayed(new NL(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
