package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class EH {
    public static String[] A00 = {"94gd2lHaz6driogpt3Nl1tWsjXgriMxS", "VA5F17cuoV6wg6So0a0DluDefxsQAbFW", "BZfou2TK48MMfd1yJcRZTZ4JcnnWlmHT", "ilV1kn3efEuJyycOIV0UyN70TAMLymqY", "v19hT7CAJaCb1rntEZC2LQpyBVrX3IkZ", "rkpPVUKbY", "FKwb9S", "XsKsPoEAnPyrLBiotdeURrQ5Q46xoiIz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4169o6 A01(EC ec, List<? extends EE>[] listArr) {
        C24571h c24571h = new C24571h();
        int i = 0;
        loop0: while (true) {
            boolean z = false;
            if (i >= ec.A02()) {
                C4051mA c4051mAA06 = ec.A06();
                for (int i2 = 0; i2 < c4051mAA06.A01; i2++) {
                    C4180oH c4180oHA05 = c4051mAA06.A05(i2);
                    int[] iArr = new int[c4180oHA05.A01];
                    Arrays.fill(iArr, 0);
                    c24571h.A04(new C4170o7(c4180oHA05, false, iArr, new boolean[c4180oHA05.A01]));
                }
                return new C4169o6(c24571h.A05());
            }
            C4051mA c4051mAA07 = ec.A07(i);
            List<? extends EE> list = listArr[i];
            int i3 = 0;
            while (i3 < c4051mAA07.A01) {
                C4180oH c4180oHA052 = c4051mAA07.A05(i3);
                int iA05 = ec.A05(i, i3, z);
                String[] strArr = A00;
                if (strArr[7].charAt(11) != strArr[0].charAt(11)) {
                    break loop0;
                }
                String[] strArr2 = A00;
                strArr2[7] = "wVGS7RX5kLdrLFKtRIe7uQsNtd1z6IxW";
                strArr2[0] = "7aERijPLyLRrdgSw5lQfoyda5cW2h3c0";
                boolean z2 = iA05 != 0;
                int[] iArr2 = new int[c4180oHA052.A01];
                boolean[] zArr = new boolean[c4180oHA052.A01];
                for (int i4 = 0; i4 < c4180oHA052.A01; i4++) {
                    iArr2[i4] = ec.A04(i, i3, i4);
                    boolean z3 = false;
                    if (A00[5].length() != 9) {
                        break loop0;
                    }
                    String[] strArr3 = A00;
                    strArr3[2] = "3DHxmUKuGZITV4091m9MLUNqu1ZkNm0q";
                    strArr3[3] = "2BQZhu0LL1SbQMNt9wHOkoks63NLimX3";
                    int i5 = 0;
                    while (true) {
                        if (i5 < list.size()) {
                            EE ee = list.get(i5);
                            if (ee.A9D().equals(c4180oHA052) && ee.A9y(i4) != -1) {
                                z3 = true;
                                break;
                            }
                            i5++;
                        }
                    }
                    zArr[i4] = z3;
                }
                c24571h.A04(new C4170o7(c4180oHA052, z2, iArr2, zArr));
                i3++;
                z = false;
            }
            i++;
        }
        throw new RuntimeException();
    }

    public static C4169o6 A00(EC ec, EE[] eeArr) {
        List listA01;
        List[] listArr = new List[eeArr.length];
        for (int i = 0; i < eeArr.length; i++) {
            EE ee = eeArr[i];
            if (ee != null) {
                listA01 = AbstractC2681Am.A04(ee);
            } else {
                listA01 = MetaExoPlayerCustomizedCollections.A01();
            }
            listArr[i] = listA01;
        }
        return A01(ec, listArr);
    }
}
