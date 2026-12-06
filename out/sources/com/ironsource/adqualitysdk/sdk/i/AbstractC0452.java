package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɬ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0452 {
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static byte[] m10886(byte[] bArr) throws IOException {
        int i;
        if (bArr.length == 0) {
            return bArr;
        }
        if (bArr.length < 4) {
            throw new IOException(StringFog.decrypt("mcBTadklTzmS1Vt92SFBL97JUnaLIQ40kZpZeIsnV2CfmlZ8lzJaKN7OSHiQOUsy\n", "/ro6GflVLkA=\n"));
        }
        int length = bArr.length;
        long j = (((long) bArr[length - 4]) & 255) | ((((long) bArr[length - 3]) & 255) << 8) | ((((long) bArr[length - 2]) & 255) << 16) | ((255 & ((long) bArr[length - 1])) << 24);
        if (j > 67108864) {
            throw new IOException(AbstractC1169.m11281("e9+wTbd1\n", "W73JOdIG/hk=\n", new StringBuilder().append(StringFog.decrypt("sz+ylIkuB/WzMbPE3TAD8rggqcTALxL3tTCojcsuB6H0\n", "1EXb5KlCYps=\n")).append(j)));
        }
        int i2 = (int) j;
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        try {
            byte[] bArr2 = new byte[i2];
            int i3 = 0;
            while (i3 < i2 && (i = gZIPInputStream.read(bArr2, i3, i2 - i3)) != -1) {
                i3 += i;
            }
            if (i3 < i2 || gZIPInputStream.read() != -1) {
                throw new IOException(StringFog.decrypt("dUUi4gLIHsJ+UCr2AtwQ3mEfJf1WmBLaZlwjskvMDJt+WiX1VtBfz2BeIv5Hyl+T\n", "Ej9LkiK4f7s=\n") + i3 + StringFog.decrypt("elIbYw==\n", "Wj19QzzDN7Q=\n") + i2 + StringFog.decrypt("wbKzbRO83g==\n", "4dDKGXbP9yI=\n"));
            }
            gZIPInputStream.close();
            return bArr2;
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static byte[] m10887(byte[] bArr) throws IOException {
        if (bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
