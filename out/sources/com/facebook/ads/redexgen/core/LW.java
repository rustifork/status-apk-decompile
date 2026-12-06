package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.moloco.sdk.BidRequest;
import java.util.Arrays;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LW implements InterfaceC3286Yf {
    public static byte[] A01;
    public static String[] A02 = {"8F1ylXiPLmOJlxHuSB0OfTD8ERnub0Jc", "S6BOYeNFrgFu99vNdASrFyo", "dJPilyeR7SZ6Rr21hdX", "myhsKKLHgmC4nogMMn1nxIO", "jSXY2xjzyKT8sDO", "m4o2VQ2UIP9pfbMg6FrqdCCZlyPN5tpn", "ArrKoNW9WxnAbKv8I1vfh8MoVmXkp7wv", "MU6Xe0UyfSgNRnTq3TqZG"};
    public final /* synthetic */ AbstractC3284Yd A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{1, Ascii.CR, Ascii.SI, 76, 4, 3, 1, 7, 0, Ascii.CR, Ascii.CR, 9, 76, 3, 6, 17, 76, 3, 6, Ascii.DLE, 7, Ascii.DC2, Ascii.CR, Ascii.DLE, Ascii.SYN, Ascii.VT, Ascii.FF, 5, 76, 36, 43, 44, 43, 49, 42, Base64.padSymbol, 35, 38, Base64.padSymbol, 48, 39, 50, 45, 48, 54, 43, 44, 37, Base64.padSymbol, 36, 46, 45, 53};
    }

    static {
        A01();
    }

    public LW(AbstractC3284Yd abstractC3284Yd) {
        this.A00 = abstractC3284Yd;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void A4v() {
        if (this.A00.A07 == null) {
            return;
        }
        this.A00.A07.A4b(A00(0, 53, BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void A4w() {
        this.A00.A0O();
        if (this.A00.A08 != null) {
            this.A00.A08.AF0(true);
        }
        this.A00.A0D();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void A9U() {
        if (this.A00.A03 == null) {
            A4w();
            if (A02[0].charAt(15) == 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "E4Sw3glaT0j7tztglKcmJ4X";
            strArr[3] = "i6sG1P4DTWmVPFfNkRQLKmp";
            return;
        }
        AbstractC3284Yd.A03(this.A00);
        if (this.A00.A03.A02() == null) {
            this.A00.A0E();
        } else {
            this.A00.A0G(this.A00.A03.A02());
        }
        if (U7.A2S(this.A00.A05)) {
            this.A00.performAccessibilityAction(128, null);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void AAg() {
        if (!TextUtils.isEmpty(this.A00.A04.A0I())) {
            WN.A0O(new WN(), this.A00.A05, WQ.A00(this.A00.A04.A0I()), this.A00.A09);
        }
        this.A00.A02.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void AAh() {
        this.A00.A0O();
        if (this.A00.A08 != null) {
            this.A00.A08.AF0(true);
        }
        if (!TextUtils.isEmpty(this.A00.A04.A0C())) {
            WN.A0O(new WN(), this.A00.A05, WQ.A00(this.A00.A04.A0C()), this.A00.A09);
        }
        this.A00.A02.A06();
        this.A00.A0D();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void AEC(O4 o4) {
        O6 o6A0B;
        AbstractC3284Yd.A02(this.A00);
        this.A00.A01 = o4;
        if (this.A00.A01 != O4.A04) {
            AbstractC3284Yd abstractC3284Yd = this.A00;
            if (A02[0].charAt(15) != 'S') {
                String[] strArr = A02;
                strArr[6] = "aVWWA7RlXQ4WxwD1lKH3adLgfY6YTeho";
                strArr[5] = "uW2I9G42iXHj1OU85KkNtz4HKFKkrOfh";
                o6A0B = abstractC3284Yd.A04.A0B();
            } else {
                o6A0B = abstractC3284Yd.A04.A0B();
            }
        } else {
            o6A0B = this.A00.A04.A0A();
        }
        AbstractC3284Yd abstractC3284Yd2 = this.A00;
        String[] strArr2 = A02;
        if (strArr2[6].charAt(11) == strArr2[5].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A02;
        strArr3[1] = "uGU0gkKbqe2rkd9hIKZj6BU";
        strArr3[3] = "Cw3GzUJKwEhWx9AKZcDfceI";
        abstractC3284Yd2.A0G(o6A0B);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3286Yf
    public final void AEP(O6 o6) {
        AbstractC3284Yd.A02(this.A00);
        this.A00.A02.A07(o6.A01());
        if (!o6.A05().isEmpty()) {
            AbstractC3284Yd abstractC3284Yd = this.A00;
            String[] strArr = A02;
            if (strArr[2].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[6] = "wullz3k0Ma2cYDBinBI95xBWIfHYuzlI";
            strArr2[5] = "wkJ6jlNGXVBBqnzofRVuEUhlZdNAnE5y";
            abstractC3284Yd.A0G(o6);
            return;
        }
        this.A00.A0F(o6);
    }
}
