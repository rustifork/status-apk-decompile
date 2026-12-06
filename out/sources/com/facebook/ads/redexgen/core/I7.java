package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class I7 extends AbstractRunnableC3224Vt {
    public static byte[] A02;
    public final /* synthetic */ C3440bl A00;
    public final /* synthetic */ C3Q A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-103, -52, -67, -67, PSSSigner.TRAILER_IMPLICIT, -55, -64, -59, -66, 119, -64, -59, -69, PSSSigner.TRAILER_IMPLICIT, -67, -64, -59, -64, -53, PSSSigner.TRAILER_IMPLICIT, -61, -48};
    }

    public I7(C3440bl c3440bl, C3Q c3q) {
        this.A00 = c3440bl;
        this.A01 = c3q;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        if (this.A00.A0D.getState() != EnumC3607eU.A02 || this.A00.A0D.getCurrentPositionInMillis() != A00()) {
            return;
        }
        this.A00.A0I(A00(0, 22, 47));
    }
}
