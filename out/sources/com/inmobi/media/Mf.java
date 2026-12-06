package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Mf extends Nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6031a;
    public final Map b;
    public final Cm c;
    public final Wj d;
    public final C4391ck e;
    public final boolean f;

    public Mf(String url, Map map, Cm cm, Wj wj, C4391ck c4391ck, int i) {
        map = (i & 2) != 0 ? null : map;
        cm = (i & 4) != 0 ? null : cm;
        c4391ck = (i & 16) != 0 ? null : c4391ck;
        Intrinsics.checkNotNullParameter(url, "url");
        this.f6031a = url;
        this.b = map;
        this.c = cm;
        this.d = wj;
        this.e = c4391ck;
        this.f = true;
    }

    @Override // com.inmobi.media.Nf
    public final Map a() {
        return this.b;
    }

    @Override // com.inmobi.media.Nf
    public final C4391ck b() {
        return this.e;
    }

    @Override // com.inmobi.media.Nf
    public final String c() {
        return this.f6031a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mf)) {
            return false;
        }
        Mf mf = (Mf) obj;
        return Intrinsics.areEqual(this.f6031a, mf.f6031a) && Intrinsics.areEqual(this.b, mf.b) && Intrinsics.areEqual(this.c, mf.c) && Intrinsics.areEqual(this.d, mf.d) && Intrinsics.areEqual(this.e, mf.e) && this.f == mf.f;
    }

    public final int hashCode() {
        int iHashCode = this.f6031a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Cm cm = this.c;
        int iHashCode3 = (iHashCode2 + (cm == null ? 0 : cm.hashCode())) * 31;
        Wj wj = this.d;
        int iHashCode4 = (iHashCode3 + (wj == null ? 0 : wj.hashCode())) * 31;
        C4391ck c4391ck = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode4 + (c4391ck != null ? c4391ck.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PostRequest(url='" + this.f6031a + "', headers=" + this.b + ", body=" + this.d + ", retryPolicy=" + this.e + ", timeouts=" + this.c + ", followRedirects=" + this.f + ")";
    }
}
