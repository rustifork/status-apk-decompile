package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3281Ya implements View.OnClickListener {
    public final /* synthetic */ C3283Yc A00;

    public ViewOnClickListenerC3281Ya(C3283Yc c3283Yc) {
        this.A00 = c3283Yc;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A04.AAg();
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
