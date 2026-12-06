package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4066mQ implements InterfaceC2735Cr {
    public static String[] A03 = {"SXf2ikyU7x67I20o8i24dVpGUFSBqQTw", "mkUiuiIj8yhWc2", "ZVpzrzkkS3TCIC8ssuB1q665Cly", "AyVvw5Y1t2x", "iglXNLTRJoy", "iTKB7JlXxZgW", "zcduVvETVwMCfQslxyZfhoZ", "8SZ4gfyzqyWZuyWUMuDO3PJ5JnvEF7yK"};
    public boolean A00;
    public final InterfaceC2735Cr A01;
    public final /* synthetic */ C9F A02;

    public C4066mQ(C9F c9f, InterfaceC2735Cr interfaceC2735Cr) {
        this.A02 = c9f;
        this.A01 = interfaceC2735Cr;
    }

    public final void A00() {
        this.A00 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final boolean AAV() {
        if (!this.A02.A03()) {
            boolean zAAV = this.A01.AAV();
            String[] strArr = A03;
            if (strArr[5].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "tfusTrbeCFgw";
            strArr2[6] = "N1qkw3c8e5Hqf14VA9IMw1Y";
            if (zAAV) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final void ABs() throws IOException {
        this.A01.ABs();
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        if (r3 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f7, code lost:
    
        if (r3 == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int AGf(C6N c6n, C4136nY c4136nY, int i) {
        int encoderPadding;
        if (this.A02.A03()) {
            return -3;
        }
        if (this.A00) {
            c4136nY.A02(4);
            return -4;
        }
        int iAGf = this.A01.AGf(c6n, c4136nY, i);
        if (iAGf == -5) {
            Object objA01 = C3M.A01(c6n.A00);
            if (A03[1].length() == 3) {
                throw new RuntimeException();
            }
            A03[1] = "CgcnacS";
            C4214or c4214or = (C4214or) objA01;
            int result = c4214or.A08;
            if (result == 0) {
                int result2 = c4214or.A09;
                if (result2 != 0) {
                    long j = this.A02.A01;
                    String[] strArr = A03;
                    String str = strArr[3];
                    String str2 = strArr[4];
                    int length = str.length();
                    int result3 = str2.length();
                    if (length != result3) {
                        String[] strArr2 = A03;
                        strArr2[3] = "GNrNzPSs5rG";
                        strArr2[4] = "BRLad8Ppi7x";
                        encoderPadding = j != 0 ? 0 : c4214or.A08;
                    } else {
                        String[] strArr3 = A03;
                        strArr3[7] = "EEmKLcyNYLT06pocayZ2GsCLcCuyLxXc";
                        strArr3[0] = "iurrvyyHueo7iqPuT2paMo28xJltVQ5w";
                        if (j != 0) {
                        }
                    }
                    c6n.A00 = c4214or.A07().A0d(encoderPadding).A0e(this.A02.A00 == Long.MIN_VALUE ? c4214or.A09 : 0).A14();
                }
            }
            return -5;
        }
        if (this.A02.A00 != Long.MIN_VALUE) {
            if (iAGf != -4 || c4136nY.A01 < this.A02.A00) {
                if (iAGf == -3 && this.A02.A70() == Long.MIN_VALUE) {
                    boolean z = c4136nY.A04;
                    if (A03[2].length() != 27) {
                        String[] strArr4 = A03;
                        strArr4[7] = "1nwlHryK5EDeU2ZU0H4BcQJbxB1i4Ihb";
                        strArr4[0] = "uJ2uSAytr2SiAHwLxUdt9xnwmqCI2wHf";
                    } else {
                        String[] strArr5 = A03;
                        strArr5[5] = "inKi0NPX9S85";
                        strArr5[6] = "FN6Cq4NmwdrKNoi6ofH3HqR";
                    }
                }
            }
            c4136nY.A0A();
            c4136nY.A02(4);
            this.A00 = true;
            return -4;
        }
        return iAGf;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final int AJI(long j) {
        if (this.A02.A03()) {
            return -3;
        }
        return this.A01.AJI(j);
    }
}
