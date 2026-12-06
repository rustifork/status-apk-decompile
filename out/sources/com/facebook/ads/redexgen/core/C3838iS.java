package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3838iS implements MP, NG {
    public static byte[] A0B;
    public static String[] A0C = {"Tri2", "1D6RXHNY", "CY2J", "FG3HLf7FRck3Q4", "aTw9XxKg19aD2PWH35UjlgQd", "aN0Sboz7ddtAAnQUWG6qQ4oJRDDzSUBt", "pWs", "z"};
    public long A00;
    public RewardData A01;
    public InterfaceC2977Ma A02;
    public C2978Mb A03;
    public NH A04;
    public C3537dL A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A = UUID.randomUUID().toString();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0B = new byte[]{-37, -7, 6, -65, Ascii.FF, -72, Ascii.VT, Ascii.FF, -7, 10, Ascii.FF, -72, -39, Ascii.CR, -4, 1, -3, 6, -5, -3, -26, -3, Ascii.FF, Ascii.SI, 7, 10, 3, -39, -5, Ascii.FF, 1, Ascii.SO, 1, Ascii.FF, 17, -58, -72, -27, -7, 3, -3, -72, Ascii.VT, Ascii.CR, 10, -3, -72, Ascii.FF, 0, -7, Ascii.FF, -72, 1, Ascii.FF, -65, Ascii.VT, -72, 1, 6, -72, 17, 7, Ascii.CR, 10, -72, -39, 6, -4, 10, 7, 1, -4, -27, -7, 6, 1, -2, -3, Ascii.VT, Ascii.FF, -58, Ascii.DLE, 5, 4, -72, -2, 1, 4, -3, -58, -16, -20, -21, Ascii.US, Ascii.SO, 19, Ascii.SI, Ascii.CAN, Ascii.CR, Ascii.SI, -8, Ascii.SI, Ascii.RS, 33, Ascii.EM, Ascii.FS, Ascii.NAK, -55, -48, -35, -50, -48, -46, -29, -40, -27, -40, -29, -24, -1, -9, -10, -5, -13, 6, -5, 1, 0, -42, -13, 6, -13, Ascii.DLE, Ascii.FF, 1, 3, 5, Ascii.CR, 5, Ascii.SO, Ascii.DC4, -23, 4, -55, -53, -66, -67, -66, -65, -62, -57, -66, -67, -88, -53, -62, -66, -57, -51, -70, -51, -62, -56, -57, -92, -66, -46, -7, -20, -8, -4, -20, -6, -5, -37, -16, -12, -20, -6, -13, -18, -10, -6, -22, -50, -23, 34, Ascii.NAK, 17, 35, 0, 37, Ascii.FS, 17, Ascii.FF, -2, 3, -7, 4, Ascii.FF};
    }

    static {
        A05();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(194, 6, 65));
        int rotation = windowManager.getDefaultDisplay().getRotation();
        EnumC3326Zt enumC3326ZtA02 = A02();
        if (enumC3326ZtA02 == EnumC3326Zt.A05) {
            String[] strArr = A0C;
            String str = strArr[4];
            String str2 = strArr[7];
            int rotation2 = str.length();
            if (rotation2 != str2.length()) {
                String[] strArr2 = A0C;
                strArr2[6] = "b7o";
                strArr2[3] = "Q7inAkPu5HYVeU";
                return -1;
            }
        } else if (enumC3326ZtA02 == EnumC3326Zt.A03) {
            switch (rotation) {
                case 2:
                case 3:
                    int rotation3 = A0C[1].length();
                    if (rotation3 != 29) {
                        String[] strArr3 = A0C;
                        strArr3[6] = "bcp";
                        strArr3[3] = "BEZRNTMscmchpM";
                        return 8;
                    }
                    break;
                default:
                    return 0;
            }
        } else {
            switch (rotation) {
                case 2:
                    return 9;
                default:
                    String[] strArr4 = A0C;
                    String str3 = strArr4[4];
                    String str4 = strArr4[7];
                    int rotation4 = str3.length();
                    if (rotation4 == str4.length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr5 = A0C;
                    strArr5[0] = "VdY7";
                    strArr5[2] = "KFhl";
                    return 1;
            }
        }
        throw new RuntimeException();
    }

    private final EnumC3207Vb A01() {
        return this.A04.A0E();
    }

    private EnumC3326Zt A02() {
        return this.A04.A0F();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent intent) {
        this.A04.A0I(intent, this.A01, C3534dI.A03(this.A01, this.A0A, this.A06));
    }

    private final void A07(C3537dL c3537dL, InterfaceC2977Ma interfaceC2977Ma, NU nu, EnumSet<CacheFlag> cacheFlags, String str) {
        NH nh = new NH(c3537dL, nu, this, str);
        AbstractC2990Mo abstractC2990MoA0D = nh.A0D();
        if (U7.A0v(c3537dL) && (abstractC2990MoA0D instanceof AbstractC3812hy) && ML.A06(this.A05, ML.A01(c3537dL, nu.A03(), ((AbstractC3812hy) abstractC2990MoA0D).A25()), c3537dL.A0A())) {
            this.A05.A0F().A4u();
            this.A02.ADc(this, AdError.NO_FILL);
        } else {
            this.A04 = nh;
            A08(nh.A0E());
            nh.A0J(c3537dL, cacheFlags);
        }
    }

    private void A08(EnumC3207Vb enumC3207Vb) {
        if (enumC3207Vb.equals(EnumC3207Vb.A04)) {
            this.A05.A0F().AJ9(LT.A05);
            return;
        }
        if (enumC3207Vb.equals(EnumC3207Vb.A0A)) {
            this.A05.A0F().AJ9(LT.A04);
            return;
        }
        if (enumC3207Vb.equals(EnumC3207Vb.A0B)) {
            this.A05.A0F().AJ9(LT.A0B);
            return;
        }
        if (enumC3207Vb.equals(EnumC3207Vb.A0D)) {
            this.A05.A0F().AJ9(LT.A0D);
            return;
        }
        if (enumC3207Vb.equals(EnumC3207Vb.A0C)) {
            this.A05.A0F().AJ9(LT.A0C);
            return;
        }
        if (!enumC3207Vb.equals(EnumC3207Vb.A06)) {
            return;
        }
        if (this.A04.A0K()) {
            this.A05.A0F().AJ9(LT.A08);
            return;
        }
        if ((A09() instanceof AbstractC3812hy) && this.A04.A0L((AbstractC3812hy) A09())) {
            LH lhA0F = this.A05.A0F();
            if (A0C[1].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[6] = "5zP";
            strArr[3] = "kcwn0HZtMTZNOx";
            lhA0F.AJ9(LT.A0A);
            return;
        }
        this.A05.A0F().AJ9(LT.A09);
    }

    public final AbstractC2990Mo A09() {
        return this.A04.A0D();
    }

    public final void A0A(C3537dL c3537dL, InterfaceC2977Ma interfaceC2977Ma, NU nu, EnumSet<CacheFlag> enumSet, String str, String str2, RewardData rewardData) {
        this.A05 = c3537dL;
        this.A02 = interfaceC2977Ma;
        this.A08 = nu.A02();
        this.A06 = this.A08 != null ? this.A08.split(A03(107, 1, 22))[0] : A03(0, 0, 85);
        this.A00 = nu.A00();
        this.A07 = str2;
        this.A01 = rewardData;
        A07(c3537dL, interfaceC2977Ma, nu, enumSet, str);
    }

    public final boolean A0B() {
        if (!this.A09) {
            if (this.A02 != null) {
                this.A02.ADc(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            }
            return false;
        }
        AdActivityIntent adActivityIntentA05 = WB.A05(this.A05);
        adActivityIntentA05.putExtra(A03(143, 24, 5), A00());
        adActivityIntentA05.putExtra(A03(178, 8, 49), this.A0A);
        adActivityIntentA05.putExtra(A03(132, 11, 76), this.A08);
        adActivityIntentA05.putExtra(A03(167, 11, 51), this.A00);
        EnumC3207Vb enumC3207VbA01 = A01();
        A08(enumC3207VbA01);
        adActivityIntentA05.putExtra(A03(186, 8, 88), enumC3207VbA01);
        if (this.A07 != null) {
            adActivityIntentA05.putExtra(A03(119, 13, 62), this.A07);
        }
        A06(adActivityIntentA05);
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            String[] strArr = A0C;
            if (strArr[4].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "Sc68";
            strArr2[2] = "wieN";
            adActivityIntentA05.addFlags(268435456);
        }
        try {
            ActivityUtils.A03(this.A05);
            if (ProcessUtils.isRemoteRenderingProcess()) {
                if (!WB.A0I(this.A05, adActivityIntentA05)) {
                    this.A05.A0F().AHS();
                    if (this.A02 != null) {
                        this.A02.ADc(this, AdError.AD_PRESENTATION_ERROR);
                    }
                    return false;
                }
                return true;
            }
            WB.A0B(this.A05, adActivityIntentA05);
            return true;
        } catch (W9 e) {
            Throwable cause = e.getCause();
            W9 cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            this.A05.A08().AAy(A03(108, 11, 27), AbstractC3150Sv.A0D, new C3151Sw(cause2));
            Log.e(A03(90, 17, 86), A03(0, 90, 68), cause2);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.MP
    public final String A7G() {
        return this.A04.A0G();
    }

    @Override // com.facebook.ads.redexgen.core.MP
    public final AdPlacementType A8c() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.core.NG
    public final void ACF(AdError adError) {
        if (this.A02 != null) {
            this.A02.ADc(this, adError);
        }
    }

    @Override // com.facebook.ads.redexgen.core.NG
    public final void ACG() {
        A04();
        this.A02.ADb(this);
    }

    @Override // com.facebook.ads.redexgen.core.NG
    public final void AGo() {
        this.A03 = new C2978Mb(this.A05, this.A0A, this, this.A02);
        this.A03.A02();
    }

    @Override // com.facebook.ads.redexgen.core.MP
    public final boolean AJa() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.NG
    public final void AJm() {
        if (this.A03 != null) {
            C2978Mb c2978Mb = this.A03;
            String[] strArr = A0C;
            if (strArr[0].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "DiF0";
            strArr2[2] = "lQT3";
            c2978Mb.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.core.MP
    public final void onDestroy() {
        if (this.A04 != null) {
            this.A04.A0H();
        }
    }
}
