package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3280Xz extends AdNativeComponentView {
    public static final int A01 = (int) (AbstractC3240Wl.A02 * 1.0f);
    public final ImageView A00;

    public C3280Xz(C3537dL c3537dL) {
        super(c3537dL);
        this.A00 = new YM(c3537dL);
        this.A00.setScaleType(ImageView.ScaleType.CENTER_CROP);
        EnumC3245Wq.A04(this.A00, EnumC3245Wq.A0B);
        addView(this.A00, new ViewGroup.LayoutParams(-1, -1));
        XP.A0K(this.A00, -2130706433);
        setPadding(A01, A01, A01, A01);
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.A00;
    }

    public ImageView getImageCardView() {
        return this.A00;
    }
}
