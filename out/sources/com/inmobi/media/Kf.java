package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Kf extends Nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5986a;
    public final Map b;
    public final Cm c;
    public final Map d;
    public final C4391ck e;
    public final boolean f;

    public Kf(String url, Map map, Cm cm, Map map2, C4391ck c4391ck, boolean z, int i) {
        map = (i & 2) != 0 ? null : map;
        cm = (i & 4) != 0 ? null : cm;
        map2 = (i & 8) != 0 ? null : map2;
        c4391ck = (i & 16) != 0 ? null : c4391ck;
        z = (i & 32) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(url, "url");
        this.f5986a = url;
        this.b = map;
        this.c = cm;
        this.d = map2;
        this.e = c4391ck;
        this.f = z;
        String strA = Tf.a(url, map2);
        Intrinsics.checkNotNullParameter(strA, "<set-?>");
        this.f5986a = strA;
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
        return this.f5986a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kf)) {
            return false;
        }
        Kf kf = (Kf) obj;
        return Intrinsics.areEqual(this.f5986a, kf.f5986a) && Intrinsics.areEqual(this.b, kf.b) && Intrinsics.areEqual(this.c, kf.c) && Intrinsics.areEqual(this.d, kf.d) && Intrinsics.areEqual(this.e, kf.e) && this.f == kf.f;
    }

    public final int hashCode() {
        int iHashCode = this.f5986a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Cm cm = this.c;
        int iHashCode3 = (iHashCode2 + (cm == null ? 0 : cm.hashCode())) * 31;
        Map map2 = this.d;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        C4391ck c4391ck = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode4 + (c4391ck != null ? c4391ck.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GetRequest(url='" + this.f5986a + "', headers=" + this.b + ", queryParams=" + this.d + ", retryPolicy=" + this.e + ", timeouts=" + this.c + ", followRedirects=" + this.f + ")";
    }
}
