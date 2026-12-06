package com.facebook.ads.redexgen.core;

import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GZ {
    public static String[] A00 = {"", "JBqvX3ouZOOCqox6TCkHsUUnq79xKaTL", VastAttributes.HORIZONTAL_POSITION, "BIUpfUNI3eVa3mY8ect95XlwPu2Ofuw", "eTPSYv4hujFcnfJKGeeHsnhQxUvQ5rkD", "uOymuGwhHDkcqDuJ17", "MFseKYUy643KM5DvrPXxmzbMJL0nMbh3", "ti0zz4"};

    public static int A00(InterfaceC4003lN interfaceC4003lN, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int totalBytesPeeked = i2 - i3;
            int iAG8 = interfaceC4003lN.AG8(bArr, i + i3, totalBytesPeeked);
            String[] strArr = A00;
            String str = strArr[1];
            String str2 = strArr[4];
            int iCharAt = str.charAt(19);
            int totalBytesPeeked2 = str2.charAt(19);
            if (iCharAt != totalBytesPeeked2) {
                throw new RuntimeException();
            }
            A00[6] = "xnIrdLQGczxEK23FHKuSo6llrjoojLCP";
            if (iAG8 == -1) {
                break;
            }
            i3 += iAG8;
        }
        return i3;
    }

    @Pure
    public static void A01(boolean z, String str) throws C24822i {
        if (z) {
        } else {
            throw C24822i.A01(str, null);
        }
    }

    public static boolean A02(InterfaceC4003lN interfaceC4003lN, int i) throws IOException {
        try {
            interfaceC4003lN.AJJ(i);
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[3] = "SfDhdqvr0QmEID8ZIpBFjoMfbavps9";
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean A03(InterfaceC4003lN interfaceC4003lN, byte[] bArr, int i, int i2) throws IOException {
        try {
            interfaceC4003lN.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[6] = "fFP2kzBTuIshDEJva9vOOxjFjEDNGXev";
            return false;
        }
    }

    public static boolean A04(InterfaceC4003lN interfaceC4003lN, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return interfaceC4003lN.AGA(bArr, i, i2, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            if (A00[3].length() == 20) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[7] = "24rmiB";
            strArr[5] = "kHyj46IkHv9Sbvkaop";
            return false;
        }
    }
}
