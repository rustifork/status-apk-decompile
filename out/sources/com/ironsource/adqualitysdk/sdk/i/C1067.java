package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ṟ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1067 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] f3137;

    public C1067(byte[] bArr) {
        if (bArr.length != 65) {
            throw new IllegalArgumentException(StringFog.decrypt("3ADIxEGGst7pDIrFXZbmle4Qip4dxfDM+BDZiACQ/NbjGNraTZbh0OhV+e1r1LuZrBLF3Ag=\n", "jHWqqCjlkrU=\n") + Integer.valueOf(bArr.length));
        }
        if (bArr[0] != 4) {
            throw new IllegalArgumentException(StringFog.decrypt("CMb9dvYF/vA9yr936hWquyvH/mjrRqnyLNu/KudW6rtwxvF58Auu6T3A7H/7Rq70Md3rMw==\n", "WLOfGp9m3ps=\n"));
        }
        this.f3137 = Arrays.copyOf(bArr, bArr.length);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1067)) {
            return false;
        }
        C1067 c1067 = (C1067) obj;
        c1067.getClass();
        return Arrays.equals(this.f3137, c1067.f3137);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3137) + 31;
    }

    public final String toString() {
        return StringFog.decrypt("IEVKU8jDVfUOWXpkkA==\n", "ayAzAK23Lp4=\n") + 1 + StringFog.decrypt("swnzYZiZmwTUTPpWg4GXFKI=\n", "nymDFPr18mc=\n") + Arrays.toString(this.f3137) + AbstractJsonLexerKt.END_OBJ;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] m11172() {
        byte[] bArr = this.f3137;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1067 m11171(String str) {
        if (str.startsWith(StringFog.decrypt("FxE=\n", "J2kyAS35GnU=\n")) || str.startsWith(StringFog.decrypt("auk=\n", "WrHslWbzdrc=\n"))) {
            str = str.substring(2);
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException(StringFog.decrypt("1o7D9YESeK/wjJu4hxV+5vaKzbDSA3yj8MvXsJwBfq4=\n", "nuu71fJmCsY=\n"));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return new C1067(bArr);
    }
}
