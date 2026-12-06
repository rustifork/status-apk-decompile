package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.וּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1196 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final Charset f3581 = Charset.forName(StringFog.decrypt("XhglWSI=\n", "C0xjdBorAMo=\n"));

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static byte[] m11283(byte[] bArr, C1208 c1208, C1112 c1112) {
        if (bArr.length < 29) {
            throw new IllegalArgumentException(AbstractC1169.m11281("ylXMm3O+\n", "6je17xbNkxM=\n", new StringBuilder().append(StringFog.decrypt("/6me+G6aJX2NuILnIYc+d9+416g=\n", "rcztiAH0Vhg=\n")).append(bArr.length)));
        }
        int i = (bArr[0] & 255) + 1;
        if (i > bArr.length) {
            throw new IllegalArgumentException(StringFog.decrypt("mXybiark7bHrbZqMq+n/oK59yJixqvC7pXqN\n", "yxno+cWKntQ=\n"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, i);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i, bArr.length);
        if (bArrCopyOfRange2.length < 16) {
            throw new IllegalArgumentException(StringFog.decrypt("gLVPLDoHu0rypE4pOwqpW7e0HD0hSatGorhZLiEMsFs=\n", "0tA8XFVpyC8=\n"));
        }
        c1112.getClass();
        byte[] bArr2 = C1112.f3274;
        byte[] bArr3 = new byte[bArr2.length + 3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        bArr3[bArr2.length] = (byte) 0;
        bArr3[bArr2.length + 1] = (byte) 1;
        bArr3[bArr2.length + 2] = (byte) 2;
        return c1112.m11227(c1112.m11226(c1208.f3691, bArrCopyOfRange, bArr3), bArrCopyOfRange, bArrCopyOfRange2, c1208.f3692.getBytes(f3581));
    }
}
