package com.facebook.ads.redexgen.core;

import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LV extends AbstractC3284Yd {
    public static String[] A03 = {"ps9u6Kn8p", "fRCCllxRFm9XYnsS5Nz0CDYYbd8rz98F", "veZY5LUK4HkumILqtvhVtf9OT9QK1Jmh", "8c6Edyt19YE2bwpDp37rWBgdyfN4I4si", "Dgwj6SSLqT", "biYcUlACC5CMDg3zbjwwDR7mq5XP76DA", "rp5V5gFYHfFnaijOqqdMDMWavMrEx7HP", "ycj43TNZcka4uMSCxDz6fuqQ2r9gi3g6"};
    public static final int A04 = (int) (AbstractC3240Wl.A02 * 8.0f);
    public final RelativeLayout A00;
    public final O2 A01;
    public final C3537dL A02;

    public LV(C3537dL c3537dL, US us, String str, N9 n9, InterfaceC3269Xo interfaceC3269Xo, InterfaceC3268Xn interfaceC3268Xn) {
        super(c3537dL, us, str, n9, interfaceC3269Xo, interfaceC3268Xn);
        this.A02 = c3537dL;
        this.A01 = O3.A00(c3537dL.A02());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        XP.A0K(this.A00, -1728053248);
        this.A00.setOnClickListener(new ViewOnClickListenerC3289Yi(this));
    }

    public static RelativeLayout.LayoutParams A00(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A01() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
        XP.A0T(this, transitionSet);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3284Yd
    public final void A0N() {
        O6 o6A0A = this.A01.A0A();
        C3299Ys c3299Ys = new C3299Ys(this.A02);
        c3299Ys.setInfo(XX.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c3299Ys.setOnClickListener(new ViewOnClickListenerC3290Yj(this));
        O6 o6A0B = this.A01.A0B();
        C3299Ys c3299Ys2 = new C3299Ys(this.A02);
        c3299Ys2.setInfo(XX.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c3299Ys2.setOnClickListener(new ViewOnClickListenerC3291Yk(this));
        C3299Ys c3299Ys3 = new C3299Ys(this.A02);
        c3299Ys3.setInfo(XX.AD_CHOICES_ICON, this.A01.A0M(), "");
        c3299Ys3.setOnClickListener(new ViewOnClickListenerC3292Yl(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04 * 2, A04, A04 * 2, A04);
        XP.A0K(linearLayout, -1);
        if (!o6A0A.A05().isEmpty()) {
            linearLayout.addView(c3299Ys, itemParams);
        }
        if (!o6A0B.A05().isEmpty()) {
            linearLayout.addView(c3299Ys2, itemParams);
        }
        linearLayout.addView(c3299Ys3, itemParams);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A00(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3284Yd
    public final void A0O() {
        XP.A0G(this);
        this.A00.removeAllViews();
        XP.A0H(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3284Yd
    public final void A0P(O6 o6, O4 o4) {
        String strA0E;
        int i;
        String strA01;
        if (o4 == O4.A05) {
            return;
        }
        boolean z = o4 == O4.A06;
        C3282Yb c3282Yb = new C3282Yb(this.A02, this.A0B);
        if (z) {
            O2 o2 = this.A01;
            if (A03[4].length() != 10) {
                throw new RuntimeException();
            }
            A03[6] = "KfE81dulHFmzGO7NxqDM7oaE1pV2dKkX";
            strA0E = o2.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        C3282Yb c3282YbA0E = c3282Yb.A0I(strA0E).A0H(this.A01.A0D()).A0F(o6.A04()).A0E(z ? XX.REPORT_AD : XX.HIDE_AD);
        if (z) {
            i = -552389;
        } else {
            i = -13272859;
        }
        C3282Yb c3282YbA0D = c3282YbA0E.A0D(i);
        if (this.A0A != null) {
            N9 n9 = this.A0A;
            if (A03[1].charAt(11) != 'X') {
                strA01 = n9.A01();
            } else {
                A03[0] = "vLdx3pZGf";
                strA01 = n9.A01();
            }
        } else {
            strA01 = "";
        }
        C3283Yc adHiddenView = c3282YbA0D.A0G(strA01).A0M();
        XP.A0K(adHiddenView, -1);
        XP.A0R(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A00(true));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3284Yd
    public final void A0Q(O6 o6, O4 o4) {
        String strA0H;
        boolean z = o4 == O4.A06;
        C3537dL c3537dL = this.A02;
        InterfaceC3286Yf interfaceC3286Yf = this.A0B;
        if (z) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C3302Yv c3302Yv = new C3302Yv(c3537dL, o6, interfaceC3286Yf, strA0H, z ? XX.REPORT_AD : XX.HIDE_AD);
        c3302Yv.setClickable(true);
        XP.A0K(c3302Yv, -1);
        c3302Yv.setPadding(A04 * 2, A04, A04 * 2, A04);
        A01();
        this.A00.removeAllViews();
        RelativeLayout relativeLayout = this.A00;
        String[] strArr = A03;
        if (strArr[3].charAt(9) == strArr[5].charAt(9)) {
            throw new RuntimeException();
        }
        A03[1] = "OoQvJ70CiRWXlhIiWSDPNsGTFrOY4nX1";
        relativeLayout.addView(c3302Yv, A00(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3284Yd
    public final boolean A0R() {
        return false;
    }
}
