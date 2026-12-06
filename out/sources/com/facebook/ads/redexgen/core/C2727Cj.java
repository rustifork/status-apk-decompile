package com.facebook.ads.redexgen.core;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2727Cj {
    public static String[] A07 = {"1TUPUvqjuckMieKxy618dXqeho2I2nXO", "1tw", "Rv8BHxt03y9lIrpcW4kHhbfWsqmFKBVK", "r8Px", "D2vXeeTjlCXB4Odv", "hN", "uuD40", "TpLNmCJV5wG1YwTXf3toM93vl9iWeWk7"};
    public long A00;
    public C4056mG A01;
    public C4056mG A02;
    public C4056mG A03;
    public final int A04;
    public final C4J A05 = new C4J(32);
    public final EO A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4056mG A04(C4056mG c4056mG, C4136nY c4136nY, C2729Cl c2729Cl, C4J c4j) {
        int iA0M;
        long j = c2729Cl.A01;
        c4j.A0d(1);
        C4056mG c4056mGA03 = A03(c4056mG, j, c4j.A0l(), 1);
        long j2 = j + 1;
        byte b = c4j.A0l()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        C5N c5n = c4136nY.A05;
        if (c5n.A04 == null) {
            c5n.A04 = new byte[16];
        } else {
            Arrays.fill(c5n.A04, (byte) 0);
        }
        C4056mG c4056mGA032 = A03(c4056mGA03, j2, c5n.A04, i);
        long j3 = j2 + ((long) i);
        if (z) {
            c4j.A0d(2);
            c4056mGA032 = A03(c4056mGA032, j3, c4j.A0l(), 2);
            j3 += 2;
            iA0M = c4j.A0M();
        } else {
            iA0M = 1;
            if (A07[7].charAt(5) == 'i') {
                throw new RuntimeException();
            }
            A07[7] = "Hpyz1f8ALnZx1iP9R6alck8MxH3P54oK";
        }
        int[] iArr = c5n.A06;
        if (iArr == null || iArr.length < iA0M) {
            iArr = new int[iA0M];
        }
        int[] iArr2 = c5n.A07;
        if (iArr2 == null || iArr2.length < iA0M) {
            iArr2 = new int[iA0M];
        }
        if (z) {
            int i2 = iA0M * 6;
            c4j.A0d(i2);
            c4056mGA032 = A03(c4056mGA032, j3, c4j.A0l(), i2);
            j3 += (long) i2;
            c4j.A0f(0);
            for (int i3 = 0; i3 < iA0M; i3++) {
                iArr[i3] = c4j.A0M();
                iArr2[i3] = c4j.A0L();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c2729Cl.A00 - ((int) (j3 - c2729Cl.A01));
        }
        C2847Gz c2847Gz = (C2847Gz) AbstractC25264a.A0f(c2729Cl.A02);
        c5n.A02(iA0M, iArr, iArr2, c2847Gz.A03, c5n.A04, c2847Gz.A01, c2847Gz.A02, c2847Gz.A00);
        int i4 = (int) (j3 - c2729Cl.A01);
        c2729Cl.A01 += (long) i4;
        if (A07[0].charAt(1) == 'T') {
            A07[0] = "nTpP9ibfF3cbwjVbkTA4UIhNPpZui5fl";
            c2729Cl.A00 -= i4;
            return c4056mGA032;
        }
        String[] strArr = A07;
        strArr[3] = "b8i1";
        strArr[6] = "bRWrT";
        c2729Cl.A00 -= i4;
        return c4056mGA032;
    }

    public C2727Cj(EO eo) {
        this.A06 = eo;
        this.A04 = eo.A8A();
        this.A01 = new C4056mG(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
    }

    private int A00(int i) {
        if (this.A03.A03 == null) {
            this.A03.A03(this.A06.A41(), new C4056mG(this.A03.A00, this.A04));
        }
        return Math.min(i, (int) (this.A03.A00 - this.A00));
    }

    public static C4056mG A01(C4056mG c4056mG, long j) {
        while (j >= c4056mG.A00) {
            c4056mG = c4056mG.A02;
        }
        return c4056mG;
    }

    public static C4056mG A02(C4056mG c4056mG, long j, ByteBuffer byteBuffer, int i) {
        C4056mG c4056mGA01 = A01(c4056mG, j);
        while (i > 0) {
            int remaining = (int) (c4056mGA01.A00 - j);
            int iMin = Math.min(i, remaining);
            byte[] bArr = c4056mGA01.A03.A01;
            int remaining2 = c4056mGA01.A00(j);
            byteBuffer.put(bArr, remaining2, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == c4056mGA01.A00) {
                c4056mGA01 = c4056mGA01.A02;
            }
        }
        return c4056mGA01;
    }

    public static C4056mG A03(C4056mG c4056mG, long j, byte[] bArr, int i) {
        C4056mG c4056mGA01 = A01(c4056mG, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (c4056mGA01.A00 - j));
            byte[] bArr2 = c4056mGA01.A03.A01;
            int toCopy = c4056mGA01.A00(j);
            int remaining = i - i2;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == c4056mGA01.A00) {
                c4056mGA01 = c4056mGA01.A02;
            }
        }
        return c4056mGA01;
    }

    public static C4056mG A05(C4056mG c4056mG, C4136nY c4136nY, C2729Cl c2729Cl, C4J c4j) {
        if (c4136nY.A0E()) {
            c4056mG = A04(c4056mG, c4136nY, c2729Cl, c4j);
        }
        if (c4136nY.A03()) {
            c4j.A0d(4);
            C4056mG c4056mGA03 = A03(c4056mG, c2729Cl.A01, c4j.A0l(), 4);
            int iA0L = c4j.A0L();
            c2729Cl.A01 += 4;
            c2729Cl.A00 -= 4;
            c4136nY.A0C(iA0L);
            C4056mG c4056mGA02 = A02(c4056mGA03, c2729Cl.A01, c4136nY.A02, iA0L);
            c2729Cl.A01 += (long) iA0L;
            c2729Cl.A00 -= iA0L;
            c4136nY.A0D(c2729Cl.A00);
            return A02(c4056mGA02, c2729Cl.A01, c4136nY.A03, c2729Cl.A00);
        }
        c4136nY.A0C(c2729Cl.A00);
        return A02(c4056mG, c2729Cl.A01, c4136nY.A02, c2729Cl.A00);
    }

    private void A06(int i) {
        this.A00 += (long) i;
        if (this.A00 == this.A03.A00) {
            this.A03 = this.A03.A02;
        }
    }

    private void A07(C4056mG c4056mG) {
        if (c4056mG.A03 == null) {
            return;
        }
        this.A06.AGu(c4056mG);
        c4056mG.A01();
    }

    public final int A08(AnonymousClass20 anonymousClass20, int i, boolean z) throws IOException {
        int i2 = anonymousClass20.read(this.A03.A03.A01, this.A03.A00(this.A00), A00(i));
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A06(i2);
        return i2;
    }

    public final long A09() {
        return this.A00;
    }

    public final void A0A() {
        A07(this.A01);
        this.A01.A02(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
        this.A00 = 0L;
        this.A06.AJi();
    }

    public final void A0B() {
        this.A02 = this.A01;
    }

    public final void A0C(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A01.A00) {
            this.A06.AGt(this.A01.A03);
            this.A01 = this.A01.A01();
        }
        long j2 = this.A02.A01;
        long j3 = this.A01.A01;
        String[] strArr = A07;
        if (strArr[3].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[3] = "kTcq";
        strArr2[6] = "Dj6YZ";
        if (j2 < j3) {
            this.A02 = this.A01;
        }
    }

    public final void A0D(C4J c4j, int i) {
        while (i > 0) {
            int iA00 = A00(i);
            byte[] bArr = this.A03.A03.A01;
            int bytesAppended = this.A03.A00(this.A00);
            c4j.A0k(bArr, bytesAppended, iA00);
            i -= iA00;
            A06(iA00);
        }
    }

    public final void A0E(C4136nY c4136nY, C2729Cl c2729Cl) {
        A05(this.A02, c4136nY, c2729Cl, this.A05);
    }

    public final void A0F(C4136nY c4136nY, C2729Cl c2729Cl) {
        this.A02 = A05(this.A02, c4136nY, c2729Cl, this.A05);
    }
}
