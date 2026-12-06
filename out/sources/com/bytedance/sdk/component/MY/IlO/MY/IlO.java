package com.bytedance.sdk.component.MY.IlO.MY;

import androidx.collection.SieveCacheKt;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
public final class IlO implements EO, MY, Cloneable, ByteChannel {
    private static final byte[] EO = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    Cc IlO;
    long MY;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public boolean IlO() {
        return this.MY == 0;
    }

    public byte MY() {
        if (this.MY == 0) {
            throw new IllegalStateException("size == 0");
        }
        Cc cc = this.IlO;
        int i = cc.MY;
        int i2 = cc.EO;
        int i3 = i + 1;
        byte b = cc.IlO[i];
        this.MY--;
        if (i3 == i2) {
            this.IlO = cc.MY();
            vCE.IlO(cc);
            return b;
        }
        cc.MY = i3;
        return b;
    }

    public String EO() {
        try {
            return IlO(this.MY, DmF.IlO);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String IlO(long j, Charset charset) throws EOFException {
        DmF.IlO(this.MY, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        Cc cc = this.IlO;
        if (((long) cc.MY) + j > cc.EO) {
            return new String(IlO(j), charset);
        }
        String str = new String(cc.IlO, cc.MY, (int) j, charset);
        cc.MY = (int) (((long) cc.MY) + j);
        this.MY -= j;
        if (cc.MY == cc.EO) {
            this.IlO = cc.MY();
            vCE.IlO(cc);
        }
        return str;
    }

    public byte[] IlO(long j) throws EOFException {
        DmF.IlO(this.MY, 0L, j);
        if (j > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        IlO(bArr);
        return bArr;
    }

    public void IlO(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iIlO = IlO(bArr, i, bArr.length - i);
            if (iIlO == -1) {
                throw new EOFException();
            }
            i += iIlO;
        }
    }

    public int IlO(byte[] bArr, int i, int i2) {
        DmF.IlO(bArr.length, i, i2);
        Cc cc = this.IlO;
        if (cc == null) {
            return -1;
        }
        int iMin = Math.min(i2, cc.EO - cc.MY);
        System.arraycopy(cc.IlO, cc.MY, bArr, i, iMin);
        cc.MY += iMin;
        this.MY -= (long) iMin;
        if (cc.MY == cc.EO) {
            this.IlO = cc.MY();
            vCE.IlO(cc);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Cc cc = this.IlO;
        if (cc == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), cc.EO - cc.MY);
        byteBuffer.put(cc.IlO, cc.MY, iMin);
        cc.MY += iMin;
        this.MY -= (long) iMin;
        if (cc.MY == cc.EO) {
            this.IlO = cc.MY();
            vCE.IlO(cc);
        }
        return iMin;
    }

    public IlO IlO(String str) {
        return IlO(str, 0, str.length());
    }

    public IlO IlO(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                Cc ccEO = EO(1);
                byte[] bArr = ccEO.IlO;
                int i3 = ccEO.EO - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = (i3 + i) - ccEO.EO;
                ccEO.EO += i5;
                this.MY += (long) i5;
            } else {
                if (cCharAt2 < 2048) {
                    MY((cCharAt2 >> 6) | 192);
                    MY((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    MY((cCharAt2 >> '\f') | 224);
                    MY(((cCharAt2 >> 6) & 63) | 128);
                    MY((cCharAt2 & '?') | 128);
                } else {
                    int i6 = i + 1;
                    char cCharAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        MY(63);
                        i = i6;
                    } else {
                        int i7 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        MY((i7 >> 18) | 240);
                        MY(((i7 >> 12) & 63) | 128);
                        MY(((i7 >> 6) & 63) | 128);
                        MY((i7 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public IlO IlO(int i) {
        if (i < 128) {
            MY(i);
            return this;
        }
        if (i < 2048) {
            MY((i >> 6) | 192);
            MY((i & 63) | 128);
            return this;
        }
        if (i >= 65536) {
            if (i <= 1114111) {
                MY((i >> 18) | 240);
                MY(((i >> 12) & 63) | 128);
                MY(((i >> 6) & 63) | 128);
                MY((i & 63) | 128);
                return this;
            }
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        if (i >= 55296 && i <= 57343) {
            MY(63);
            return this;
        }
        MY((i >> 12) | 224);
        MY(((i >> 6) & 63) | 128);
        MY((i & 63) | 128);
        return this;
    }

    public IlO IlO(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(DmF.IlO)) {
            return IlO(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return MY(bytes, 0, bytes.length);
    }

    public IlO MY(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        DmF.IlO(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Cc ccEO = EO(1);
            int iMin = Math.min(i3 - i, 8192 - ccEO.EO);
            System.arraycopy(bArr, i, ccEO.IlO, ccEO.EO, iMin);
            i += iMin;
            ccEO.EO += iMin;
        }
        this.MY += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Cc ccEO = EO(1);
            int iMin = Math.min(i, 8192 - ccEO.EO);
            byteBuffer.get(ccEO.IlO, ccEO.EO, iMin);
            i -= iMin;
            ccEO.EO += iMin;
        }
        this.MY += (long) iRemaining;
        return iRemaining;
    }

    public IlO MY(int i) {
        Cc ccEO = EO(1);
        byte[] bArr = ccEO.IlO;
        int i2 = ccEO.EO;
        ccEO.EO = i2 + 1;
        bArr[i2] = (byte) i;
        this.MY++;
        return this;
    }

    public IlO MY(long j) {
        if (j == 0) {
            return MY(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Cc ccEO = EO(iNumberOfTrailingZeros);
        byte[] bArr = ccEO.IlO;
        int i = ccEO.EO;
        for (int i2 = (ccEO.EO + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = EO[(int) (15 & j)];
            j >>>= 4;
        }
        ccEO.EO += iNumberOfTrailingZeros;
        this.MY += (long) iNumberOfTrailingZeros;
        return this;
    }

    Cc EO(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        Cc cc = this.IlO;
        if (cc == null) {
            Cc ccIlO = vCE.IlO();
            this.IlO = ccIlO;
            ccIlO.Bc = ccIlO;
            ccIlO.vCE = ccIlO;
            return ccIlO;
        }
        Cc cc2 = cc.Bc;
        return (cc2.EO + i > 8192 || !cc2.Cc) ? cc2.IlO(vCE.IlO()) : cc2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IlO)) {
            return false;
        }
        IlO ilO = (IlO) obj;
        long j = this.MY;
        if (j != ilO.MY) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        Cc cc = this.IlO;
        Cc cc2 = ilO.IlO;
        int i = cc.MY;
        int i2 = cc2.MY;
        while (j2 < this.MY) {
            long jMin = Math.min(cc.EO - i, cc2.EO - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (cc.IlO[i] != cc2.IlO[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == cc.EO) {
                cc = cc.vCE;
                i = cc.MY;
            }
            if (i2 == cc2.EO) {
                cc2 = cc2.vCE;
                i2 = cc2.MY;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        Cc cc = this.IlO;
        if (cc == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = cc.EO;
            for (int i3 = cc.MY; i3 < i2; i3++) {
                i = (i * 31) + cc.IlO[i3];
            }
            cc = cc.vCE;
        } while (cc != this.IlO);
        return i;
    }

    public String toString() {
        return Cc().toString();
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public IlO clone() {
        IlO ilO = new IlO();
        if (this.MY == 0) {
            return ilO;
        }
        Cc ccIlO = this.IlO.IlO();
        ilO.IlO = ccIlO;
        ccIlO.Bc = ccIlO;
        ccIlO.vCE = ccIlO;
        Cc cc = this.IlO;
        while (true) {
            cc = cc.vCE;
            if (cc != this.IlO) {
                ilO.IlO.Bc.IlO(cc.IlO());
            } else {
                ilO.MY = this.MY;
                return ilO;
            }
        }
    }

    public final tV Cc() {
        long j = this.MY;
        if (j > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.MY);
        }
        return tV((int) j);
    }

    public final tV tV(int i) {
        if (i == 0) {
            return tV.EO;
        }
        return new Bc(this, i);
    }
}
