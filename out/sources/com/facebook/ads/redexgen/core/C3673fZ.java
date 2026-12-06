package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3673fZ implements RQ {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ RS A01;
    public final /* synthetic */ C3080Qc A02;

    public C3673fZ(RS rs, ImageView imageView, C3080Qc c3080Qc) {
        this.A01 = rs;
        this.A00 = imageView;
        this.A02 = c3080Qc;
    }

    @Override // com.facebook.ads.redexgen.core.RQ
    public final void ADU(Drawable drawable) {
        C3080Qc.A0f(drawable, this.A00);
        this.A02.A1K(drawable);
    }
}
