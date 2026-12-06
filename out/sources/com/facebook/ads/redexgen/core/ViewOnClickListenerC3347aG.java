package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3347aG implements View.OnClickListener {
    public final /* synthetic */ C3349aI A00;

    public ViewOnClickListenerC3347aG(C3349aI c3349aI) {
        this.A00 = c3349aI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A05();
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
