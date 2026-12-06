package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵄ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1012 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List f2932;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean f2933;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean f2934;

    public C1012(boolean z, boolean z2, ArrayList arrayList) {
        this.f2934 = z;
        this.f2933 = z2;
        this.f2932 = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1012.class != obj.getClass()) {
            return false;
        }
        C1012 c1012 = (C1012) obj;
        if (this.f2934 == c1012.f2934 && this.f2933 == c1012.f2933) {
            return this.f2932.equals(c1012.f2932);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2932.hashCode() + ((((this.f2934 ? 1 : 0) * 31) + (this.f2933 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("OR1SnsaQS+QIBlSF7Kda8h4eSZHrhm3uBAZYjr8=\n", "a3I96oL1P4E=\n") + this.f2934 + StringFog.decrypt("MBkj+SD0pGV9TSX4WA==\n", "HDlKimWZ0Qk=\n") + this.f2933 + StringFog.decrypt("SAblzsC2l8IXGw==\n", "ZCaWp6fY9q4=\n") + this.f2932 + AbstractJsonLexerKt.END_OBJ;
    }
}
