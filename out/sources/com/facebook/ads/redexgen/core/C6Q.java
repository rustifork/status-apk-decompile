package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6Q extends C3680fg {
    public InterfaceC3538dM A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A06(NativeAdLayout nativeAdLayout, C3537dL c3537dL, NativeAd nativeAd, C3197Ur c3197Ur) {
        C3351aK c3351aK = new C3351aK(c3537dL);
        MediaView mediaView = new MediaView(c3537dL);
        AdOptionsView adOptionsView = new AdOptionsView(c3537dL, nativeAd, nativeAdLayout);
        c3197Ur.A09(adOptionsView, 28);
        this.A00 = new EP(c3537dL, nativeAd, c3197Ur, C3080Qc.A0L(nativeAd.getInternalNativeAd()).A18(), c3351aK, mediaView, adOptionsView);
        XP.A0K(nativeAdLayout, c3197Ur.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c3351aK, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.R8, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
