package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.ad.b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes9.dex */
public class d2 extends x1 {
    public d2(com.applovin.impl.sdk.ad.b bVar, Activity activity, com.applovin.impl.sdk.l lVar) {
        super(bVar, activity, lVar);
    }

    @Override // com.applovin.impl.x1
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g gVar) {
        super.a(gVar);
    }

    @Override // com.applovin.impl.x1
    public /* bridge */ /* synthetic */ void a(View view) {
        super.a(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(ImageView imageView, com.applovin.impl.adview.g gVar, a aVar, ProgressBar progressBar, k0 k0Var, View view, View view2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.k kVar, ImageView imageView2, ViewGroup viewGroup) {
        int i;
        FrameLayout.LayoutParams layoutParams;
        if (this.c.f0() == b.e.TOP) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 48);
        } else if (this.c.f0() == b.e.BOTTOM) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        } else if (this.c.f0() == b.e.LEFT) {
            layoutParams = new FrameLayout.LayoutParams(-2, -1, 3);
        } else {
            if (this.c.f0() == b.e.RIGHT) {
                i = 5;
                layoutParams = new FrameLayout.LayoutParams(-2, -1, 5);
            } else {
                i = 5;
                layoutParams = this.e;
            }
            appLovinAdView.setLayoutParams(this.e);
            this.d.addView(appLovinAdView);
            view2.setLayoutParams(this.e);
            this.d.addView(view2);
            view.setLayoutParams(layoutParams);
            this.d.addView(view);
            if (gVar != null) {
                if (this.c.w0()) {
                    i = 3;
                }
                a(this.c.n(), i | 48, gVar);
            }
            if (imageView != null) {
                int iDpToPx = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.f5121a.a(z4.g2)).intValue());
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDpToPx, iDpToPx, ((Integer) this.f5121a.a(z4.i2)).intValue());
                int iDpToPx2 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.f5121a.a(z4.h2)).intValue());
                layoutParams2.setMargins(iDpToPx2, iDpToPx2, iDpToPx2, iDpToPx2);
                this.d.addView(imageView, layoutParams2);
            }
            if (aVar != null) {
                this.d.addView(aVar, this.e);
            }
            if (k0Var != null) {
                int iDpToPx3 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.f5121a.a(z4.T1)).intValue());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iDpToPx3, iDpToPx3, ((Integer) this.f5121a.a(z4.S1)).intValue());
                int iDpToPx4 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.f5121a.a(z4.R1)).intValue());
                layoutParams3.setMargins(iDpToPx4, iDpToPx4, iDpToPx4, iDpToPx4);
                this.d.addView(k0Var, layoutParams3);
            }
            if (progressBar != null) {
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 20, 80);
                layoutParams4.setMargins(0, 0, 0, ((Integer) this.f5121a.a(z4.l2)).intValue());
                this.d.addView(progressBar, layoutParams4);
            }
            if (imageView2 != null) {
                r7 r7Var = (r7) this.c;
                if (r7Var.l1()) {
                    int iDpToPx5 = AppLovinSdkUtils.dpToPx(this.b, r7Var.f1().g());
                    int iDpToPx6 = AppLovinSdkUtils.dpToPx(this.b, r7Var.f1().d());
                    int iDpToPx7 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.f5121a.a(z4.a5)).intValue());
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iDpToPx5, iDpToPx6, 83);
                    layoutParams5.setMargins(iDpToPx7, iDpToPx7, iDpToPx7, iDpToPx7);
                    this.d.addView(imageView2, layoutParams5);
                }
            }
            if (kVar != null) {
                this.d.addView(kVar, this.e);
            }
            if (viewGroup == null) {
                viewGroup.addView(this.d);
                return;
            } else {
                this.b.setContentView(this.d);
                return;
            }
        }
        i = 5;
        appLovinAdView.setLayoutParams(this.e);
        this.d.addView(appLovinAdView);
        view2.setLayoutParams(this.e);
        this.d.addView(view2);
        view.setLayoutParams(layoutParams);
        this.d.addView(view);
        if (gVar != null) {
        }
        if (imageView != null) {
        }
        if (aVar != null) {
        }
        if (k0Var != null) {
        }
        if (progressBar != null) {
        }
        if (imageView2 != null) {
        }
        if (kVar != null) {
        }
        if (viewGroup == null) {
        }
    }

    public void a(com.applovin.impl.adview.g gVar, com.applovin.impl.adview.k kVar, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        if (((Boolean) this.f5121a.a(z4.W6)).booleanValue()) {
            s.b(this.d, view);
        } else {
            s.a(this.d, view);
        }
        if (gVar != null) {
            a(this.c.n(), (this.c.q0() ? 3 : 5) | 48, gVar);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, ((Boolean) this.f5121a.a(z4.s2)).booleanValue() ? 80 : 48);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.f5121a.a(z4.t2)).intValue());
            this.d.addView(progressBar, layoutParams);
        }
        if (kVar != null) {
            this.d.addView(kVar, this.e);
        }
    }
}
