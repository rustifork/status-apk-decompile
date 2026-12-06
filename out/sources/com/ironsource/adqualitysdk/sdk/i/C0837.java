package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0837 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List f2281;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean f2282;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean f2283;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean f2284;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean f2285;

    public C0837(boolean z, boolean z2, boolean z3, boolean z4, ArrayList arrayList) {
        this.f2285 = z;
        this.f2284 = z2;
        this.f2283 = z3;
        this.f2282 = z4;
        this.f2281 = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0837.class != obj.getClass()) {
            return false;
        }
        C0837 c0837 = (C0837) obj;
        if (this.f2285 == c0837.f2285 && this.f2284 == c0837.f2284 && this.f2283 == c0837.f2283 && this.f2282 == c0837.f2282) {
            return this.f2281.equals(c0837.f2281);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2281.hashCode() + ((((((((this.f2285 ? 1 : 0) * 31) + (this.f2284 ? 1 : 0)) * 31) + (this.f2283 ? 1 : 0)) * 31) + (this.f2282 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("df4YZuszQ+VS5Apm8ClA0lnjHn7tPUfzeuICdvgCS/RZ8x93/Xs=\n", "PJBrEplGLoA=\n") + this.f2285 + StringFog.decrypt("z0pBQh85gY2GDmxUMyyNioYOFQ==\n", "42ooMUdJ7v4=\n") + this.f2284 + StringFog.decrypt("7Q31gCg9cs+mSvmBLSxk26JF+ZdR\n", "wS2c82xYELo=\n") + this.f2283 + StringFog.decrypt("DJ5Znp/Ri7JT1XSIptWPr0XaDQ==\n", "IL4w7dKw7Ns=\n") + this.f2282 + StringFog.decrypt("K1GhLGU/EjF0TA==\n", "B3HSRQJRc10=\n") + this.f2281 + AbstractJsonLexerKt.END_OBJ;
    }
}
