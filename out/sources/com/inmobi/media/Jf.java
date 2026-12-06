package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5964a;
    public final Map b;
    public final int c;
    public final String d;

    public Jf(long j, Map headers, int i, String str) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f5964a = j;
        this.b = headers;
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jf)) {
            return false;
        }
        Jf jf = (Jf) obj;
        return this.f5964a == jf.f5964a && Intrinsics.areEqual(this.b, jf.b) && this.c == jf.c && Intrinsics.areEqual(this.d, jf.d);
    }

    public final int hashCode() {
        int iA = Hj.a(this.c, (this.b.hashCode() + (Long.hashCode(this.f5964a) * 31)) * 31, 31);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NetworkMetaData(timeTaken=" + this.f5964a + ", headers=" + this.b + ", contentLength=" + this.c + ", contentType=" + this.d + ")";
    }
}
