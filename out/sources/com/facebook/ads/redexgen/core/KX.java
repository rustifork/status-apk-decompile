package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KX {
    public static byte[] A02;
    public final List<C4214or> A00;
    public final H1[] A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{119, -100, -92, -113, -102, -105, -110, 78, -111, -102, -99, -95, -109, -110, 78, -111, -113, -98, -94, -105, -99, -100, 78, -101, -105, -101, -109, 78, -94, -89, -98, -109, 78, -98, -96, -99, -92, -105, -110, -109, -110, 104, 78, -123, -108, -108, -112, -115, -121, -123, -104, -115, -109, -110, 83, -121, -119, -123, 81, 90, 84, 92, -49, -34, -34, -38, -41, -47, -49, -30, -41, -35, -36, -99, -47, -45, -49, -101, -91, -98, -90};
    }

    public KX(List<C4214or> list) {
        this.A00 = list;
        this.A01 = new H1[list.size()];
    }

    public final void A02(long j, C4J c4j) {
        GR.A03(j, c4j, this.A01);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0004 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(GY gy, C2929Ke c2929Ke) {
        for (int i = 0; i < i; i++) {
            c2929Ke.A05();
            H1 h1AJh = gy.AJh(c2929Ke.A03(), 3);
            C4214or c4214or = this.A00.get(i);
            String str = c4214or.A0W;
            C3M.A09(A00(43, 19, 7).equals(str) || A00(62, 19, 81).equals(str), A00(0, 43, 17) + str);
            C2D c2dA11 = new C2D().A0y(c4214or.A0T != null ? c4214or.A0T : c2929Ke.A04()).A11(str);
            int i2 = c4214or.A0H;
            C2D c2dA10 = c2dA11.A0n(i2).A10(c4214or.A0V);
            int i3 = c4214or.A03;
            h1AJh.A6W(c2dA10.A0Z(i3).A12(c4214or.A0X).A14());
            this.A01[i] = h1AJh;
        }
    }
}
