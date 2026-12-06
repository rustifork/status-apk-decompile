package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.וֹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1208 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final long f3690;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final byte[] f3691;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f3692;

    public C1208(String str, byte[] bArr, long j) {
        this.f3692 = str;
        this.f3691 = bArr;
        this.f3690 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1208) {
            return this.f3692.equals(((C1208) obj).f3692);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3692.hashCode();
    }

    public final String toString() {
        return StringFog.decrypt("zpic6SqYWn/5jp71IIVVXvmMmPk8n2dIodo=\n", "nP3tnE/rLiw=\n") + this.f3692 + '\'' + StringFog.decrypt("LIJrRTEqqSY=\n", "AKIAIEhjzRs=\n") + 1 + StringFog.decrypt("EfUOGl/xUT5PuEM=\n", "PdV+dj6FN1E=\n") + 2 + StringFog.decrypt("v97uibvL0Aj3v/m2rZc=\n", "k/6N+96qpG0=\n") + this.f3690 + AbstractJsonLexerKt.END_OBJ;
    }
}
