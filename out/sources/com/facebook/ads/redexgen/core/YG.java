package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YG extends LinearLayout {
    public static final int A03 = (int) (AbstractC3240Wl.A02 * 10.0f);
    public static final int A04 = (int) (AbstractC3240Wl.A02 * 24.0f);
    public final ImageView A00;
    public final O2 A01;
    public final C3537dL A02;

    public YG(C3537dL c3537dL) {
        super(c3537dL);
        this.A02 = c3537dL;
        this.A01 = O3.A00(c3537dL.A02());
        this.A00 = new ImageView(c3537dL);
        A02();
    }

    private void A02() {
        A03(this.A00, XX.REDESIGN_INFO_ICON);
        setPadding(A03, A03 / 3, A03, A03 / 3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        addView(this.A00, layoutParams);
    }

    public static void A03(ImageView imageView, XX xx) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(XY.A01(xx));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(N9 n9, String str, C3180Ua c3180Ua, InterfaceC3268Xn interfaceC3268Xn) {
        setOnClickListener(new YF(this, c3180Ua, interfaceC3268Xn, str, n9));
    }

    public void setIconColors(int i) {
        this.A00.setColorFilter(i);
    }
}
