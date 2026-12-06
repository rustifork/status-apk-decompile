package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FL extends FrameLayout implements InterfaceC3269Xo {
    public static byte[] A0B;
    public static final RelativeLayout.LayoutParams A0C;
    public R0 A00;
    public Intent A01;
    public Bundle A02;
    public InterfaceC3269Xo A03;
    public final AbstractC3812hy A04;
    public final AbstractC3812hy A05;
    public final R0 A06;
    public final C3537dL A07;
    public final US A08;
    public final XC A09;
    public final InterfaceC3268Xn A0A;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0B = new byte[]{117, 105, 100, 102, 96, 104, 96, 107, 113};
    }

    static {
        A0A();
        A0C = new RelativeLayout.LayoutParams(-1, -1);
    }

    public FL(C3537dL c3537dL, US us, AbstractC3812hy abstractC3812hy, AbstractC3812hy abstractC3812hy2, InterfaceC3268Xn interfaceC3268Xn, R0 r0) {
        super(c3537dL);
        this.A07 = c3537dL;
        this.A08 = us;
        this.A05 = abstractC3812hy;
        this.A04 = abstractC3812hy2;
        this.A0A = interfaceC3268Xn;
        this.A06 = r0;
        this.A09 = new XC(this);
        this.A09.A05(XB.A02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C2953Lc A05(C3516cz c3516cz, YY yy) {
        return new C2953Lc(this.A07, this.A08, this.A0A, this.A04, this.A04.A1A(), yy, true, c3516cz);
    }

    private C25173r A06() {
        if (this.A04.A20().A0H().A07() != null) {
            this.A05.A1M(this.A04.A20().A0H().A07().A0N());
            this.A05.A1N(this.A04.A20().A0H().A07().A0P());
        }
        LX lx = new LX();
        C3516cz c3516czA07 = A07(lx, this.A04);
        C25173r c25173r = new C25173r(this.A07, lx, this.A08, this.A05, new SF(this.A07), this.A0A);
        c25173r.setVideoLeadingPlayableAdListener(new FM(this, c3516czA07, lx));
        return c25173r;
    }

    private C3516cz A07(YY yy, AbstractC3812hy abstractC3812hy) {
        NB nbA07 = abstractC3812hy.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A08(0, 9, 37), yy.A8d());
        return new C3516cz(this.A07, abstractC3812hy, nbA07, this.A08, null, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A03 != null) {
            this.A03.onDestroy();
            if (this.A03 instanceof View) {
                ((View) this.A03).setVisibility(8);
                removeView((View) this.A03);
            }
        }
    }

    private final void A0B(Intent intent, Bundle bundle, R0 r0) {
        this.A03 = A06();
        this.A03.AAl(intent, bundle, r0);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        this.A01 = intent;
        this.A02 = bundle;
        this.A00 = r0;
        this.A0A.A3x(this, A0C);
        A0B(intent, bundle, r0);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AEV(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AF0(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void AIB(Bundle bundle) {
    }

    public InterfaceC3269Xo getContentView() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public String getCurrentClientToken() {
        return this.A05.A25();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3269Xo
    public final void onDestroy() {
    }

    public void setListener(InterfaceC3268Xn interfaceC3268Xn) {
    }
}
