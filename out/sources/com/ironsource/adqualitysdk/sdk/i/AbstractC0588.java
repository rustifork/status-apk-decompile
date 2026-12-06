package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ғ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0588 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1496 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final byte[] f1498 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final byte[] f1497 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -9, -9, -9, -9, -9, -9, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m10935(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f1498;
        int i = ((length + 2) / 3) * 4;
        int i2 = (i / Integer.MAX_VALUE) + i;
        byte[] bArr3 = new byte[i2];
        int i3 = length - 2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < i3) {
            int i7 = ((bArr[i4] << Ascii.CAN) >>> 8) | ((bArr[i4 + 1] << Ascii.CAN) >>> 16) | ((bArr[i4 + 2] << Ascii.CAN) >>> 24);
            bArr3[i5] = bArr2[i7 >>> 18];
            int i8 = i5 + 1;
            bArr3[i8] = bArr2[(i7 >>> 12) & 63];
            bArr3[i5 + 2] = bArr2[(i7 >>> 6) & 63];
            bArr3[i5 + 3] = bArr2[i7 & 63];
            i6 += 4;
            if (i6 == Integer.MAX_VALUE) {
                bArr3[i5 + 4] = 10;
                i6 = 0;
                i5 = i8;
            }
            i4 += 3;
            i5 += 4;
        }
        if (i4 < length) {
            int i9 = length - i4;
            int i10 = (i9 > 2 ? (bArr[i4 + 2] << Ascii.CAN) >>> 24 : 0) | (i9 > 0 ? (bArr[i4] << Ascii.CAN) >>> 8 : 0) | (i9 > 1 ? (bArr[i4 + 1] << Ascii.CAN) >>> 16 : 0);
            if (i9 == 1) {
                bArr3[i5] = bArr2[i10 >>> 18];
                bArr3[i5 + 1] = bArr2[(i10 >>> 12) & 63];
                bArr3[i5 + 2] = Base64.padSymbol;
                bArr3[i5 + 3] = Base64.padSymbol;
            } else if (i9 == 2) {
                bArr3[i5] = bArr2[i10 >>> 18];
                bArr3[i5 + 1] = bArr2[(i10 >>> 12) & 63];
                bArr3[i5 + 2] = bArr2[(i10 >>> 6) & 63];
                bArr3[i5 + 3] = Base64.padSymbol;
            } else if (i9 == 3) {
                bArr3[i5] = bArr2[i10 >>> 18];
                bArr3[i5 + 1] = bArr2[(i10 >>> 12) & 63];
                bArr3[i5 + 2] = bArr2[(i10 >>> 6) & 63];
                bArr3[i5 + 3] = bArr2[i10 & 63];
            }
            if (i6 + 4 == Integer.MAX_VALUE) {
                bArr3[i5 + 4] = 10;
                i5++;
            }
            i5 += 4;
        }
        if (f1496 || i5 == i2) {
            return new String(bArr3, 0, i2);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static int m10934(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        byte b = bArr[2];
        if (b == 61) {
            bArr2[i] = (byte) ((((bArr3[bArr[1]] << Ascii.CAN) >>> 12) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6)) >>> 16);
            return 1;
        }
        byte b2 = bArr[3];
        if (b2 == 61) {
            int i2 = ((bArr3[bArr[1]] << Ascii.CAN) >>> 12) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6) | ((bArr3[b] << Ascii.CAN) >>> 18);
            bArr2[i] = (byte) (i2 >>> 16);
            bArr2[i + 1] = (byte) (i2 >>> 8);
            return 2;
        }
        int i3 = ((bArr3[bArr[1]] << Ascii.CAN) >>> 12) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6) | ((bArr3[b] << Ascii.CAN) >>> 18) | ((bArr3[b2] << Ascii.CAN) >>> 24);
        bArr2[i] = (byte) (i3 >> 16);
        bArr2[i + 1] = (byte) (i3 >> 8);
        bArr2[i + 2] = (byte) i3;
        return 3;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static byte[] m10936(String str) throws C0585 {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = f1497;
        byte[] bArr2 = new byte[((length * 3) / 4) + 2];
        byte[] bArr3 = new byte[4];
        int i = 0;
        int i2 = 0;
        int iM10934 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            byte b = (byte) (bytes[i] & 127);
            byte b2 = bArr[b];
            if (b2 < -5) {
                throw new C0585(AbstractC1169.m11281("Yxxhh+lQQ+hi\n", "S3gE5IA9IoQ=\n", new StringBuilder().append(StringFog.decrypt("rSnrTAL+sX7ZfK8FLu+3b88r5w0y/qFvijqvDTS/\n", "70iPbECfwhs=\n")).append(i).append(StringFog.decrypt("MDs=\n", "Chtr5ZL/52g=\n")).append((int) bytes[i])));
            }
            if (b2 >= -1) {
                if (b == 61) {
                    int i3 = length - i;
                    byte b3 = (byte) (bytes[length - 1] & 127);
                    if (i2 == 0 || i2 == 1) {
                        throw new C0585(StringFog.decrypt("onVx8z4Ac0C7emP2OwdwQKlic/dyTipH63pzsjAQYwXrdGH0IQxjQA==\n", "yxsHklJpF2A=\n") + i);
                    }
                    if ((i2 == 3 && i3 > 2) || (i2 == 4 && i3 > 1)) {
                        throw new C0585(StringFog.decrypt("s9yegPLAG9ihxI6Bu4lB3+Pbm4joyxCB486Tg/XPEIvj2JSAu8Ea2KbTmYv/yxjYtdyWkf6OHYzj\n0pyC6MsI2A==\n", "w7365JuufPg=\n") + i);
                    }
                    if (b3 != 61 && b3 != 10) {
                        throw new C0585(StringFog.decrypt("ZwyOgCjWTdh0A4GaKZNBmXFChIE60kWRZkKZnS3aRZFsBc2NNcdM\n", "AmLt70yzKfg=\n"));
                    }
                } else {
                    int i4 = i2 + 1;
                    bArr3[i2] = b;
                    if (i4 == 4) {
                        iM10934 += m10934(bArr3, bArr2, iM10934, bArr);
                        i2 = 0;
                    } else {
                        i2 = i4;
                    }
                }
            }
            i++;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                bArr3[i2] = Base64.padSymbol;
                iM10934 += m10934(bArr3, bArr2, iM10934, bArr);
            } else {
                throw new C0585(StringFog.decrypt("J/4h5PWw5/Um9ibv8LugoTf/LvH4trPkJrcu97m6oecn8juj\n", "VJdPg5nVx4E=\n") + (length - 1));
            }
        }
        byte[] bArr4 = new byte[iM10934];
        System.arraycopy(bArr2, 0, bArr4, 0, iM10934);
        return bArr4;
    }
}
