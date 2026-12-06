package com.moloco.sdk.internal.services.bidtoken;

/* JADX INFO: loaded from: classes14.dex */
public final class f {
    public static final int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8950a;

    public f(boolean z) {
        this.f8950a = z;
    }

    public final boolean a() {
        return this.f8950a;
    }

    public final boolean b() {
        return this.f8950a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f8950a == ((f) obj).f8950a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f8950a);
    }

    public String toString() {
        return "BidTokenConfig(dbtEnabled=" + this.f8950a + ')';
    }

    public final f a(boolean z) {
        return new f(z);
    }

    public static /* synthetic */ f a(f fVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fVar.f8950a;
        }
        return fVar.a(z);
    }
}
