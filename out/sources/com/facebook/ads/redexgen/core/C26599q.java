package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import com.google.common.base.Ascii;
import java.util.Arrays;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C26599q extends AbstractC4192oU {
    public static byte[] A01;
    public static final C1R<C26599q> A02;
    public static final String A03;
    public final float A00;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A01 = new byte[]{Ascii.SYN, 3, Ascii.DC4, 5, 3, 8, Ascii.DC2, 70, Ascii.VT, 19, Ascii.NAK, Ascii.DC2, 70, 4, 3, 70, Ascii.SI, 8, 70, Ascii.DC2, Ascii.SO, 3, 70, Ascii.DC4, 7, 8, 1, 3, 70, 9, 0, 70, Base64.padSymbol, 86, 74, 70, 87, 86, 86, 59};
    }

    static {
        A03();
        A03 = AbstractC25264a.A0h(1);
        A02 = new C1R() { // from class: com.facebook.ads.redexgen.X.of
            @Override // com.facebook.ads.redexgen.core.C1R
            public final C1S A6X(Bundle bundle) {
                return C26599q.A00(bundle);
            }
        };
    }

    public C26599q() {
        this.A00 = -1.0f;
    }

    public C26599q(float f) {
        C3M.A09(f >= 0.0f && f <= 100.0f, A02(0, 40, 45));
        this.A00 = f;
    }

    public static C26599q A00(Bundle bundle) {
        C3M.A07(bundle.getInt(AbstractC4192oU.A02, -1) == 1);
        float f = bundle.getFloat(A03, -1.0f);
        return f == -1.0f ? new C26599q() : new C26599q(f);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C26599q) && this.A00 == ((C26599q) obj).A00;
    }

    public final int hashCode() {
        return BX.A00(Float.valueOf(this.A00));
    }
}
