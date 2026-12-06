package com.facebook.ads.redexgen.core;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3412bJ extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final KE A02;
    public static final int A05 = (int) (AbstractC3240Wl.A02 * 36.0f);
    public static final int A06 = (int) (AbstractC3240Wl.A02 * 36.0f);
    public static final int A03 = (int) (AbstractC3240Wl.A02 * 23.0f);
    public static final int A04 = (int) (AbstractC3240Wl.A02 * 3.0f);
    public static final int A07 = (int) (AbstractC3240Wl.A02 * 4.0f);

    public C3412bJ(C3537dL c3537dL, KE ke, AbstractC3812hy abstractC3812hy, US us, InterfaceC3268Xn interfaceC3268Xn, C3610eX c3610eX, XH xh, C3000My c3000My, InterfaceC3337a4 interfaceC3337a4) {
        super(c3537dL);
        this.A00 = c3000My.A09(true);
        this.A01 = new RelativeLayout(c3537dL);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c3537dL, abstractC3812hy.A20().A0J().A04());
        if (ke == null) {
            this.A02 = new KE(c3537dL, abstractC3812hy.A0r(), (C3000My) null, us, interfaceC3268Xn, c3610eX, xh, abstractC3812hy.A21());
        } else {
            this.A02 = ke;
        }
        A03();
        this.A02.setCta(abstractC3812hy.A20().A0J(), abstractC3812hy.A25(), new HashMap(), interfaceC3337a4);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C3537dL c3537dL, View view) {
        ImageView imageView = new ImageView(c3537dL);
        imageView.setImageBitmap(XY.A01(XX.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C3537dL c3537dL, String str) {
        Button button = new Button(c3537dL);
        XP.A0I(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        XP.A0M(button, this.A00, A07);
        button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c3537dL, button);
    }

    public final ME A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC3812hy abstractC3812hy, AbstractC3267Xm abstractC3267Xm) {
        this.A02.A0F(abstractC3812hy, abstractC3267Xm);
    }

    public void setCta(C3001Mz c3001Mz, String str, HashMap<String, String> extras, InterfaceC3337a4 interfaceC3337a4) {
        this.A02.setCta(c3001Mz, str, extras, interfaceC3337a4);
    }
}
