package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;
import com.google.common.base.Ascii;
import com.moloco.sdk.BidRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class NR {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ascii.VT, 77, 81, 72, 73};
    }

    public static void A02(C3537dL c3537dL, AbstractC3812hy abstractC3812hy, boolean z, NP np) {
        if (!U7.A27(c3537dL)) {
            SF sf = new SF(c3537dL);
            NB nbA07 = abstractC3812hy.A20().A0H().A07();
            sf.A0e(new C3180Ua(abstractC3812hy.A25(), c3537dL.A0A()));
            if (nbA07 == null) {
                np.AEZ(AdError.CACHE_ERROR);
                return;
            }
            if (nbA07.A0O()) {
                np.AEa();
                return;
            }
            SB sb = new SB(nbA07.A0F(), abstractC3812hy.A17(), abstractC3812hy.A0v());
            sb.A04 = true;
            sb.A03 = A00(0, 5, 86);
            switch (NO.A00[nbA07.A0A().ordinal()]) {
                case 1:
                case 2:
                    sf.A0Y(sb);
                    break;
            }
            sf.A0c(new SD(abstractC3812hy.A23().A01(), -1, -1, abstractC3812hy.A17(), abstractC3812hy.A0v()));
            sf.A0c(new SD(nbA07.A0E(), -1, -1, abstractC3812hy.A17(), abstractC3812hy.A0v()));
            sf.A0X(new C3792hZ(c3537dL, np, sf, nbA07, z), new S8(abstractC3812hy.A17(), abstractC3812hy.A0v()));
            return;
        }
        np.AEa();
    }
}
