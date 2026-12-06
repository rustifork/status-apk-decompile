package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3521d4 {
    public KE A00;
    public final C2988Ml A01;
    public final C2998Mw A02;
    public final N0 A03;
    public final N9 A04;
    public final C3537dL A05;
    public final C3180Ua A06;
    public static final int A09 = (int) (AbstractC3240Wl.A02 * 4.0f);
    public static final int A07 = (int) (AbstractC3240Wl.A02 * 72.0f);
    public static final int A08 = (int) (AbstractC3240Wl.A02 * 8.0f);

    public C3521d4(C3537dL c3537dL, US us, AbstractC3812hy abstractC3812hy) {
        this.A05 = c3537dL;
        this.A06 = new C3180Ua(abstractC3812hy.A25(), us);
        this.A01 = abstractC3812hy.A1z();
        this.A02 = abstractC3812hy.A20().A0I();
        this.A04 = abstractC3812hy.A23();
        this.A03 = abstractC3812hy.A20().A0K();
    }

    private View A00(KE ke) {
        C3357aQ c3357aQ = new C3357aQ(this.A05, this.A01.A01(), true, false, false);
        c3357aQ.A04(this.A02.A0F(), this.A02.A04(), null, false, true);
        c3357aQ.setAlignment(17);
        C3351aK c3351aK = new C3351aK(this.A05);
        XP.A0K(c3351aK, 0);
        c3351aK.setRadius(50);
        new KZ(c3351aK, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c3351aK, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c3357aQ, layoutParams);
        if (ke != null) {
            XP.A0H(ke);
            linearLayout.addView(ke, layoutParams);
            if (TextUtils.isEmpty(ke.getText())) {
                XP.A0F(ke);
            }
        }
        return linearLayout;
    }

    private C25846g A01() {
        C25846g c25846g = new C25846g(this.A05);
        c25846g.setLayoutManager(new C3717gI(this.A05, 0, false));
        c25846g.setAdapter(new C2771Eb(this.A05, this.A03.A02(), A09, this.A00));
        return c25846g;
    }

    private final EnumC3520d3 A02() {
        if (!this.A03.A02().isEmpty()) {
            return EnumC3520d3.A03;
        }
        return EnumC3520d3.A02;
    }

    public final Pair<EnumC3520d3, View> A03(KE ke) {
        View viewA01;
        this.A00 = ke;
        EnumC3520d3 enumC3520d3A02 = A02();
        switch (C3519d2.A00[enumC3520d3A02.ordinal()]) {
            case 1:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        AbstractC3182Uc.A04(viewA01, this.A06, UZ.A0S);
        return new Pair<>(enumC3520d3A02, viewA01);
    }
}
