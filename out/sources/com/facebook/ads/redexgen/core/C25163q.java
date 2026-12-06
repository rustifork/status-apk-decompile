package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.google.common.base.Ascii;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C25163q extends NI {
    public static byte[] A0F;
    public static String[] A0G = {"tW3Su6P8GZp1yTngpwFy2DF2GhDzXnf2", "3HQabaXZCQWVf5CedpF1izNpaoU6B", "XHPkWVuaRS230ZzCiYR7qtQACoZnYKM5", "gQNAwnCobdMDtnebLpL2jf4350QwOymE", "dRJ3n5TbirTJDeON6upQokchUTJmTtSu", "43KhzPf8qbqk0SZtfSmXLCVXJtKHuuuO", "kYCENHGiqRDWZvuV9M2TmYzxFqbu31T5", "7NDfQDtGKt0HcNI2moZZTs031QkqKmSX"};
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public int A00;
    public int A01;
    public LinearLayout A02;
    public AbstractC3812hy A03;
    public SF A04;
    public C24310h A05;
    public C3350aJ A06;
    public FH A07;
    public AbstractC3609eW A08;
    public C3610eX A09;
    public String A0A;
    public List<C3504cn> A0B;
    public boolean A0C;
    public final C3537dL A0D;
    public final XH A0E;

    public static String A0C(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0F = new byte[]{66, 71, 124, 71, 66, 87, 66, 124, 65, 86, 77, 71, 79, 70, Ascii.DC2, 5, Ascii.ETB, 1, Ascii.DC2, 4, 5, 4, 54, 9, 4, 5, Ascii.SI, 33, 4, 36, 1, Ascii.DC4, 1, 34, Ascii.NAK, Ascii.SO, 4, Ascii.FF, 5, 118, 110, 108, 117};
    }

    static {
        A0E();
        A0H = (int) (AbstractC3240Wl.A02 * 48.0f);
        A0I = (int) (AbstractC3240Wl.A02 * 8.0f);
        A0J = (int) (AbstractC3240Wl.A02 * 8.0f);
        A0L = (int) (AbstractC3240Wl.A02 * 56.0f);
        A0K = (int) (AbstractC3240Wl.A02 * 12.0f);
    }

    public C25163q(C3537dL c3537dL, US us, SF sf, InterfaceC3268Xn interfaceC3268Xn, AnonymousClass73 anonymousClass73) {
        super(c3537dL, us, interfaceC3268Xn, anonymousClass73);
        this.A0E = new XH();
        this.A0C = false;
        super.A07 = true;
        super.A06 = new C3534dI(c3537dL, new LX(), super.A0A.A1A(), interfaceC3268Xn);
        this.A04 = sf;
        this.A0D = c3537dL;
    }

    public C25163q(C3537dL c3537dL, US us, SF sf, InterfaceC3268Xn interfaceC3268Xn, AnonymousClass77 anonymousClass77) {
        super(c3537dL, us, interfaceC3268Xn, anonymousClass77);
        this.A0E = new XH();
        this.A0C = false;
        this.A04 = sf;
        this.A0D = c3537dL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ME A01(String str) {
        ME meA0E = ME.A09;
        if (this.A05 == null) {
            return meA0E;
        }
        C24310h c24310h = this.A05;
        C3717gI layoutManager = this.A05.getLayoutManager();
        String[] strArr = A0G;
        if (strArr[5].charAt(30) == strArr[6].charAt(30)) {
            throw new RuntimeException();
        }
        A0G[2] = "E32f1TaBN4dkj3FL0vDfikWnsbqL7SKY";
        C2791Ev c2791Ev = (C2791Ev) c24310h.A1G(layoutManager.A25());
        if (c2791Ev != null && c2791Ev.A0p() != null) {
            meA0E = c2791Ev.A0p().A0E(str);
            a5 ctaActionHelper = c2791Ev.A0p().getCtaActionHelper();
            if (A0G[2].charAt(16) != '1') {
                String[] strArr2 = A0G;
                strArr2[5] = "i7TFLIHedh0buU6tWLTqbZ60SXZT8zmg";
                strArr2[6] = "DCWE7AKb21kTTjPuFVubbU6pDlTglIBY";
                if (ctaActionHelper.A06() == null) {
                    c2791Ev.A0p().getCtaActionHelper().A07(new F2(this));
                }
            } else {
                String[] strArr3 = A0G;
                strArr3[7] = "dI26cUvsILIVYWhCptAOIe9hx0G02LwU";
                strArr3[0] = "KP2PoUq36ksxZ0HlOf60WIRRhVJwRZXP";
                if (ctaActionHelper.A06() == null) {
                }
            }
        }
        return meA0E;
    }

    private AbstractC3812hy A02(Intent intent) {
        if (super.A07) {
            return (AbstractC3812hy) intent.getSerializableExtra(A0C(14, 25, 103));
        }
        return (AbstractC3812hy) intent.getSerializableExtra(A0C(0, 14, 36));
    }

    private final void A0F() {
        if (this.A02 != null) {
            this.A02.removeAllViews();
            if (A0G[3].charAt(5) != 'n') {
                throw new RuntimeException();
            }
            A0G[4] = "3JPxSaqJUpKyt95G35P4gQJAerHutmpA";
            this.A02 = null;
        }
        if (this.A05 != null) {
            this.A05.removeAllViews();
            this.A05.A1S();
            this.A05 = null;
        }
        if (this.A06 != null) {
            this.A06.removeAllViews();
            this.A06 = null;
        }
    }

    private final void A0G(int i, Bundle bundle) {
        int extraSpacing;
        int i2;
        int height;
        this.A02 = new LinearLayout(getContext());
        if (i == 1) {
            this.A02.setGravity(17);
        } else {
            this.A02.setGravity(48);
        }
        this.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A02.setOrientation(1);
        int i3 = AbstractC3240Wl.A04.widthPixels;
        int i4 = AbstractC3240Wl.A04.heightPixels;
        if (i == 1) {
            extraSpacing = Math.min(i3 - (A0I * 4), i4 / 2);
            i2 = (i3 - extraSpacing) / 8;
            height = i2 * 4;
        } else {
            extraSpacing = i4 - ((A0L + A0H) + (A0I * 4));
            i2 = A0I;
            height = i2 * 2;
        }
        this.A08 = new F3(this);
        this.A09 = new C3610eX(this, 1, new WeakReference(this.A08), this.A0D);
        this.A09.A0W(this.A00);
        this.A09.A0X(this.A01);
        this.A05 = new C24310h(this.A0D);
        this.A05.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.A07 = new FH(this.A05, i, this.A0B, this.A09, bundle);
        int extraSpacing2 = i2;
        int childSpacing = extraSpacing;
        this.A05.setAdapter(new F4(this.A0D, this.A0B, this.A03, super.A0C, this.A04, this.A09, this.A0E, getAudienceNetworkListener(), this.A0A, childSpacing, extraSpacing2, height, i, this.A07, super.A0E));
        this.A05.A1h(this.A05.getOnScrollListener());
        if (i == 1) {
            A0I(this.A07);
        }
        this.A02.addView(this.A05);
        if (this.A06 != null) {
            this.A02.addView(this.A06);
        }
        if (U7.A1u(this.A0D)) {
            this.A0D.A0B().AK2(this.A05, super.A0A.A25(), false);
        }
        A0Y(this.A02, false, i);
    }

    private void A0H(AbstractC3812hy abstractC3812hy) {
        this.A03 = abstractC3812hy;
        this.A0A = this.A03.A25();
        this.A00 = this.A03.A0i();
        this.A01 = this.A03.A0j();
        List<C2991Mp> listA27 = this.A03.A27();
        List<AdInfo> adInfoList = new ArrayList<>(listA27.size());
        this.A0B = adInfoList;
        for (int i = 0; i < listA27.size(); i++) {
            C2991Mp c2991Mp = listA27.get(i);
            List<C3504cn> list = this.A0B;
            int i2 = listA27.size();
            list.add(new C3504cn(i, i2, c2991Mp));
        }
    }

    private void A0I(FH fh) {
        new C25856h().A0G(this.A05);
        fh.A0Y(new F1(this));
        this.A06 = new C3350aJ(this.A0D, super.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0J);
        layoutParams.setMargins(0, A0K, 0, 0);
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.NI
    public final void A0W() {
        ME meA01 = A01(A0C(39, 4, 2));
        if (super.A0A.A2D()) {
            return;
        }
        ME actionOutcome = ME.A09;
        if (meA01 != actionOutcome) {
            ME actionOutcome2 = ME.A06;
            if (meA01 != actionOutcome2) {
                A0f();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.NI
    public final boolean A0e() {
        return false;
    }

    public final void A0f() {
        if (super.A0E.getToolbarActionMode() == 8) {
            super.A0E.setToolbarActionMode(2);
        }
        super.A0A.A2B(false);
        super.A0A.A20().A0M(-1);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        AbstractC3812hy dataBundle = A02(intent);
        A0Z(r0);
        A0H(dataBundle);
        A0G(r0.A05().getResources().getConfiguration().orientation, bundle);
        r0.A0A(new F0(this, r0));
        AbstractC3812hy dataBundle2 = super.A0A;
        int unskippableSec = dataBundle2.A20().A0H().A04();
        if (super.A07) {
            AbstractC3812hy dataBundle3 = super.A0A;
            unskippableSec = dataBundle3.A20().A0H().A03();
        }
        if (unskippableSec > 0) {
            A0X(unskippableSec);
        }
        AbstractC3812hy dataBundle4 = super.A0A;
        if (dataBundle4.A20().A0H().A02() >= 0) {
            super.A0E.setToolbarActionMode(8);
        }
        AbstractC3812hy dataBundle5 = super.A0A;
        if (dataBundle5.A2K()) {
            super.A0E.setOnClickListener(new ViewOnClickListenerC3507cq(this));
        }
    }

    @Override // com.facebook.ads.redexgen.core.NI, com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AEV(boolean z) {
        super.AEV(z);
        if (this.A07 != null) {
            this.A07.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.core.NI, com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AF0(boolean z) {
        super.AF0(z);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AIB(Bundle bundle) {
        if (this.A07 != null) {
            this.A07.A0W(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.core.NI
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.NI, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle bundle = new Bundle();
        AIB(bundle);
        A0F();
        A0G(configuration.orientation, bundle);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.redexgen.core.NI, com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void onDestroy() {
        super.onDestroy();
        if (U7.A1u(this.A0D)) {
            this.A0D.A0B().AJj(this.A05);
        }
        if (!TextUtils.isEmpty(this.A0A)) {
            super.A0C.AAt(this.A0A, new C3322Zp().A03(this.A09).A02(this.A0E).A05());
        }
        A0F();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0E.A06(this.A0D, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
