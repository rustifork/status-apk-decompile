package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3248Wt implements SS {
    public static C3248Wt A07;
    public static byte[] A08;
    public LL A00;
    public SJ A01;
    public SR A02;
    public InterfaceC3136Sh A03;
    public TP A04;
    public InterfaceC3184Ue A05;
    public InterfaceC2707Bn A06;

    static {
        A07();
    }

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{Ascii.SI, Ascii.CR, Ascii.CR, Ascii.DC2, Ascii.CR, 17, Ascii.SO, 58, Ascii.CR, Ascii.US, 45, 45, 35, 41, 40, -38, Ascii.RS, Ascii.ESC, 46, Ascii.ESC, -38, 35, 40, 35, 46, 35, Ascii.ESC, 38, 35, 52, Ascii.US, Ascii.RS, Ascii.FS, Ascii.SI, Ascii.SUB, Ascii.EM, Ascii.FS, Ascii.RS, -3, Ascii.SI, Ascii.GS, Ascii.GS, 19, Ascii.EM, Ascii.CAN, -18, Ascii.VT, Ascii.RS, Ascii.VT, -13, Ascii.CAN, 19, Ascii.RS, 19, Ascii.VT, Ascii.SYN, 19, 36, Ascii.SI, Ascii.SO};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C3511cu c3511cu) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c3511cu);
        this.A06 = A05(c3511cu, this.A03, A03(c3511cu));
        A09(c3511cu, A00(c3511cu, this.A06));
        A0A(c3511cu, this.A06);
        A0B(c3511cu, this.A06);
        if (this.A06 != null) {
            this.A06.A6V();
        }
    }

    public static InterfaceC3113Rj A00(C3511cu c3511cu, InterfaceC2707Bn interfaceC2707Bn) {
        if (!U7.A1m(c3511cu) || interfaceC2707Bn == null) {
            return null;
        }
        return AbstractC3114Rk.A00().A00(interfaceC2707Bn);
    }

    public static InterfaceC3136Sh A01(C3511cu c3511cu) {
        return AbstractC3137Si.A00().A00(c3511cu, new YJ());
    }

    public static synchronized C3248Wt A02() {
        if (A07 == null) {
            A07 = new C3248Wt();
        }
        return A07;
    }

    public static InterfaceC3616ed A03(C3511cu c3511cu) {
        if (!U7.A1i(c3511cu)) {
            return null;
        }
        return C3634ev.A01(c3511cu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.SS
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC2707Bn A97() {
        return this.A06;
    }

    public static InterfaceC2707Bn A05(C3511cu c3511cu, InterfaceC3136Sh interfaceC3136Sh, InterfaceC3616ed interfaceC3616ed) {
        if (!U7.A2e(c3511cu) || interfaceC3616ed == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC3656fI.A00().A00(c3511cu, interfaceC3136Sh, interfaceC3616ed, VZ.A04(c3511cu), new X8(new VR(c3511cu, A06(0, 0, 9), null, V6.A08, 0, new VB(), X7.A01(U7.A0N(c3511cu)), null, null, new C3769hB()), c3511cu), C3654fG.A00().A00());
    }

    public static void A08() {
        VF.A05(A06(32, 28, 52), A06(8, 24, 68), A06(0, 8, 99));
    }

    public static void A09(C3511cu c3511cu, InterfaceC3113Rj interfaceC3113Rj) {
        if (!U7.A1m(c3511cu) || interfaceC3113Rj == null) {
            return;
        }
        AbstractC3111Rh.A00().A00(interfaceC3113Rj, c3511cu);
    }

    public static void A0A(C3511cu c3511cu, InterfaceC2707Bn interfaceC2707Bn) {
        if (!U7.A0m(c3511cu) || interfaceC2707Bn == null) {
            return;
        }
        new S4(c3511cu, interfaceC2707Bn, new S5(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C3511cu c3511cu, InterfaceC2707Bn interfaceC2707Bn) {
        if (interfaceC2707Bn == null) {
            return;
        }
        UB.A00(c3511cu, interfaceC2707Bn);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final US A6f(C3511cu c3511cu) {
        return VG.A01(c3511cu);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SR A6w(SQ sq) {
        if (this.A02 == null) {
            this.A02 = new XI(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SJ A78() {
        if (this.A01 == null) {
            this.A01 = new C3560di();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3136Sh A7d(SQ sq) {
        if (this.A03 == null) {
            this.A03 = A01(sq.A02());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3149Su A7f(SQ sq) {
        return new C3310Zd(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized ST A7p(final SQ sq) {
        return new YI(sq) { // from class: com.facebook.ads.redexgen.X.6K
            @Override // com.facebook.ads.redexgen.core.ST
            public final boolean A9e() {
                return CM.A09();
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ABq() {
                TK.A06(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACE() {
                TK.A07(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACe(C3511cu c3511cu) {
                AbstractC3013Nl.A01(c3511cu);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized LL A84(SQ sq) {
        if (!U7.A13(sq)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = LM.A00().A00(new YH(sq));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SV A8q(SQ sq) {
        return new XN(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final C3511cu A8r(Context context) {
        C3511cu sdkContext = SP.A00();
        if (sdkContext == null) {
            C3511cu sdkContext2 = new C3511cu(context, this);
            SP.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3184Ue A8s(C3511cu c3511cu) {
        if (this.A05 == null) {
            this.A05 = new VO(c3511cu);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized TP A8y() {
        if (this.A04 == null) {
            this.A04 = new TP();
            A08();
        }
        return this.A04;
    }
}
