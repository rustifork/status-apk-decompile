package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class J3 implements InterfaceC3321Zo {
    public final /* synthetic */ C2891Is A00;

    public J3(C2891Is c2891Is) {
        this.A00 = c2891Is;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3321Zo
    public final void ADT(C3320Zn c3320Zn) {
        if (this.A00.A02 != null && c3320Zn.A00() != null) {
            this.A00.A02.setImageBitmap(c3320Zn.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
