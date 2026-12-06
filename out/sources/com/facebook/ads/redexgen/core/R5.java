package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Build;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import com.moloco.sdk.BidRequest;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class R5 {
    public static byte[] A04;
    public static String[] A05 = {"MJXAzUwyiLvMzZCrP1QJf8uMs9b", "sHuNTXgsBnW3HGqskl7KH5QkikNWpABj", "q8u9vKEVkpk3dMxroB1EFzM5kwDKfJOq", "eyGwnlQBA4bCraIcft5FxvFgN7f8TC5N", "FmmRYKiwjJl3dX1FB2pV6kIWJpsNLC6h", "flBitaWG3wpDSjkerYNuTkR3r5UhRox3", "xkUQOvOGGj42jMnQjSDdoLzQvdQiYUba", "XqZ9VL6XKZ5Y"};
    public final Intent A00;
    public final R0 A01;
    public final C3537dL A02;
    public final US A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C2953Lc A06() {
        AnonymousClass77 anonymousClass77A02 = A02();
        if (anonymousClass77A02 == null) {
            return null;
        }
        LY ly = new LY();
        return new C2953Lc(this.A02, this.A03, new C3696fw(this.A01), anonymousClass77A02, null, ly, A0K(ly, anonymousClass77A02));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C2953Lc A07() {
        AnonymousClass73 anonymousClass73A03 = A03();
        if (anonymousClass73A03 == null) {
            return null;
        }
        LX lx = new LX();
        return new C2953Lc(this.A02, this.A03, new C6P(this.A01), anonymousClass73A03, anonymousClass73A03.A1A(), lx, A0K(lx, anonymousClass73A03));
    }

    public static String A0L(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A04 = new byte[]{99, 127, 4, 1, 58, 1, 4, 17, 4, 58, 7, Ascii.DLE, Ascii.VT, 1, 9, 0, 43, 41, 36, 36, 45, 58, Ascii.FS, 49, 56, 45, 119, 124, 117, 125, 122, 113, 112, 85, 112, 80, 117, 96, 117, 86, 97, 122, 112, 120, 113, 35, 44, 41, 49, 32, 55, 32, 33, Ascii.SUB, 38, 41, 44, 38, 46, Ascii.SUB, 33, 32, 41, 36, 60, Ascii.SUB, 40, 54, 124, 115, 102, 123, 100, 119, 83, 118, 86, 115, 102, 115, 80, 103, 124, 118, 126, 119, 106, 118, 123, 121, 127, 119, 127, 116, 110, 32, 55, 37, 51, 32, 54, 55, 54, 4, 59, 54, 55, Base64.padSymbol, 19, 54, Ascii.SYN, 51, 38, 51, Ascii.DLE, 39, 60, 54, 62, 55, Ascii.SYN, 9, 4, 5, Ascii.SI, 63, Ascii.DC4, 9, Ascii.CR, 5, 63, Ascii.DLE, Ascii.SI, Ascii.FF, Ascii.FF, 9, Ascii.SO, 7, 63, 9, Ascii.SO, Ascii.DC4, 5, Ascii.DC2, Ascii.SYN, 1, Ascii.FF};
    }

    static {
        A0M();
    }

    public R5(R0 r0, Intent intent, US us, C3537dL c3537dL) {
        this.A01 = r0;
        this.A00 = intent;
        this.A03 = us;
        this.A02 = c3537dL;
    }

    private AbstractC3812hy A00() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(68, 18, 41);
        if (i >= 33) {
            return (AbstractC3812hy) this.A00.getSerializableExtra(strA0L, AbstractC3812hy.class);
        }
        Intent intent = this.A00;
        String[] strArr = A05;
        if (strArr[6].charAt(13) != strArr[2].charAt(13)) {
            throw new RuntimeException();
        }
        A05[1] = "LmjecX6z1NXmevkMdudhCsYVgseeBlBL";
        return (AbstractC3812hy) intent.getSerializableExtra(strA0L);
    }

    private C3810hw A01() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(26, 19, 47);
        if (i >= 33) {
            return (C3810hw) this.A00.getSerializableExtra(strA0L, C3810hw.class);
        }
        return (C3810hw) this.A00.getSerializableExtra(strA0L);
    }

    private AnonymousClass77 A02() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(2, 14, 94);
        if (i >= 33) {
            return (AnonymousClass77) this.A00.getSerializableExtra(strA0L, AnonymousClass77.class);
        }
        return (AnonymousClass77) this.A00.getSerializableExtra(strA0L);
    }

    private AnonymousClass73 A03() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(95, 25, 105);
        if (i >= 33) {
            return (AnonymousClass73) this.A00.getSerializableExtra(strA0L, AnonymousClass73.class);
        }
        return (AnonymousClass73) this.A00.getSerializableExtra(strA0L);
    }

    private InterfaceC3269Xo A05() {
        if (U7.A2o(this.A02)) {
            String stringExtra = this.A00.getStringExtra(A0L(45, 23, 126));
            R0 r0 = this.A01;
            C3537dL c3537dL = this.A02;
            US us = this.A03;
            C3696fw c3696fw = new C3696fw(this.A01);
            Intent intent = this.A00;
            String clickDelayMs = A0L(16, 10, BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE);
            String stringExtra2 = intent.getStringExtra(clickDelayMs);
            if (stringExtra == null) {
                stringExtra = A0L(0, 2, 117);
            }
            int i = Integer.parseInt(stringExtra);
            if (A05[5].charAt(3) != 'i') {
                throw new RuntimeException();
            }
            A05[4] = "YY09SF1W0j6b6KfCSgRusx8TJPca7HgC";
            return new C6H(r0, c3537dL, us, c3696fw, stringExtra2, i);
        }
        return new OD(this.A01, this.A02, this.A03, new C3696fw(this.A01));
    }

    private final C2952Lb A08() {
        return new C2952Lb(this.A02, this.A01);
    }

    private LZ A09(RelativeLayout relativeLayout) {
        LZ lz = new LZ(this.A02, new C3695fv(this), this.A03, new C3696fw(this.A01));
        lz.A05(relativeLayout);
        lz.A04(this.A00.getIntExtra(A0L(120, 27, 91), 200));
        XP.A0K(relativeLayout, ViewCompat.MEASURED_STATE_MASK);
        return lz;
    }

    private C5K A0A() {
        AnonymousClass77 anonymousClass77A02 = A02();
        if (anonymousClass77A02 == null) {
            return null;
        }
        return new C5K(this.A02, this.A03, new C3696fw(this.A01), anonymousClass77A02, new LY(), 1);
    }

    private C5K A0B() {
        AnonymousClass73 anonymousClass73A03 = A03();
        if (anonymousClass73A03 == null) {
            return null;
        }
        return new C5K(this.A02, this.A03, new C3696fw(this.A01), anonymousClass73A03, new LX(), 0);
    }

    private IG A0C() {
        C3448bt c3448btA02;
        AbstractC3812hy abstractC3812hyA00 = A00();
        if (abstractC3812hyA00 == null || (c3448btA02 = AbstractC3449bu.A02(abstractC3812hyA00.A17())) == null) {
            return null;
        }
        return new IG(this.A02, new C3696fw(this.A01), c3448btA02, abstractC3812hyA00.A25());
    }

    private C2820Fy A0D(EnumC3207Vb enumC3207Vb) {
        YY lx;
        InterfaceC3268Xn c6p;
        C3810hw c3810hwA01 = A01();
        if (c3810hwA01 == null) {
            return null;
        }
        if (enumC3207Vb == EnumC3207Vb.A04) {
            lx = new LY();
            c6p = new C3696fw(this.A01);
        } else {
            lx = new LX();
            c6p = new C6P(this.A01);
        }
        return new C2820Fy(this.A02, lx, this.A03, c3810hwA01, new SF(this.A02), c6p);
    }

    private C4H A0E() {
        AnonymousClass77 anonymousClass77A02 = A02();
        if (anonymousClass77A02 != null) {
            return new C4H(this.A02, new LY(), this.A03, anonymousClass77A02, new SF(this.A02), new C3696fw(this.A01));
        }
        if (A05[1].charAt(5) != 'X') {
            throw new RuntimeException();
        }
        A05[3] = "TvLwsmu9uaa0faVP4fF8b7PGg31O8U7I";
        return null;
    }

    private C25173r A0F() {
        AnonymousClass77 anonymousClass77A02 = A02();
        if (anonymousClass77A02 == null) {
            return null;
        }
        return new C25173r(this.A02, new LY(), this.A03, anonymousClass77A02, new SF(this.A02), new C3696fw(this.A01));
    }

    private C25173r A0G() {
        AnonymousClass73 anonymousClass73A03 = A03();
        if (anonymousClass73A03 == null) {
            return null;
        }
        return new C25173r(this.A02, new LX(), this.A03, anonymousClass73A03, new SF(this.A02), new C6P(this.A01));
    }

    private FL A0H() {
        AnonymousClass73 anonymousClass73A03;
        AnonymousClass73 anonymousClass73A032 = A03();
        if (anonymousClass73A032 == null || (anonymousClass73A03 = A03()) == null) {
            return null;
        }
        return new FL(this.A02, this.A03, anonymousClass73A032, anonymousClass73A03, new C6P(this.A01), this.A01);
    }

    private C25163q A0I() {
        AnonymousClass77 dataBundle = A02();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A1G(this.A01.A08());
        return new C25163q(this.A02, this.A03, new SF(this.A02), new C3696fw(this.A01), dataBundle);
    }

    private C25163q A0J() {
        AnonymousClass73 dataBundle = A03();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A1G(this.A01.A08());
        return new C25163q(this.A02, this.A03, new SF(this.A02), new C3696fw(this.A01), dataBundle);
    }

    private C3516cz A0K(YY yy, AbstractC3812hy abstractC3812hy) {
        NB nbA07 = abstractC3812hy.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A0L(86, 9, 33), yy.A8d());
        return new C3516cz(this.A02, abstractC3812hy, nbA07, this.A03, null, map);
    }

    public final InterfaceC3269Xo A0N(EnumC3207Vb enumC3207Vb, RelativeLayout relativeLayout) {
        if (enumC3207Vb == null) {
            return null;
        }
        switch (R4.A00[enumC3207Vb.ordinal()]) {
            case 1:
                if (relativeLayout != null) {
                    return A09(relativeLayout);
                }
                return null;
            case 2:
                return A0J();
            case 3:
                return A0G();
            case 4:
                return A07();
            case 5:
                return A05();
            case 6:
                C25173r c25173rA0F = A0F();
                if (A05[4].charAt(13) != '3') {
                    A05[1] = "IIJ0HXviRARge0yizoGTY0JUA2Nzjczv";
                    return c25173rA0F;
                }
                String[] strArr = A05;
                strArr[6] = "UHMFNKnwuKHYyMbevaCPtufG1H9dhH1t";
                strArr[2] = "s6UgSHR7PtydXMVItCKPjBxPhDp7nABU";
                return c25173rA0F;
            case 7:
                return A0E();
            case 8:
                return A0I();
            case 9:
                return A06();
            case 10:
                return A0C();
            case 11:
                C5K c5kA0A = A0A();
                if (A05[5].charAt(3) != 'i') {
                    throw new RuntimeException();
                }
                A05[3] = "7AQwH6OZkLua7JLoKEhUfmskdEmJStMK";
                return c5kA0A;
            case 12:
                return A0B();
            case 13:
            case 14:
                return A0D(enumC3207Vb);
            case 15:
                return A08();
            case 16:
                return A0H();
            default:
                return null;
        }
    }
}
