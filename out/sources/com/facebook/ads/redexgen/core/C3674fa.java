package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3674fa implements NX {
    public static byte[] A03;
    public static String[] A04 = {"2TNZv5rtJTplZyjTIrSAFwUR6QP", "UjegX20Mk8HUIHIT", "Ti96PrkTuXG6IMzmEs5GDJe0LgUxYJn1", "WKFIsio5", "sT4eIPa9", "0D70Whi8Ioa2N41OWBvmw3gUZoSjgMHO", "iH11Sl", "erLbaj7N4o7d5mJ3hEM6"};
    public RO A00;
    public C3537dL A01;
    public final NativeAdBase.MediaCacheFlag A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].length() == 1) {
                throw new RuntimeException();
            }
            A04[0] = "MdmGKNh4C3mG92xgGyorPLR3SXO";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 88);
            i4++;
        }
    }

    public static void A03() {
        A03 = new byte[]{-26, -39, -20, -31, -18, -35, -28, -35, -38, -35, -34, -26, -35};
    }

    static {
        A03();
    }

    public C3674fa(RO ro, C3537dL c3537dL, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = ro;
        this.A01 = c3537dL;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.core.NX
    public final void ADB(V1 v1) {
        AbstractC3215Vk.A00(new C3677fd(this, v1));
    }

    @Override // com.facebook.ads.redexgen.core.NX
    public final void AEJ(List<C3833iN> list) {
        SF manager = new SF(this.A01);
        String firstRequestId = A02(6, 7, 23);
        for (C3833iN c3833iN : list) {
            if (A02(6, 7, 23).equals(firstRequestId)) {
                firstRequestId = c3833iN.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c3833iN.A0E().A0F() != null) {
                    manager.A0c(new SD(c3833iN.A0E().A0F().getUrl(), c3833iN.A0E().A0F().getHeight(), c3833iN.A0E().A0F().getWidth(), c3833iN.A0G(), A02(0, 6, 32)));
                }
                if (c3833iN.A0E().A0E() != null) {
                    manager.A0c(new SD(c3833iN.A0E().A0E().getUrl(), c3833iN.A0E().A0E().getHeight(), c3833iN.A0E().A0E().getWidth(), c3833iN.A0G(), A02(0, 6, 32)));
                }
                if (!TextUtils.isEmpty(c3833iN.A0E().A0b())) {
                    manager.A0b(new SB(c3833iN.A0E().A0b(), c3833iN.A0G(), A02(0, 6, 32), c3833iN.A0E().A0A()));
                }
            }
        }
        manager.A0X(new C3675fb(this, list), new S8(firstRequestId, A02(0, 6, 32)));
    }
}
