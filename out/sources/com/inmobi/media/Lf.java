package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Lf extends Nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6008a;
    public final Cm b;

    public Lf(String url, Cm cm) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f6008a = url;
        this.b = cm;
    }

    @Override // com.inmobi.media.Nf
    public final Map a() {
        return null;
    }

    @Override // com.inmobi.media.Nf
    public final C4391ck b() {
        return null;
    }

    @Override // com.inmobi.media.Nf
    public final String c() {
        return this.f6008a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lf)) {
            return false;
        }
        Lf lf = (Lf) obj;
        return Intrinsics.areEqual(this.f6008a, lf.f6008a) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.b, lf.b) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.b.hashCode() + (this.f6008a.hashCode() * 961)) * 961);
    }

    public final String toString() {
        return "HeadRequest(url=" + this.f6008a + ", headers=null, timeouts=" + this.b + ", retryPolicy=null, followRedirects=true)";
    }
}
