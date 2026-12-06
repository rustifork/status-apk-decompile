package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɜ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0444 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final byte[] f976;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] f977;

    public C0444(byte[] bArr, byte[] bArr2) {
        this.f977 = bArr;
        this.f976 = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0444)) {
            return false;
        }
        C0444 c0444 = (C0444) obj;
        return Arrays.equals(this.f977, c0444.f977) && Arrays.equals(this.f976, c0444.f976);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f976) + (Arrays.hashCode(this.f977) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("E2pVWljY60Q6UVhGZdzwVy1qT1ZD3O1AHX9EfUzJ/FZr\n", "Vho9PzW9mSU=\n") + Arrays.toString(this.f977) + StringFog.decrypt("bR17dlzy1UYKWHJBR+rZVnw=\n", "QT0LAz6evCU=\n") + Arrays.toString(this.f976) + AbstractJsonLexerKt.END_OBJ;
    }
}
