package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʄ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0462 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] f996;

    public C0462(byte[] bArr) {
        this.f996 = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0462) {
            return Arrays.equals(this.f996, ((C0462) obj).f996);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f996);
    }

    public final String toString() {
        return StringFog.decrypt("HYETN4Yb2OMwkAkwvQ7D8y6QFyugKcLiNLATNOk=\n", "XORyU9R+q5Y=\n") + Arrays.toString(this.f996) + AbstractJsonLexerKt.END_OBJ;
    }
}
