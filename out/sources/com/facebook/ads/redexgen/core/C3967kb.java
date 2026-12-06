package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.collection.SieveCacheKt;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3967kb implements GX {
    public static byte[] A0e;
    public static String[] A0f = {"ywSCwlzG1SMdvvW", "WbYO2rYjmhbf4R3oYDPvQZ3H98amgjSr", "Za", "aa8pMmtLKrvpWkukTfymetmlHniL9M", "752FE5aLUbaesINptKDix8v", "1m6bsNbzXuacY99BBbBsLUDHw0asFdhp", "tFAwrqTGVJ2tUOf2i", "X0elgRXJnrwhMbXNAucG6j3nQ1B9k96A"};
    public static final InterfaceC2823Gb A0g;
    public static final C4214or A0h;
    public static final byte[] A0i;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public SparseArray<IV> A0D;
    public C4J A0E;
    public GY A0F;
    public IV A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public H1[] A0K;
    public H1[] A0L;
    public final int A0M;
    public final DrmInitData A0N;
    public final C4J A0O;
    public final C4J A0P;
    public final C4J A0Q;
    public final C4J A0R;
    public final C4J A0S;
    public final C4R A0T;
    public final H1 A0U;
    public final HO A0V;
    public final C2885Im A0W;
    public final ArrayDeque<C3975kj> A0X;
    public final ArrayDeque<IU> A0Y;
    public final List<C4214or> A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final byte[] A0d;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(IV iv, int i, long j, int i2, C4J c4j, int i3) {
        boolean z;
        long j2;
        int i4;
        int iA0L;
        int iA0C;
        int i5 = i3;
        long j3 = j;
        c4j.A0f(8);
        int iA00 = II.A00(c4j.A0C());
        C2885Im c2885Im = iv.A05;
        C2887Io c2887Io = iv.A07;
        IP ip = c2887Io.A06;
        c2887Io.A0C[i] = c4j.A0L();
        c2887Io.A0E[i] = c2887Io.A04;
        if ((iA00 & 1) != 0) {
            long[] jArr = c2887Io.A0E;
            String[] strArr = A0f;
            if (strArr[1].charAt(23) == strArr[5].charAt(23)) {
                A0f[2] = "02";
                jArr[i] = jArr[i] + ((long) c4j.A0C());
                z = (iA00 & 4) == 0;
                int iA0L2 = ip.A01;
                if (z) {
                    iA0L2 = c4j.A0L();
                }
                boolean z2 = (iA00 & 256) == 0;
                boolean z3 = (iA00 & 512) == 0;
                boolean z4 = (iA00 & 1024) == 0;
                boolean z5 = (iA00 & 2048) == 0;
                j2 = 0;
                if (c2885Im.A08 != null && c2885Im.A08.length == 1 && c2885Im.A08[0] == 0) {
                    j2 = c2885Im.A09[0];
                }
                int[] iArr = c2887Io.A0B;
                long[] jArr2 = c2887Io.A0D;
                boolean[] zArr = c2887Io.A0G;
                boolean z6 = (c2885Im.A03 == 2 || (i2 & 1) == 0) ? false : true;
                i4 = i5 + c2887Io.A0C[i];
                long j4 = c2885Im.A06;
                if (i > 0) {
                    j3 = c2887Io.A05;
                }
                while (i5 < i4) {
                    int iA0L3 = z2 ? c4j.A0L() : ip.A00;
                    if (z3) {
                        iA0L = c4j.A0L();
                        String[] strArr2 = A0f;
                        if (strArr2[3].length() != strArr2[6].length()) {
                            String[] strArr3 = A0f;
                            strArr3[1] = "prYCRILb9XoLiqEuzjLvSymHGedE7tyJ";
                            strArr3[5] = "tQPxWhVMkiMqfE1WSn5JfVNHf8FlQpL7";
                        }
                    } else {
                        iA0L = ip.A03;
                    }
                    if (i5 == 0 && z) {
                        iA0C = iA0L2;
                    } else if (z4) {
                        iA0C = c4j.A0C();
                    } else if (A0f[4].length() == 23) {
                        A0f[4] = "VUSN2W3IkwtruuiuKY2zNmE";
                        iA0C = ip.A01;
                    }
                    jArr2[i5] = AbstractC25264a.A0U((((long) (z5 ? c4j.A0C() : 0)) + j3) - j2, 1000000L, j4);
                    zArr[i5] = ((iA0C >> 16) & 1) == 0 && (!z6 || i5 == 0);
                    iArr[i5] = iA0L;
                    j3 += (long) iA0L3;
                    i5++;
                }
                c2887Io.A05 = j3;
                return i4;
            }
        } else {
            if ((iA00 & 4) == 0) {
            }
            int iA0L22 = ip.A01;
            if (z) {
            }
            if ((iA00 & 256) == 0) {
            }
            if ((iA00 & 512) == 0) {
            }
            if ((iA00 & 1024) == 0) {
            }
            if ((iA00 & 2048) == 0) {
            }
            j2 = 0;
            if (c2885Im.A08 != null) {
                j2 = c2885Im.A09[0];
            }
            int[] iArr2 = c2887Io.A0B;
            long[] jArr22 = c2887Io.A0D;
            boolean[] zArr2 = c2887Io.A0G;
            if (c2885Im.A03 == 2) {
                i4 = i5 + c2887Io.A0C[i];
                long j42 = c2885Im.A06;
                if (i > 0) {
                }
                while (i5 < i4) {
                }
                c2887Io.A05 = j3;
                return i4;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, C4008lT> A04(C4J c4j, long j) throws C24822i {
        long jA0R;
        long jA0R2;
        c4j.A0f(8);
        int iA01 = II.A01(c4j.A0C());
        c4j.A0g(4);
        long jA0Q = c4j.A0Q();
        if (iA01 == 0) {
            jA0R = c4j.A0Q();
            jA0R2 = j + c4j.A0Q();
        } else {
            jA0R = c4j.A0R();
            jA0R2 = j + c4j.A0R();
        }
        long jA0U = AbstractC25264a.A0U(jA0R, 1000000L, jA0Q);
        c4j.A0g(2);
        int iA0M = c4j.A0M();
        int[] iArr = new int[iA0M];
        long[] jArr = new long[iA0M];
        long[] jArr2 = new long[iA0M];
        long[] jArr3 = new long[iA0M];
        long jA0U2 = jA0U;
        for (int i = 0; i < iA0M; i++) {
            int iA0C = c4j.A0C();
            if ((Integer.MIN_VALUE & iA0C) != 0) {
                throw new C24822i(A0B(634, 28, 93));
            }
            long jA0Q2 = c4j.A0Q();
            iArr[i] = Integer.MAX_VALUE & iA0C;
            jArr[i] = jA0R2;
            jArr3[i] = jA0U2;
            jA0R += jA0Q2;
            jA0U2 = AbstractC25264a.A0U(jA0R, 1000000L, jA0Q);
            String[] strArr = A0f;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A0f[7] = "mBjUzKzbBV9DJWZlH52EoviqXd7Fx3w7";
            jArr2[i] = jA0U2 - jArr3[i];
            c4j.A0g(4);
            jA0R2 += (long) iArr[i];
        }
        return Pair.create(Long.valueOf(jA0U), new C4008lT(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static IV A09(C4J c4j, SparseArray<IV> sparseArray, boolean z) {
        c4j.A0f(8);
        int iA00 = II.A00(c4j.A0C());
        IV ivA08 = A08(sparseArray, c4j.A0C(), z);
        if (ivA08 == null) {
            return null;
        }
        if ((iA00 & 1) != 0) {
            long jA0R = c4j.A0R();
            ivA08.A07.A04 = jA0R;
            ivA08.A07.A03 = jA0R;
        }
        IP ip = ivA08.A04;
        ivA08.A07.A06 = new IP((iA00 & 2) != 0 ? c4j.A0L() - 1 : ip.A02, (iA00 & 8) != 0 ? c4j.A0L() : ip.A00, (iA00 & 16) != 0 ? c4j.A0L() : ip.A03, (iA00 & 32) != 0 ? c4j.A0L() : ip.A01);
        return ivA08;
    }

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        String[] strArr = A0f;
        if (strArr[1].charAt(23) != strArr[5].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[1] = "BGZmKOZPo9hBykc2GdFNUQpHC0I3sPv1";
        strArr2[5] = "CvUkm70dQ0grN9w1V6xWMg6HVylPciNL";
        A0e = new byte[]{84, 88, 95, 106, 113, 115, 62, 109, 119, 100, 123, 62, 114, 123, 109, 109, 62, 106, 118, 127, 112, 62, 118, 123, 127, 122, 123, 108, 62, 114, 123, 112, 121, 106, 118, 62, 54, 107, 112, 109, 107, 110, 110, 113, 108, 106, 123, 122, 55, 48, 99, 72, 82, 84, 95, 6, 69, 73, 83, 72, 82, 6, 79, 72, 6, 85, 68, 65, 86, 6, 7, Ascii.ESC, 6, Ascii.ETB, 6, Ascii.SO, 83, 72, 85, 83, 86, 86, 73, 84, 82, 67, 66, Ascii.SI, 8, 73, 98, 120, 126, 117, 44, 111, 99, 121, 98, 120, 44, 101, 98, 44, 127, 107, 124, 104, 44, 45, 49, 44, Base64.padSymbol, 44, 36, 121, 98, 127, 121, 124, 124, 99, 126, 120, 105, 104, 37, 34, 104, 92, 79, 73, 67, 75, SignedBytes.MAX_POWER_OF_TWO, 90, 75, 74, 99, 94, Ascii.SUB, 107, 86, 90, 92, 79, 77, 90, 65, 92, 57, Ascii.ETB, Ascii.RS, Ascii.US, 2, Ascii.EM, Ascii.RS, Ascii.ETB, 80, Ascii.RS, Ascii.NAK, Ascii.ETB, 17, 4, Ascii.EM, 6, Ascii.NAK, 80, Ascii.US, Ascii.SYN, Ascii.SYN, 3, Ascii.NAK, 4, 80, 4, Ascii.US, 80, 3, 17, Ascii.GS, 0, Ascii.FS, Ascii.NAK, 80, Ascii.DC4, 17, 4, 17, 94, 116, 83, 75, 92, 81, 84, 89, Ascii.GS, 115, 124, 113, Ascii.GS, 81, 88, 83, 90, 73, 85, 113, 88, 92, 91, Ascii.GS, 92, 73, 82, 80, Ascii.GS, 89, 88, 91, 84, 83, 88, 78, Ascii.GS, 88, 69, 73, 88, 83, 89, 88, 89, Ascii.GS, 92, 73, 82, 80, Ascii.GS, 78, 84, 71, 88, Ascii.GS, Ascii.NAK, 72, 83, 78, 72, 77, 77, 82, 79, 73, 88, 89, Ascii.DC4, 19, 62, Ascii.ETB, 19, Ascii.DC4, 82, 19, 6, Ascii.GS, Ascii.US, 82, 5, Ascii.ESC, 6, Ascii.SUB, 82, Ascii.RS, Ascii.ETB, Ascii.FS, Ascii.NAK, 6, Ascii.SUB, 82, 76, 82, SignedBytes.MAX_POWER_OF_TWO, 67, 70, 69, 70, 74, 65, 68, 70, 69, 82, 90, 7, Ascii.FS, 1, 7, 2, 2, Ascii.GS, 0, 6, Ascii.ETB, Ascii.SYN, 91, 92, 2, 43, 32, 41, 58, 38, 110, 35, 39, Base64.padSymbol, 35, 47, 58, 45, 38, 116, 110, 82, 123, 123, 110, 120, 105, Base64.padSymbol, 105, 114, Base64.padSymbol, 120, 115, 126, 111, 100, 109, 105, 116, 114, 115, Base64.padSymbol, 121, 124, 105, 124, Base64.padSymbol, 106, 124, 110, Base64.padSymbol, 115, 120, 122, 124, 105, 116, 107, 120, 51, 123, 82, 82, 71, 81, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 91, Ascii.DC4, 81, 90, 80, Ascii.DC4, 91, 82, Ascii.DC4, 89, 80, 85, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 67, 85, 71, Ascii.DC4, 90, 81, 83, 85, SignedBytes.MAX_POWER_OF_TWO, 93, 66, 81, Ascii.SUB, Base64.padSymbol, 4, Ascii.ETB, 0, 0, Ascii.ESC, Ascii.SYN, Ascii.ESC, Ascii.FS, Ascii.NAK, 82, 38, 0, 19, 17, Ascii.EM, 55, Ascii.FS, 17, 0, Ascii.VT, 2, 6, Ascii.ESC, Ascii.GS, Ascii.FS, 48, Ascii.GS, 10, 82, 2, 19, 0, 19, Ascii.US, Ascii.ETB, 6, Ascii.ETB, 0, 1, 82, Ascii.ESC, 1, 82, 7, Ascii.FS, 1, 7, 2, 2, Ascii.GS, 0, 6, Ascii.ETB, Ascii.SYN, 92, 84, 108, 110, 119, 119, 98, 99, 39, 119, 116, 116, 111, 39, 102, 115, 104, 106, 39, 47, 97, 102, 110, 107, 98, 99, 39, 115, 104, 39, 98, 127, 115, 117, 102, 100, 115, 39, 114, 114, 110, 99, 46, 60, 4, 6, Ascii.US, Ascii.US, 6, 1, 8, 79, Ascii.SO, Ascii.ESC, 0, 2, 79, Ascii.CAN, 6, Ascii.ESC, 7, 79, 3, 10, 1, 8, Ascii.ESC, 7, 79, 81, 79, 93, 94, 91, 88, 91, 87, 92, 89, 91, 88, 79, 71, Ascii.SUB, 1, Ascii.FS, Ascii.SUB, Ascii.US, Ascii.US, 0, Ascii.GS, Ascii.ESC, 10, Ascii.VT, 70, 65, 79, 119, 117, 108, 108, 117, 114, 123, 60, 105, 114, 111, 105, 108, 108, 115, 110, 104, 121, 120, 60, 121, 113, 111, 123, 60, 106, 121, 110, 111, 117, 115, 114, 38, 60, 57, 2, 9, Ascii.DC4, Ascii.FS, 9, Ascii.SI, Ascii.CAN, 9, 8, 76, 1, 3, 3, Ascii.SUB, 76, Ascii.SO, 3, Ascii.DC4, 66, 71, 124, 119, 106, 98, 119, 113, 102, 119, 118, 50, 97, 115, 123, 125, 50, 119, 124, 102, 96, 107, 50, 113, 125, 103, 124, 102, 40, 50, 107, 80, 86, 95, 80, 90, 82, 91, 90, Ascii.RS, 87, 80, 90, 87, 76, 91, 93, 74, Ascii.RS, 76, 91, 88, 91, 76, 91, 80, 93, 91, 107, 92, 79, 84, 92, 95, 81, 88, Ascii.GS, 81, 88, 83, 90, 73, 85, Ascii.GS, 89, 88, 78, 94, 79, 84, 77, 73, 84, 82, 83, Ascii.GS, 84, 83, Ascii.GS, 78, 90, 77, 89, Ascii.GS, 91, 82, 72, 83, 89, Ascii.GS, Ascii.NAK, 72, 83, 78, 72, 77, 77, 82, 79, 73, 88, 89, Ascii.DC4, 83, 66, 66, 94, 91, 81, 83, 70, 91, 93, 92, Ascii.GS, 74, Ascii.US, 87, 95, 65, 85, 66, 83, 83, 79, 74, SignedBytes.MAX_POWER_OF_TWO, 66, 87, 74, 76, 77, Ascii.FF, 91, Ascii.SO, 78, 83, Ascii.ETB, Ascii.SO, 85, 87, 87, 70, 89, 84, 85, 95, Ascii.US, 88, 85, 70, 83, 40, 55, 58, 59, 49, 113, 51, 46, 106};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0I(C4J c4j, Uri uri) {
        String str;
        String str2;
        long jA05;
        long jA0U;
        long jA0Q;
        if (this.A0L == null || this.A0L.length == 0) {
            return;
        }
        c4j.A0f(8);
        int iA01 = II.A01(c4j.A0C());
        long jA0U2 = -9223372036854775807L;
        switch (iA01) {
            case 0:
                str = (String) C3M.A01(c4j.A0U());
                str2 = (String) C3M.A01(c4j.A0U());
                if (A0f[2].length() != 2) {
                    throw new RuntimeException();
                }
                A0f[0] = "4yWaL9iFGGaDiXT";
                long jA0Q2 = c4j.A0Q();
                jA0U2 = AbstractC25264a.A0U(c4j.A0Q(), 1000000L, jA0Q2);
                jA05 = this.A0C != -9223372036854775807L ? this.A0C + jA0U2 : -9223372036854775807L;
                jA0U = AbstractC25264a.A0U(c4j.A0Q(), 1000L, jA0Q2);
                jA0Q = c4j.A0Q();
                break;
                break;
            case 1:
                long jA0Q3 = c4j.A0Q();
                jA05 = AbstractC25264a.A0U(c4j.A0R(), 1000000L, jA0Q3);
                jA0U = AbstractC25264a.A0U(c4j.A0Q(), 1000L, jA0Q3);
                jA0Q = c4j.A0Q();
                str = (String) C3M.A01(c4j.A0U());
                str2 = (String) C3M.A01(c4j.A0U());
                break;
            default:
                AnonymousClass44.A07(A0B(128, 22, 77), A0B(550, 35, 127) + iA01);
                return;
        }
        byte[] bArr = new byte[c4j.A07()];
        c4j.A0k(bArr, 0, c4j.A07());
        int i = 0;
        C4J c4j2 = new C4J(this.A0V.A01(new EventMessage(str, str2, jA0U, jA0Q, bArr)));
        int iA07 = c4j2.A07();
        H1[] h1Arr = this.A0L;
        int length = h1Arr.length;
        int i2 = 0;
        while (i2 < length) {
            H1 h1 = h1Arr[i2];
            c4j2.A0f(i);
            h1.AJu(uri);
            h1.AI7(c4j2, iA07);
            i2++;
            i = 0;
        }
        if (jA05 == -9223372036854775807L) {
            this.A0Y.addLast(new IU(jA0U2, iA07));
            this.A03 += iA07;
            return;
        }
        if (this.A0T != null) {
            jA05 = this.A0T.A05(jA05);
        }
        if (this.A0b && this.A0A != -9223372036854775807L) {
            jA05 = this.A0A;
        }
        for (H1 h12 : this.A0L) {
            h12.AIA(jA05, 1, iA07, 0, null);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0J(C4J c4j, C4J c4j2, String str, C2887Io c2887Io) throws C24822i {
        c4j.A0f(8);
        int iA0C = c4j.A0C();
        if (c4j.A0C() != 1936025959) {
            return;
        }
        int iA01 = II.A01(iA0C);
        if (A0f[2].length() != 2) {
            throw new RuntimeException();
        }
        A0f[0] = "QrVDtjxvyixdHPq";
        if (iA01 == 1) {
            c4j.A0g(4);
        }
        if (c4j.A0C() != 1) {
            throw new C24822i(A0B(50, 39, 69));
        }
        c4j2.A0f(8);
        int iA0C2 = c4j2.A0C();
        if (c4j2.A0C() != 1936025959) {
            return;
        }
        int iA012 = II.A01(iA0C2);
        if (iA012 == 1) {
            if (c4j2.A0Q() == 0) {
                throw new C24822i(A0B(EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, 55, 94));
            }
        } else if (iA012 >= 2) {
            c4j2.A0g(4);
        }
        if (c4j2.A0Q() != 1) {
            throw new C24822i(A0B(89, 39, 111));
        }
        c4j2.A0g(1);
        int iA0I = c4j2.A0I();
        int i = (iA0I & 240) >> 4;
        int i2 = iA0I & 15;
        boolean z = c4j2.A0I() == 1;
        if (z) {
            int iA0I2 = c4j2.A0I();
            byte[] bArr = new byte[16];
            c4j2.A0k(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (iA0I2 == 0) {
                int iA0I3 = c4j2.A0I();
                bArr2 = new byte[iA0I3];
                c4j2.A0k(bArr2, 0, iA0I3);
            }
            c2887Io.A08 = true;
            c2887Io.A07 = new C2886In(z, str, iA0I2, bArr, i, i2, bArr2);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0R(C3975kj c3975kj) throws C24822i {
        C3M.A0A(this.A0W == null, A0B(585, 20, 15));
        DrmInitData drmInitDataA05 = A05(c3975kj.A02);
        C3975kj c3975kj2 = (C3975kj) C3M.A01(c3975kj.A06(1836475768));
        SparseArray<IP> sparseArray = new SparseArray<>();
        long jA01 = -9223372036854775807L;
        int size = c3975kj2.A02.size();
        int i = 0;
        while (true) {
            if (i < size) {
                C3974ki c3974ki = c3975kj2.A02.get(i);
                if (((II) c3974ki).A00 == 1953654136) {
                    Pair<Integer, IP> pairA03 = A03(c3974ki.A00);
                    int iIntValue = ((Integer) pairA03.first).intValue();
                    Object obj = pairA03.second;
                    if (A0f[7].charAt(29) == '0') {
                        break;
                    }
                    A0f[0] = "KUxAVqQLzsv7ujT";
                    sparseArray.put(iIntValue, (IP) obj);
                } else {
                    int i2 = ((II) c3974ki).A00;
                    if (A0f[7].charAt(29) != '0') {
                        A0f[2] = "EA";
                        if (i2 == 1835362404) {
                            jA01 = A01(c3974ki.A00);
                        }
                    } else {
                        String[] strArr = A0f;
                        strArr[3] = "P1l2XCTjN0GLzwkC984rH7zDpCyyqZ";
                        strArr[6] = "39xRaNo9QFkrA6tLq";
                        if (i2 == 237072518) {
                        }
                    }
                }
                i++;
            } else {
                SparseArray sparseArray2 = new SparseArray();
                int size2 = c3975kj.A01.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    C3975kj c3975kj3 = c3975kj.A01.get(i3);
                    if (((II) c3975kj3).A00 == 1953653099) {
                        C2885Im c2885ImA0A = A0A(IO.A0J(c3975kj3, c3975kj.A07(1836476516), jA01, drmInitDataA05, (this.A0M & 16) != 0, false));
                        if (c2885ImA0A != null) {
                            sparseArray2.put(c2885ImA0A.A00, c2885ImA0A);
                        }
                    }
                }
                int size3 = sparseArray2.size();
                if (this.A0D.size() != 0) {
                    C3M.A08(this.A0D.size() == size3);
                    for (int i4 = 0; i4 < size3; i4++) {
                        C2885Im c2885Im = (C2885Im) sparseArray2.valueAt(i4);
                        this.A0D.get(c2885Im.A00).A08(c2885Im, A06(sparseArray, c2885Im.A00));
                    }
                    return;
                }
                for (int i5 = 0; i5 < size3; i5++) {
                    C2885Im c2885Im2 = (C2885Im) sparseArray2.valueAt(i5);
                    IV iv = new IV(this.A0F.AJh(i5, c2885Im2.A03));
                    iv.A08(c2885Im2, A06(sparseArray, c2885Im2.A00));
                    this.A0D.put(c2885Im2.A00, iv);
                    this.A08 = Math.max(this.A08, c2885Im2.A04);
                }
                A0D();
                GY gy = this.A0F;
                if (A0f[7].charAt(29) != '0') {
                    String[] strArr2 = A0f;
                    strArr2[3] = "NZTZhjA83sW4NrmiIOwSslFR5UdjBx";
                    strArr2[6] = "jWtg8I2sGrLmtghr5";
                    gy.A6G();
                    return;
                }
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[PHI: r0 r3
      0x006a: PHI (r0v33 com.facebook.ads.redexgen.X.ki) = (r0v12 com.facebook.ads.redexgen.X.ki), (r0v38 com.facebook.ads.redexgen.X.ki) binds: [B:43:0x0106, B:17:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r3v6 com.facebook.ads.redexgen.X.In) = (r3v1 com.facebook.ads.redexgen.X.In), (r3v7 com.facebook.ads.redexgen.X.In) binds: [B:43:0x0106, B:17:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0T(C3975kj c3975kj, SparseArray<IV> sparseArray, int i, byte[] bArr, boolean z) throws C24822i {
        C2886In c2886InA00;
        C3974ki c3974kiA07;
        IV ivA09 = A09(c3975kj.A07(1952868452).A00, sparseArray, z);
        if (ivA09 == null) {
            return;
        }
        C2887Io c2887Io = ivA09.A07;
        long jA02 = c2887Io.A05;
        ivA09.A05();
        if (c3975kj.A07(1952867444) != null) {
            int i2 = i & 2;
            if (A0f[0].length() != 15) {
                throw new RuntimeException();
            }
            A0f[4] = "8CfIIEomKXR2z1rzEceKdGz";
            if (i2 == 0) {
                jA02 = A02(c3975kj.A07(1952867444).A00);
            }
        }
        A0U(c3975kj, ivA09, jA02, i);
        C2885Im c2885Im = ivA09.A05;
        if (A0f[2].length() != 2) {
            c2886InA00 = c2885Im.A00(c2887Io.A06.A02);
            c3974kiA07 = c3975kj.A07(1935763834);
            if (c3974kiA07 != null) {
                A0W(c2886InA00, c3974kiA07.A00, c2887Io);
            }
        } else {
            String[] strArr = A0f;
            strArr[1] = "KgLNgt4jXc3ey27lHSoy2KaHmXxTtgSL";
            strArr[5] = "0TnPqkkfx8cOSuGK7tHkJ8yHXf83oy0i";
            c2886InA00 = c2885Im.A00(c2887Io.A06.A02);
            c3974kiA07 = c3975kj.A07(1935763834);
            if (c3974kiA07 != null) {
            }
        }
        C3974ki c3974kiA072 = c3975kj.A07(1935763823);
        if (c3974kiA072 != null) {
            C4J c4j = c3974kiA072.A00;
            if (A0f[7].charAt(29) != '0') {
                A0f[2] = "tW";
                A0K(c4j, c2887Io);
            } else {
                A0f[0] = "kXc0iULHRQw05uA";
                A0K(c4j, c2887Io);
            }
        }
        C3974ki c3974kiA073 = c3975kj.A07(1936027235);
        if (c3974kiA073 != null) {
            A0L(c3974kiA073.A00, c2887Io);
        }
        C3974ki c3974kiA074 = c3975kj.A07(1935828848);
        C3974ki c3974kiA075 = c3975kj.A07(1936158820);
        if (c3974kiA074 != null && c3974kiA075 != null) {
            A0J(c3974kiA074.A00, c3974kiA075.A00, c2886InA00 != null ? c2886InA00.A02 : null, c2887Io);
        }
        int size = c3975kj.A02.size();
        for (int i3 = 0; i3 < size; i3++) {
            C3974ki c3974ki = c3975kj.A02.get(i3);
            if (((II) c3974ki).A00 == 1970628964) {
                A0M(c3974ki.A00, c2887Io, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0W(C2886In c2886In, C4J c4j, C2887Io c2887Io) throws C24822i {
        int i = c2886In.A00;
        c4j.A0f(8);
        if ((II.A00(c4j.A0C()) & 1) == 1) {
            c4j.A0g(8);
        }
        int iA0I = c4j.A0I();
        int iA0L = c4j.A0L();
        if (iA0L != c2887Io.A00) {
            throw new C24822i(A0B(308, 17, 45) + iA0L + A0B(0, 2, 27) + c2887Io.A00);
        }
        int i2 = 0;
        if (iA0I == 0) {
            boolean[] zArr = c2887Io.A0F;
            for (int i3 = 0; i3 < iA0L; i3++) {
                int iA0I2 = c4j.A0I();
                i2 += iA0I2;
                zArr[i3] = iA0I2 > i;
            }
        } else {
            i2 = 0 + (iA0I * iA0L);
            Arrays.fill(c2887Io.A0F, 0, iA0L, iA0I > i);
        }
        c2887Io.A02(i2);
    }

    static {
        A0E();
        A0g = new InterfaceC2823Gb() { // from class: com.facebook.ads.redexgen.X.kf
            @Override // com.facebook.ads.redexgen.core.InterfaceC2823Gb
            public final GX[] A5F() {
                return C3967kb.A0b();
            }

            @Override // com.facebook.ads.redexgen.core.InterfaceC2823Gb
            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return AbstractC2822Ga.A01(this, uri, map);
            }
        };
        A0i = new byte[]{-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
        A0h = new C2D().A11(A0B(717, 18, 81)).A14();
    }

    public C3967kb() {
        this(0);
    }

    public C3967kb(int i) {
        this(i, null);
    }

    public C3967kb(int i, C4R c4r) {
        this(i, c4r, null, null);
    }

    public C3967kb(int i, C4R c4r, C2885Im c2885Im, DrmInitData drmInitData) {
        this(i, c4r, c2885Im, drmInitData, Collections.emptyList());
    }

    public C3967kb(int i, C4R c4r, C2885Im c2885Im, DrmInitData drmInitData, List<C4214or> list) {
        this(i, c4r, c2885Im, drmInitData, list, null, false, false, false);
    }

    public C3967kb(int i, C4R c4r, C2885Im c2885Im, DrmInitData drmInitData, List<C4214or> list, H1 h1, boolean z, boolean z2, boolean z3) {
        this.A0A = -9223372036854775807L;
        this.A0M = (c2885Im != null ? 8 : 0) | i;
        this.A0T = c4r;
        this.A0W = c2885Im;
        this.A0N = drmInitData;
        this.A0Z = Collections.unmodifiableList(list);
        this.A0U = h1;
        this.A0c = z;
        this.A0b = z2;
        this.A0a = z3;
        this.A0V = new HO();
        this.A0O = new C4J(16);
        this.A0R = new C4J(AbstractC2838Gq.A03);
        this.A0Q = new C4J(5);
        this.A0P = new C4J();
        this.A0d = new byte[16];
        this.A0S = new C4J(this.A0d);
        this.A0X = new ArrayDeque<>();
        this.A0Y = new ArrayDeque<>();
        this.A0D = new SparseArray<>();
        this.A08 = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        this.A0C = -9223372036854775807L;
        A0C();
    }

    public static long A01(C4J c4j) {
        c4j.A0f(8);
        int fullAtom = c4j.A0C();
        return II.A01(fullAtom) == 0 ? c4j.A0Q() : c4j.A0R();
    }

    public static long A02(C4J c4j) {
        c4j.A0f(8);
        int fullAtom = c4j.A0C();
        int version = II.A01(fullAtom);
        return version == 1 ? c4j.A0R() : c4j.A0Q();
    }

    public static Pair<Integer, IP> A03(C4J c4j) {
        c4j.A0f(12);
        int defaultSampleDescriptionIndex = c4j.A0C();
        int trackId = c4j.A0L();
        int defaultSampleFlags = c4j.A0L();
        int defaultSampleSize = c4j.A0L();
        int defaultSampleDuration = c4j.A0C();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new IP(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<C3974ki> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C3974ki c3974ki = list.get(i);
            int leafChildrenSize = A0f[4].length();
            if (leafChildrenSize != 23) {
                throw new RuntimeException();
            }
            A0f[0] = "gRucWkmmr3YeQcV";
            C3974ki c3974ki2 = c3974ki;
            int leafChildrenSize2 = ((II) c3974ki2).A00;
            if (leafChildrenSize2 == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = c3974ki2.A00.A00;
                UUID uuidA02 = AbstractC2878If.A02(bArr);
                if (uuidA02 == null) {
                    AnonymousClass44.A07(A0B(128, 22, 77), A0B(455, 42, 100));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA02, A0B(766, 9, 61), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private IP A06(SparseArray<IP> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (IP) C3M.A01(sparseArray.get(i));
    }

    public static IV A07(SparseArray<IV> sparseArray) {
        IV iv = null;
        long j = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            IV ivValueAt = sparseArray.valueAt(i);
            if (ivValueAt.A02 != ivValueAt.A07.A01) {
                long nextTrackRunOffset = ivValueAt.A07.A0E[ivValueAt.A02];
                if (nextTrackRunOffset < j) {
                    iv = ivValueAt;
                    j = nextTrackRunOffset;
                }
            }
        }
        return iv;
    }

    public static IV A08(SparseArray<IV> sparseArray, int i, boolean z) {
        if (sparseArray.size() == 1 && !z) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private final C2885Im A0A(C2885Im c2885Im) {
        return c2885Im;
    }

    private void A0C() {
        this.A02 = 0;
        this.A00 = 0;
    }

    /* JADX WARN: Incorrect condition in loop: B:21:0x007e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0D() {
        if (this.A0L == null) {
            this.A0L = new H1[2];
            int i = 0;
            if (this.A0U != null) {
                this.A0L[0] = this.A0U;
                i = 0 + 1;
            }
            int emsgTrackOutputCount = this.A0M;
            if ((emsgTrackOutputCount & 4) != 0) {
                H1[] h1Arr = this.A0L;
                int i2 = i + 1;
                if (A0f[7].charAt(29) == '0') {
                    throw new RuntimeException();
                }
                String[] strArr = A0f;
                strArr[1] = "2Ynf6gmdLfe6xE9EEWKUzFfHKl41sL7a";
                strArr[5] = "AN0qqeacVBgpTr6ZS3JdezHHRUzhKU8l";
                h1Arr[i] = this.A0F.AJh(this.A0D.size(), 5);
                i = i2;
            }
            this.A0L = (H1[]) Arrays.copyOf(this.A0L, i);
            for (H1 h1 : this.A0L) {
                h1.A6W(A0h);
            }
        }
        if (this.A0K == null) {
            this.A0K = new H1[this.A0Z.size()];
            for (int i3 = 0; i3 < i; i3++) {
                GY gy = this.A0F;
                int i4 = this.A0D.size();
                H1 output = gy.AJh(i4 + 1 + i3, 3);
                output.A6W(this.A0Z.get(i3));
                this.A0K[i3] = output;
            }
        }
    }

    private void A0F(long j) {
        while (!this.A0Y.isEmpty()) {
            IU iuRemoveFirst = this.A0Y.removeFirst();
            this.A03 -= iuRemoveFirst.A00;
            long jA05 = j + iuRemoveFirst.A01;
            if (this.A0T != null) {
                jA05 = this.A0T.A05(jA05);
            }
            for (H1 h1 : this.A0L) {
                h1.AIA(jA05, 1, iuRemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0G(long j) throws C24822i {
        while (!this.A0X.isEmpty() && this.A0X.peek().A00 == j) {
            A0P(this.A0X.pop());
        }
        A0C();
    }

    public static void A0H(C4J c4j, int i, C2887Io c2887Io) throws C24822i {
        c4j.A0f(i + 8);
        int fullAtom = c4j.A0C();
        int flags = II.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z = fullAtom3 != 0;
            int sampleCount = c4j.A0L();
            int fullAtom4 = c2887Io.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(c2887Io.A0F, 0, sampleCount, z);
                int fullAtom5 = c4j.A07();
                c2887Io.A02(fullAtom5);
                c2887Io.A04(c4j);
                return;
            }
            StringBuilder sbAppend = new StringBuilder().append(A0B(308, 17, 45)).append(sampleCount).append(A0B(0, 2, 27));
            int fullAtom6 = c2887Io.A00;
            throw new C24822i(sbAppend.append(fullAtom6).toString());
        }
        throw new C24822i(A0B(399, 56, 17));
    }

    public static void A0K(C4J c4j, C2887Io c2887Io) throws C24822i {
        c4j.A0f(8);
        int flags = c4j.A0C();
        int fullAtom = II.A00(flags) & 1;
        if (fullAtom == 1) {
            c4j.A0g(8);
        }
        int iA0L = c4j.A0L();
        if (iA0L == 1) {
            int entryCount = II.A01(flags);
            c2887Io.A03 += entryCount == 0 ? c4j.A0Q() : c4j.A0R();
            return;
        }
        throw new C24822i(A0B(605, 29, 113) + iA0L);
    }

    public static void A0L(C4J c4j, C2887Io c2887Io) throws C24822i {
        A0H(c4j, 0, c2887Io);
    }

    public static void A0M(C4J c4j, C2887Io c2887Io, byte[] bArr) throws C24822i {
        c4j.A0f(8);
        c4j.A0k(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0i)) {
            return;
        }
        A0H(c4j, 16, c2887Io);
    }

    private void A0N(InterfaceC4003lN interfaceC4003lN) throws IOException {
        int i = ((int) this.A07) - this.A00;
        if (this.A0E != null) {
            interfaceC4003lN.readFully(this.A0E.A00, 8, i);
            A0V(new C3974ki(this.A01, this.A0E), interfaceC4003lN);
        } else {
            interfaceC4003lN.AJJ(i);
        }
        A0G(interfaceC4003lN.A8f());
    }

    private void A0O(InterfaceC4003lN interfaceC4003lN) throws IOException {
        IV ivValueAt = null;
        long j = Long.MAX_VALUE;
        int size = this.A0D.size();
        int i = 0;
        while (true) {
            if (i < size) {
                IV nextTrackBundle = this.A0D.valueAt(i);
                C2887Io c2887Io = nextTrackBundle.A07;
                if (c2887Io.A0A) {
                    long nextDataOffset = c2887Io.A03;
                    String[] strArr = A0f;
                    if (strArr[3].length() == strArr[6].length()) {
                        break;
                    }
                    A0f[4] = "mIjUpcDFQdM2YkTgY6cnbvy";
                    if (nextDataOffset < j) {
                        j = c2887Io.A03;
                        ivValueAt = this.A0D.valueAt(i);
                    }
                }
                i++;
            } else {
                if (ivValueAt != null) {
                    int iA8f = (int) (j - interfaceC4003lN.A8f());
                    if (iA8f >= 0) {
                        interfaceC4003lN.AJJ(iA8f);
                        ivValueAt.A07.A05(interfaceC4003lN);
                        return;
                    }
                    throw new C24822i(A0B(325, 39, 126));
                }
                if (A0f[4].length() == 23) {
                    A0f[0] = "NbtoUSPOiQE3wq0";
                    this.A02 = 3;
                    return;
                }
            }
        }
        throw new RuntimeException();
    }

    private void A0P(C3975kj c3975kj) throws C24822i {
        if (((II) c3975kj).A00 == 1836019574) {
            A0R(c3975kj);
        } else if (((II) c3975kj).A00 == 1836019558) {
            A0Q(c3975kj);
        } else {
            if (this.A0X.isEmpty()) {
                return;
            }
            this.A0X.peek().A08(c3975kj);
        }
    }

    private void A0Q(C3975kj c3975kj) throws C24822i {
        A0S(c3975kj, this.A0D, this.A0M, this.A0d, this.A0c);
        DrmInitData drmInitDataA05 = this.A0N != null ? null : A05(c3975kj.A02);
        if (drmInitDataA05 != null) {
            int i = this.A0D.size();
            for (int trackCount = 0; trackCount < i; trackCount++) {
                this.A0D.valueAt(trackCount).A07(drmInitDataA05);
            }
        }
        if (this.A0B != -9223372036854775807L) {
            int size = this.A0D.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.A0D.valueAt(i2).A06(this.A0B);
            }
            this.A0B = -9223372036854775807L;
        }
    }

    public static void A0S(C3975kj c3975kj, SparseArray<IV> sparseArray, int i, byte[] bArr, boolean z) throws C24822i {
        int size = c3975kj.A01.size();
        for (int i2 = 0; i2 < size; i2++) {
            C3975kj child = c3975kj.A01.get(i2);
            int i3 = ((II) child).A00;
            if (i3 == 1953653094) {
                boolean z2 = true;
                if (size <= 1 || !z) {
                    z2 = false;
                }
                A0T(child, sparseArray, i, bArr, z2);
            }
        }
    }

    public static void A0U(C3975kj c3975kj, IV iv, long j, int i) {
        int i2 = 0;
        int i3 = 0;
        List<C3974ki> list = c3975kj.A02;
        int size = list.size();
        int i4 = 0;
        while (true) {
            String[] strArr = A0f;
            if (strArr[1].charAt(23) != strArr[5].charAt(23)) {
                throw new RuntimeException();
            }
            A0f[0] = "3b9EJYgpciD07do";
            if (i4 < size) {
                C3974ki c3974ki = list.get(i4);
                if (((II) c3974ki).A00 == 1953658222) {
                    C4J trunData = c3974ki.A00;
                    trunData.A0f(12);
                    int iA0L = trunData.A0L();
                    if (iA0L > 0) {
                        i3 += iA0L;
                        i2++;
                    }
                }
                i4++;
            } else {
                iv.A02 = 0;
                iv.A00 = 0;
                iv.A01 = 0;
                iv.A07.A03(i2, i3);
                int i5 = 0;
                int trunStartPosition = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    C3974ki c3974ki2 = list.get(i6);
                    if (((II) c3974ki2).A00 == 1953658222) {
                        trunStartPosition = A00(iv, i5, j, i, c3974ki2.A00, trunStartPosition);
                        i5++;
                    }
                }
                return;
            }
        }
    }

    private void A0V(C3974ki c3974ki, InterfaceC4003lN interfaceC4003lN) throws C24822i {
        Uri uriA9H;
        if (!this.A0X.isEmpty()) {
            this.A0X.peek().A09(c3974ki);
            return;
        }
        if (((II) c3974ki).A00 == 1936286840) {
            Pair<Long, C4008lT> pairA04 = A04(c3974ki.A00, interfaceC4003lN.A8f());
            this.A0C = ((Long) pairA04.first).longValue();
            this.A0F.AIN((InterfaceC2844Gw) pairA04.second);
            if (A0f[2].length() != 2) {
                throw new RuntimeException();
            }
            A0f[2] = "jw";
            this.A0H = true;
            return;
        }
        if (((II) c3974ki).A00 != 1701671783 || (uriA9H = interfaceC4003lN.A9H()) == null) {
            return;
        }
        A0I(c3974ki.A00, uriA9H);
    }

    public static boolean A0X(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    public static boolean A0Y(int i) {
        if (i != 1751411826 && i != 1835296868 && i != 1836476516 && i != 1936286840 && i != 1937011556 && i != 1952867444 && i != 1952868452 && i != 1953196132 && i != 1953654136 && i != 1953658222 && i != 1886614376) {
            if (A0f[0].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A0f;
            strArr[1] = "pufslWDHGkolcxIdleA53YlHTmcCni23";
            strArr[5] = "pxTVwd0BvZHkKJbeu8mcyfUHnPvesqsQ";
            if (i != 1935763834 && i != 1935763823 && i != 1936027235 && i != 1970628964 && i != 1935828848 && i != 1936158820 && i != 1701606260 && i != 1835362404 && i != 1701671783) {
                return false;
            }
        }
        return true;
    }

    private boolean A0Z(InterfaceC4003lN interfaceC4003lN) throws IOException {
        if (this.A00 == 0) {
            if (!interfaceC4003lN.AGh(this.A0O.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0O.A0f(0);
            this.A07 = this.A0O.A0Q();
            this.A01 = this.A0O.A0C();
        }
        if (this.A07 == 1) {
            interfaceC4003lN.readFully(this.A0O.A00, 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0O.A0R();
        } else if (this.A07 == 0) {
            long jA8G = interfaceC4003lN.A8G();
            if (jA8G == -1 && !this.A0X.isEmpty()) {
                jA8G = this.A0X.peek().A00;
            }
            if (jA8G != -1) {
                long jA8f = jA8G - interfaceC4003lN.A8f();
                int trackCount = this.A00;
                this.A07 = jA8f + ((long) trackCount);
            }
        }
        if (this.A07 >= this.A00) {
            long jA8f2 = interfaceC4003lN.A8f() - ((long) this.A00);
            if (this.A01 == 1836019558) {
                int size = this.A0D.size();
                for (int i = 0; i < size; i++) {
                    C2887Io c2887Io = this.A0D.valueAt(i).A07;
                    c2887Io.A02 = jA8f2;
                    c2887Io.A03 = jA8f2;
                    c2887Io.A04 = jA8f2;
                }
            }
            if (this.A01 == 1835295092) {
                this.A0G = null;
                this.A09 = this.A07 + jA8f2;
                if (!this.A0H) {
                    this.A0F.AIN(new C3998lI(this.A08, jA8f2));
                    this.A0H = true;
                }
                this.A02 = 2;
                return true;
            }
            boolean zA0X = A0X(this.A01);
            String[] strArr = A0f;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A0f[7] = "BTpsgrbOJA5y808qoKaZGmPima83kMX9";
            if (zA0X) {
                long jA8f3 = (interfaceC4003lN.A8f() + this.A07) - 8;
                this.A0X.push(new C3975kj(this.A01, jA8f3));
                if (this.A07 == this.A00) {
                    A0G(jA8f3);
                } else {
                    A0C();
                }
            } else if (A0Y(this.A01)) {
                if (this.A00 != 8) {
                    throw new C24822i(A0B(208, 51, 94));
                }
                if (this.A07 <= SieveCacheKt.NodeLinkMask) {
                    this.A0E = new C4J((int) this.A07);
                    System.arraycopy(this.A0O.A00, 0, this.A0E.A00, 0, 8);
                    this.A02 = 1;
                } else {
                    throw new C24822i(A0B(259, 49, 17));
                }
            } else if (this.A07 <= SieveCacheKt.NodeLinkMask) {
                this.A0E = null;
                this.A02 = 1;
            } else {
                throw new C24822i(A0B(497, 53, 12));
            }
            return true;
        }
        throw new C24822i(A0B(2, 48, 125));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02bb  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0a(InterfaceC4003lN interfaceC4003lN) throws IOException {
        C2886In c2886InA00;
        int iAI5;
        int i = 4;
        int i2 = 1;
        int i3 = 0;
        if (this.A02 == 3) {
            if (this.A0G == null) {
                IV ivA07 = A07(this.A0D);
                if (ivA07 == null) {
                    int iA8f = (int) (this.A09 - interfaceC4003lN.A8f());
                    if (A0f[0].length() == 15) {
                        A0f[4] = "i1YiOY4gD0FAVv8vBgekv9L";
                        if (iA8f >= 0) {
                            interfaceC4003lN.AJJ(iA8f);
                            A0C();
                            return false;
                        }
                        throw new C24822i(A0B(364, 35, 87));
                    }
                } else {
                    int iA8f2 = (int) (ivA07.A07.A0E[ivA07.A02] - interfaceC4003lN.A8f());
                    if (iA8f2 < 0) {
                        AnonymousClass44.A07(A0B(128, 22, 77), A0B(150, 40, 19));
                        iA8f2 = 0;
                    }
                    interfaceC4003lN.AJJ(iA8f2);
                    this.A0G = ivA07;
                }
            }
            this.A06 = this.A0G.A07.A0B[this.A0G.A01];
            if (this.A0G.A01 < this.A0G.A03) {
                interfaceC4003lN.AJJ(this.A06);
                if (A0f[4].length() != 23) {
                    this.A0G.A02();
                    if (!this.A0G.A09()) {
                        this.A0G = null;
                    }
                } else {
                    A0f[0] = "A3KFlo0OZ1vz3cN";
                    this.A0G.A02();
                    if (!this.A0G.A09()) {
                    }
                }
                this.A02 = 3;
                return true;
            }
            if (this.A0G.A05.A02 == 1) {
                this.A06 -= 8;
                interfaceC4003lN.AJJ(8);
            }
            this.A04 = this.A0G.A04();
            this.A06 += this.A04;
            this.A02 = 4;
            this.A05 = 0;
            C2887Io c2887Io = this.A0G.A07;
            C2885Im c2885Im = this.A0G.A05;
            H1 h1 = this.A0G.A06;
            int i4 = this.A0G.A01;
            long jA00 = c2887Io.A00(i4);
            if (this.A0T != null) {
            }
            int i5 = c2885Im.A01;
            if (A0f[0].length() == 15) {
            }
        } else {
            C2887Io c2887Io2 = this.A0G.A07;
            C2885Im c2885Im2 = this.A0G.A05;
            H1 h12 = this.A0G.A06;
            int i42 = this.A0G.A01;
            long jA002 = c2887Io2.A00(i42);
            if (this.A0T != null) {
                jA002 = this.A0T.A05(jA002);
            }
            int i52 = c2885Im2.A01;
            if (A0f[0].length() == 15) {
                if (i52 != 0) {
                    byte[] bArr = this.A0Q.A00;
                    bArr[0] = 0;
                    bArr[1] = 0;
                    bArr[2] = 0;
                    int i6 = c2885Im2.A01 + 1;
                    int i7 = 4 - c2885Im2.A01;
                    while (this.A04 < this.A06) {
                        if (this.A05 == 0) {
                            interfaceC4003lN.readFully(bArr, i7, i6);
                            this.A0Q.A0f(i3);
                            int iA0C = this.A0Q.A0C();
                            if (iA0C >= i2) {
                                this.A05 = iA0C - 1;
                                this.A0R.A0f(i3);
                                h12.AI7(this.A0R, i);
                                h12.AI7(this.A0Q, i2);
                                this.A0J = this.A0K.length > 0 && AbstractC2838Gq.A0I(c2885Im2.A07.A0W, bArr[i]);
                                this.A04 += 5;
                                if (A0f[2].length() != 2) {
                                    throw new RuntimeException();
                                }
                                String[] strArr = A0f;
                                strArr[3] = "rGJs1bdDcV9vWCpHaV2ADCTyGiB9Xi";
                                strArr[6] = "SO50y9aywvhjzs541";
                                this.A06 += i7;
                                i2 = 1;
                            } else {
                                throw new C24822i(A0B(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 18, 94));
                            }
                        } else {
                            if (this.A0J) {
                                this.A0P.A0d(this.A05);
                                interfaceC4003lN.readFully(this.A0P.A00, i3, this.A05);
                                h12.AI7(this.A0P, this.A05);
                                iAI5 = this.A05;
                                int iA02 = AbstractC2838Gq.A02(this.A0P.A00, this.A0P.A0A());
                                this.A0P.A0f(A0B(756, 10, 83).equals(c2885Im2.A07.A0W) ? 1 : 0);
                                this.A0P.A0e(iA02);
                                JG.A03(jA002, this.A0P, this.A0K);
                            } else {
                                iAI5 = h12.AI5(interfaceC4003lN, this.A05, false);
                            }
                            this.A04 += iAI5;
                            this.A05 -= iAI5;
                            i = 4;
                            i2 = 1;
                            i3 = 0;
                        }
                    }
                } else {
                    if (this.A0I) {
                        GI.A07(this.A06, this.A0S);
                        int iA0A = this.A0S.A0A();
                        h12.AI7(this.A0S, iA0A);
                        this.A06 += iA0A;
                        this.A04 += iA0A;
                        this.A0I = false;
                    }
                    while (this.A04 < this.A06) {
                        int i8 = this.A06 - this.A04;
                        if (A0f[4].length() != 23) {
                            break;
                        }
                        A0f[4] = "4fzpRPid5Z3e8Rz7esUDMjQ";
                        this.A04 += h12.AI5(interfaceC4003lN, i8, false);
                    }
                }
                boolean z = c2887Io2.A0G[i42];
                C2847Gz c2847Gz = null;
                c2886InA00 = this.A0G.A00();
                ?? r11 = z;
                if (c2886InA00 != null) {
                    int i9 = (z ? 1 : 0) | 1073741824;
                    c2847Gz = c2886InA00.A01;
                    r11 = i9;
                }
                int i10 = r11;
                if (this.A0G != null) {
                    i10 = r11;
                    if (this.A0G.A05 != null) {
                        i10 = r11;
                        if (this.A0G.A05.A07 != null) {
                            String str = this.A0G.A05.A07.A0W;
                            String[] strArr2 = A0f;
                            if (strArr2[3].length() != strArr2[6].length()) {
                                A0f[2] = "aG";
                                i10 = r11;
                                if (str == A0B(735, 21, 64)) {
                                    i10 = (r11 == true ? 1 : 0) | true;
                                }
                            }
                        }
                    }
                }
                long j = jA002;
                h12.AIA(jA002, i10, this.A06, 0, c2847Gz);
                this.A0A = j;
                A0F(j);
                if (!this.A0G.A09()) {
                    String[] strArr3 = A0f;
                    if (strArr3[1].charAt(23) != strArr3[5].charAt(23)) {
                        this.A0G = null;
                    } else {
                        String[] strArr4 = A0f;
                        strArr4[1] = "si2y9gsn9mC0ma4HRQ4DLaiHkSELP0XP";
                        strArr4[5] = "aeCrUYztm6cMo33HVXFI6qvHQZYHBxKr";
                        this.A0G = null;
                    }
                }
                this.A02 = 3;
                return true;
            }
            String[] strArr5 = A0f;
            strArr5[1] = "1reQ2pcS16Hgv6ya8EYaKcYHA8e9gTqM";
            strArr5[5] = "zXUoCiVQDhh6v7GYUtROZrCHyvEA77y8";
            if (i52 != 0) {
            }
            boolean z2 = c2887Io2.A0G[i42];
            C2847Gz c2847Gz2 = null;
            c2886InA00 = this.A0G.A00();
            ?? r112 = z2;
            if (c2886InA00 != null) {
            }
            int i102 = r112;
            if (this.A0G != null) {
            }
            long j2 = jA002;
            h12.AIA(jA002, i102, this.A06, 0, c2847Gz2);
            this.A0A = j2;
            A0F(j2);
            if (!this.A0G.A09()) {
            }
            this.A02 = 3;
            return true;
        }
        throw new RuntimeException();
    }

    public static /* synthetic */ GX[] A0b() {
        return new GX[]{new C3967kb()};
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AA4(GY gy) {
        this.A0F = gy;
        if (this.A0W != null) {
            IV iv = new IV(gy.AJh(0, this.A0W.A03));
            iv.A08(this.A0W, new IP(0, 0, 0, 0));
            this.A0D.put(0, iv);
            A0D();
            this.A0F.A6G();
        }
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final int AGb(InterfaceC4003lN interfaceC4003lN, C2841Gt c2841Gt) throws IOException {
        while (true) {
            int i = this.A02;
            if (A0f[0].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A0f;
            strArr[3] = "yYIiClYY3RZS73RDJ5vLPk2bDdZFXU";
            strArr[6] = "bGm4sUzBrXbQjG5ES";
            switch (i) {
                case 0:
                    if (!A0Z(interfaceC4003lN)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    A0N(interfaceC4003lN);
                    break;
                case 2:
                    A0O(interfaceC4003lN);
                    break;
                default:
                    if (A0a(interfaceC4003lN)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AGr() {
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AIM(long j, long j2) {
        int size = this.A0D.size();
        for (int i = 0; i < size; i++) {
            this.A0D.valueAt(i).A05();
        }
        this.A0Y.clear();
        this.A03 = 0;
        this.A0B = j2;
        this.A0X.clear();
        this.A0I = false;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final boolean AJL(InterfaceC4003lN interfaceC4003lN) throws IOException {
        return AbstractC2883Ik.A01(interfaceC4003lN);
    }
}
