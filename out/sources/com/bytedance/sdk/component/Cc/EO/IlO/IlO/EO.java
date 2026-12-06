package com.bytedance.sdk.component.Cc.EO.IlO.IlO;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
class EO implements Closeable {
    private int Cc;
    private byte[] EO;
    private final InputStream IlO;
    private final Charset MY;
    private int tV;

    public EO(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public EO(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(tV.IlO)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.IlO = inputStream;
        this.MY = charset;
        this.EO = new byte[i];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.IlO) {
            if (this.EO != null) {
                this.EO = null;
                this.IlO.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String IlO() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.IlO) {
            if (this.EO == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.tV >= this.Cc) {
                EO();
            }
            for (int i3 = this.tV; i3 != this.Cc; i3++) {
                byte[] bArr2 = this.EO;
                if (bArr2[i3] == 10) {
                    if (i3 != this.tV) {
                        i2 = i3 - 1;
                        if (bArr2[i2] != 13) {
                            i2 = i3;
                        }
                    }
                    byte[] bArr3 = this.EO;
                    int i4 = this.tV;
                    String str = new String(bArr3, i4, i2 - i4, this.MY.name());
                    this.tV = i3 + 1;
                    return str;
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.Cc - this.tV) + 80) { // from class: com.bytedance.sdk.component.Cc.EO.IlO.IlO.EO.1
                @Override // java.io.ByteArrayOutputStream
                public String toString() {
                    try {
                        return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, EO.this.MY.name());
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                }
            };
            loop1: while (true) {
                byte[] bArr4 = this.EO;
                int i5 = this.tV;
                byteArrayOutputStream.write(bArr4, i5, this.Cc - i5);
                this.Cc = -1;
                EO();
                i = this.tV;
                while (i != this.Cc) {
                    bArr = this.EO;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.tV;
            if (i != i6) {
                byteArrayOutputStream.write(bArr, i6, i - i6);
            }
            this.tV = i + 1;
            return byteArrayOutputStream.toString();
        }
    }

    public boolean MY() {
        return this.Cc == -1;
    }

    private void EO() throws IOException {
        InputStream inputStream = this.IlO;
        byte[] bArr = this.EO;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.tV = 0;
        this.Cc = i;
    }
}
