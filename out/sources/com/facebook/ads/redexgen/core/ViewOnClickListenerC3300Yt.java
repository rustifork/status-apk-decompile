package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3300Yt implements View.OnClickListener {
    public final /* synthetic */ C3302Yv A00;

    public ViewOnClickListenerC3300Yt(C3302Yv c3302Yv) {
        this.A00 = c3302Yv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A02.A9U();
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
