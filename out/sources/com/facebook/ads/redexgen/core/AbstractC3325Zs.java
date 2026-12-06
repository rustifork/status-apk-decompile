package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3325Zs {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC3324Zr viewOnClickListenerC3324Zr = new ViewOnClickListenerC3324Zr(onClickListener);
            view.setOnClickListener(viewOnClickListenerC3324Zr);
            view.setOnTouchListener(new ViewOnTouchListenerC3323Zq(viewOnClickListenerC3324Zr));
        }
    }
}
