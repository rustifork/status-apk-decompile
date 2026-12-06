package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NH {
    public static byte[] A05;
    public static String[] A06 = {"SwW", "nKJOmWTx3LjNZvOp7YbBROgXIyGkfXUh", "cNvS8LZQYgXEdOP85dYAvAy4C3J", "ICxq6EmLG0dgZi7UJ5PBV2wBsvrmCfpb", "tKedy3gZYTLe", "bmz0vq", "hvIAQTYE0cdtFIL2", "tj9oqRvQS19ndgZTuA"};
    public SF A00;
    public EnumC3326Zt A01 = EnumC3326Zt.A05;
    public ArrayList<C3448bt> A02 = new ArrayList<>();
    public final AbstractC2990Mo A03;
    public final NG A04;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-35, Ascii.ETB, 35, Ascii.FS, Ascii.ESC, -66, -29, -23, -38, -25, -29, -42, -31, -107, -70, -25, -25, -28, -25, -107, -89, -91, -91, -85, -107, -20, -34, -23, -35, -28, -22, -23, -107, -42, -107, -21, -42, -31, -34, -39, -107, -74, -39, -66, -29, -37, -28, -93, Ascii.NAK, Ascii.CAN, 19, Ascii.CAN, Ascii.NAK, 40, Ascii.NAK, 19, Ascii.SYN, 41, 34, Ascii.CAN, 32, Ascii.EM, -29, -14, -21, -36, -31, -38, -30, -25, -40, -23, -38, -21, -38, -26, -20, Ascii.DC2, Ascii.ETB, Ascii.DLE, Ascii.CAN, Ascii.GS, Ascii.DC4, 19, -16, 19, -13, Ascii.DLE, 35, Ascii.DLE, -15, 36, Ascii.GS, 19, Ascii.ESC, Ascii.DC4, 63, 68, 74, 59, 72, 73, 74, 63, 74, 63, 55, 66};
    }

    static {
        A06();
    }

    public NH(C3537dL c3537dL, NU nu, NG ng, String str) {
        JSONObject dataObject = nu.A03();
        this.A03 = A01(c3537dL, nu, str, dataObject);
        this.A04 = ng;
    }

    private AdError A00(C3537dL c3537dL, AbstractC3812hy abstractC3812hy) {
        if (abstractC3812hy == null || abstractC3812hy.A27().isEmpty()) {
            c3537dL.A08().AAy(A04(62, 3, 33), AbstractC3150Sv.A0Z, new C3151Sw(A04(5, 43, 20)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static AbstractC2990Mo A01(C3537dL c3537dL, NU nu, String str, JSONObject jSONObject) {
        AbstractC2990Mo abstractC2990MoA00 = null;
        if (jSONObject.has(A04(65, 12, 24))) {
            try {
                abstractC2990MoA00 = C3810hw.A01(jSONObject, c3537dL, true);
                abstractC2990MoA00.A1L(true);
                abstractC2990MoA00.A1I(A04(96, 12, 117));
            } catch (JSONException unused) {
            }
        }
        if (abstractC2990MoA00 == null) {
            abstractC2990MoA00 = AnonymousClass77.A00(jSONObject, c3537dL);
        }
        abstractC2990MoA00.A1H(str);
        TF tfA01 = nu.A01();
        if (tfA01 != null) {
            abstractC2990MoA00.A1D(tfA01.A06());
        }
        return abstractC2990MoA00;
    }

    private SF A03(C3537dL c3537dL) {
        return this.A00 != null ? this.A00 : new SF(c3537dL);
    }

    private void A08(C3537dL c3537dL, AnonymousClass77 anonymousClass77) {
        NB playableData = anonymousClass77.A20().A0H().A07();
        A0B(playableData != null ? playableData.A0B() : EnumC3326Zt.A05);
        C3794hb c3794hb = new C3794hb(this);
        SF sf = new SF(c3537dL);
        boolean z = U7.A2A(c3537dL) && C3109Rf.A0A(anonymousClass77.A1C());
        if (z) {
            C3109Rf unifiedAssetsLoader = new C3109Rf(sf, anonymousClass77.A1C(), anonymousClass77.A0v(), anonymousClass77.A17(), z, new C3793ha(this));
            sf.A0e(new C3180Ua(anonymousClass77.A25(), c3537dL.A0A()));
            unifiedAssetsLoader.A0B();
            return;
        }
        NR.A02(c3537dL, anonymousClass77, true, c3794hb);
    }

    private void A09(C3537dL c3537dL, EnumSet<CacheFlag> enumSet, AbstractC3812hy abstractC3812hy, int i, NG ng) {
        boolean zA1Y = abstractC3812hy.A1Y();
        SF sfA03 = A03(c3537dL);
        sfA03.A0e(new C3180Ua(abstractC3812hy.A25(), c3537dL.A0A()));
        boolean z = U7.A2A(c3537dL) && C3109Rf.A0A(abstractC3812hy.A1C());
        if (z) {
            new C3109Rf(sfA03, abstractC3812hy.A1C(), abstractC3812hy.A0v(), abstractC3812hy.A17(), z, new C3799hi(this, c3537dL, zA1Y, abstractC3812hy, ng)).A0B();
            return;
        }
        String strA04 = A04(96, 12, 117);
        if (zA1Y) {
            SB sb = new SB(abstractC3812hy.A0s(), abstractC3812hy.A17(), strA04);
            sb.A04 = true;
            sb.A03 = A04(0, 5, 78);
            sfA03.A0Y(sb);
        }
        sfA03.A0d(new SD(abstractC3812hy.A23().A01(), C3503cm.A04, C3503cm.A04, abstractC3812hy.A17(), A04(96, 12, 117)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i2 = 0;
        boolean zA2s = U7.A2s(c3537dL, C3592eF.A03());
        for (C2991Mp adInfo : abstractC3812hy.A27()) {
            SD sd = new SD(adInfo.A0H().A08(), NN.A00(adInfo.A0H()), NN.A01(adInfo.A0H()), abstractC3812hy.A17(), A04(96, 12, 117));
            if (i2 == 0) {
                sfA03.A0c(sd);
            } else {
                sfA03.A0d(sd);
            }
            Iterator<String> it = adInfo.A0K().A02().iterator();
            while (it.hasNext()) {
                sfA03.A0d(new SD(it.next(), -1, -1, abstractC3812hy.A17(), A04(96, 12, 117)));
            }
            if (zContains && !TextUtils.isEmpty(adInfo.A0H().A09())) {
                SB sb2 = new SB(adInfo.A0H().A09(), abstractC3812hy.A17(), A04(96, 12, 117), adInfo.A0H().A06());
                sb2.A04 = false;
                if (i2 == 0) {
                    if (zA1Y && !zA2s) {
                        sfA03.A0Y(sb2);
                    } else {
                        sfA03.A0b(sb2);
                    }
                } else if (zA1Y && !zA2s) {
                    sfA03.A0Z(sb2);
                } else {
                    sfA03.A0a(sb2);
                }
            }
            i2++;
        }
        sfA03.A0X(new C3797hg(this, c3537dL, zA1Y, abstractC3812hy, ng), new S8(abstractC3812hy.A17(), strA04, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C3537dL c3537dL, EnumSet<CacheFlag> enumSet, C3810hw c3810hw, AbstractC3812hy abstractC3812hy, int i, NG ng) {
        A09(c3537dL, enumSet, abstractC3812hy, i, new C3801hk(this, c3537dL, abstractC3812hy, c3810hw, i, ng, enumSet));
    }

    private void A0B(EnumC3326Zt enumC3326Zt) {
        this.A01 = enumC3326Zt;
    }

    private boolean A0C(C3537dL c3537dL, AbstractC3812hy abstractC3812hy) {
        AdError adErrorA00 = A00(c3537dL, abstractC3812hy);
        if (adErrorA00 != null) {
            this.A04.ACF(adErrorA00);
            return true;
        }
        return false;
    }

    public final AbstractC2990Mo A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC3207Vb.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC3207Vb.A0B;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC3207Vb A0E() {
        if (this.A03.A1T()) {
            return EnumC3207Vb.A04;
        }
        AbstractC3812hy abstractC3812hy = (AbstractC3812hy) this.A03;
        if (abstractC3812hy.A1Y()) {
            return EnumC3207Vb.A06;
        }
        if (abstractC3812hy.A27().size() > 1) {
            return EnumC3207Vb.A0A;
        }
        NB nbA07 = abstractC3812hy.A20().A0H().A07();
        if (A06[4].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "HO5lN2vl3hawZ3xdOTbB4PXxItmZOFKM";
        strArr[3] = "QabHGQsenJFHZf5mHftqzVXi6FXcwsQx";
        if (nbA07 != null) {
            return EnumC3207Vb.A0C;
        }
        boolean zA0L = A0L(abstractC3812hy);
        if (A06[0].length() != 2) {
            String[] strArr2 = A06;
            strArr2[1] = "iV2CDA2M2IfUZLXvhnmiNr1pV0Sur2CQ";
            strArr2[3] = "GDT4frbvCKvkZrCQcOaJTMqN9T6RIdn0";
        }
    }

    public final EnumC3326Zt A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A1T()) {
            return ((C3810hw) this.A03).A20();
        }
        return ((AbstractC3812hy) this.A03).A25();
    }

    public final void A0H() {
        this.A04.AJm();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        this.A03.A1F(rewardData);
        this.A03.A1J(str);
        if (A0D().A1T()) {
            intent.putExtra(A04(77, 19, 78), this.A03);
        }
        intent.putExtra(A04(48, 14, 83), this.A03);
    }

    public final void A0J(C3537dL c3537dL, EnumSet<CacheFlag> enumSet) {
        if (A0E() == EnumC3207Vb.A04) {
            C3810hw c3810hw = (C3810hw) this.A03;
            AbstractC3812hy abstractC3812hyA1w = c3810hw.A1w();
            if (A0C(c3537dL, abstractC3812hyA1w) || abstractC3812hyA1w == null) {
                return;
            }
            this.A04.AGo();
            A0A(c3537dL, enumSet, c3810hw, abstractC3812hyA1w, 0, this.A04);
            return;
        }
        AbstractC3812hy abstractC3812hy = (AbstractC3812hy) this.A03;
        if (A06[5].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "h3j4XQE4N9RDZ4AU6tvjsFYKX3e30HKG";
        strArr[3] = "lDhcJ7lgFtqhZjTb781X3zaoWDc2BWUc";
        if (A0C(c3537dL, abstractC3812hy)) {
            return;
        }
        this.A04.AGo();
        if (A0E() == EnumC3207Vb.A0C) {
            AnonymousClass77 anonymousClass77 = (AnonymousClass77) this.A03;
            String[] strArr2 = A06;
            if (strArr2[2].length() != strArr2[6].length()) {
                A06[7] = "0uVLF1bkkTEn2WeYm46QMmOd1A6";
                A08(c3537dL, anonymousClass77);
                return;
            } else {
                A08(c3537dL, anonymousClass77);
                return;
            }
        }
        A09(c3537dL, enumSet, (AnonymousClass77) this.A03, -1, this.A04);
    }

    public final boolean A0K() {
        return this.A03.A1P();
    }

    public final boolean A0L(AbstractC3812hy abstractC3812hy) {
        return !TextUtils.isEmpty(abstractC3812hy.A20().A0H().A09());
    }
}
