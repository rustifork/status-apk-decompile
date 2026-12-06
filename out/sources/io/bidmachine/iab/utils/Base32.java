package io.bidmachine.iab.utils;

import com.google.common.base.Ascii;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class Base32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f10663a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM};

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f10664a;
        byte[] b;
        int c;
        int d;
        boolean e;
        int f;

        private b() {
        }
    }

    private int a(int i, int i2) {
        int i3 = i - Integer.MIN_VALUE;
        int i4 = i2 - Integer.MIN_VALUE;
        if (i3 < i4) {
            return -1;
        }
        return i3 == i4 ? 0 : 1;
    }

    public String decode(final String encoded) {
        return decode(encoded.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(byte[] bArr, int i, int i2, b bVar) {
        ?? r15;
        byte b2;
        if (bVar.e) {
            return;
        }
        ?? r3 = 1;
        if (i2 < 0) {
            bVar.e = true;
        }
        int i3 = 0;
        int i4 = i;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i5 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 == 61) {
                bVar.e = r3;
                break;
            }
            byte[] bArrA = a(7, bVar);
            if (b3 >= 0) {
                byte[] bArr2 = f10663a;
                if (b3 >= bArr2.length || (b2 = bArr2[b3]) < 0) {
                    r15 = r3;
                } else {
                    int i6 = (bVar.f + r3) % 8;
                    bVar.f = i6;
                    r15 = r3;
                    bVar.f10664a = (bVar.f10664a << 5) + ((long) b2);
                    if (i6 == 0) {
                        int i7 = bVar.c;
                        int i8 = i7 + 1;
                        bVar.c = i8;
                        bArrA[i7] = (byte) ((r12 >> 32) & 255);
                        int i9 = i7 + 2;
                        bVar.c = i9;
                        bArrA[i8] = (byte) ((r12 >> 24) & 255);
                        int i10 = i7 + 3;
                        bVar.c = i10;
                        bArrA[i9] = (byte) ((r12 >> 16) & 255);
                        int i11 = i7 + 4;
                        bVar.c = i11;
                        bArrA[i10] = (byte) ((r12 >> 8) & 255);
                        bVar.c = i7 + 5;
                        bArrA[i11] = (byte) (r12 & 255);
                    }
                }
            }
            i3++;
            i4 = i5;
            r3 = r15;
        }
        ?? r152 = r3;
        if (!bVar.e || bVar.f <= 0) {
            return;
        }
        byte[] bArrA2 = a(7, bVar);
        switch (bVar.f) {
            case 1:
            case 2:
                int i12 = bVar.c;
                bVar.c = i12 + 1;
                bArrA2[i12] = (byte) ((bVar.f10664a >> 2) & 255);
                return;
            case 3:
                int i13 = bVar.c;
                bVar.c = i13 + 1;
                bArrA2[i13] = (byte) ((bVar.f10664a >> 7) & 255);
                return;
            case 4:
                bVar.f10664a = bVar.f10664a >> 4;
                int i14 = bVar.c;
                int i15 = i14 + 1;
                bVar.c = i15;
                bArrA2[i14] = (byte) ((r5 >> 12) & 255);
                bVar.c = i14 + 2;
                bArrA2[i15] = (byte) (r3 & 255);
                return;
            case 5:
                bVar.f10664a = bVar.f10664a >> (r152 == true ? 1L : 0L);
                int i16 = bVar.c;
                int i17 = i16 + 1;
                bVar.c = i17;
                bArrA2[i16] = (byte) ((r3 >> 17) & 255);
                int i18 = i16 + 2;
                bVar.c = i18;
                bArrA2[i17] = (byte) ((r3 >> 9) & 255);
                bVar.c = i16 + 3;
                bArrA2[i18] = (byte) (r6 & 255);
                return;
            case 6:
                bVar.f10664a = bVar.f10664a >> 6;
                int i19 = bVar.c;
                int i20 = i19 + 1;
                bVar.c = i20;
                bArrA2[i19] = (byte) ((r3 >> 22) & 255);
                int i21 = i19 + 2;
                bVar.c = i21;
                bArrA2[i20] = (byte) ((r3 >> 14) & 255);
                bVar.c = i19 + 3;
                bArrA2[i21] = (byte) (r6 & 255);
                return;
            case 7:
                bVar.f10664a = bVar.f10664a >> 3;
                int i22 = bVar.c;
                int i23 = i22 + 1;
                bVar.c = i23;
                bArrA2[i22] = (byte) ((r6 >> 27) & 255);
                int i24 = i22 + 2;
                bVar.c = i24;
                bArrA2[i23] = (byte) ((r6 >> 19) & 255);
                int i25 = i22 + 3;
                bVar.c = i25;
                bArrA2[i24] = (byte) ((r6 >> 11) & 255);
                bVar.c = i22 + 4;
                bArrA2[i25] = (byte) (r8 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + bVar.f);
        }
    }

    public String decode(final byte[] encodedBytes) {
        if (encodedBytes == null || encodedBytes.length == 0) {
            return new String(encodedBytes);
        }
        b bVar = new b();
        a(encodedBytes, 0, encodedBytes.length, bVar);
        a(encodedBytes, 0, -1, bVar);
        int i = bVar.c;
        byte[] bArr = new byte[i];
        a(bArr, i, bVar);
        return new String(bArr);
    }

    private byte[] a(int i, b bVar) {
        byte[] bArr = bVar.b;
        if (bArr == null) {
            bVar.b = new byte[Math.max(i, 8192)];
            bVar.c = 0;
            bVar.d = 0;
        } else {
            int i2 = bVar.c + i;
            if (i2 - bArr.length > 0) {
                return a(bVar, i2);
            }
        }
        return bVar.b;
    }

    private byte[] a(b bVar, int i) {
        int length = bVar.b.length * 2;
        if (a(length, i) < 0) {
            length = i;
        }
        if (a(length, 2147483639) > 0) {
            length = Math.max(i, 2147483639);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = bVar.b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        bVar.b = bArr;
        return bArr;
    }

    private void a(byte[] bArr, int i, b bVar) {
        if (bVar.b != null) {
            int iMin = Math.min(a(bVar), i);
            System.arraycopy(bVar.b, bVar.d, bArr, 0, iMin);
            int i2 = bVar.d + iMin;
            bVar.d = i2;
            if (i2 >= bVar.c) {
                bVar.b = null;
            }
        }
    }

    private int a(b bVar) {
        if (bVar.b != null) {
            return bVar.c - bVar.d;
        }
        return 0;
    }
}
