package io.bidmachine.analytics.internal.g;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.g.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6101c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10165a;
    private final String b;
    private final long c;
    private final EnumC6099a d;
    private final float e;
    private final EnumC6105g f;

    public C6101c(String str, String str2, long j, EnumC6099a enumC6099a, float f, EnumC6105g enumC6105g) {
        this.f10165a = str;
        this.b = str2;
        this.c = j;
        this.d = enumC6099a;
        this.e = f;
        this.f = enumC6105g;
    }

    public final EnumC6099a a() {
        return this.d;
    }

    public final String b() {
        return this.f10165a;
    }

    public final long c() {
        return this.c;
    }

    public final float d() {
        return this.e;
    }

    public final EnumC6105g e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6101c)) {
            return false;
        }
        C6101c c6101c = (C6101c) obj;
        return Intrinsics.areEqual(this.f10165a, c6101c.f10165a) && Intrinsics.areEqual(this.b, c6101c.b) && this.c == c6101c.c && this.d == c6101c.d && Float.compare(this.e, c6101c.e) == 0 && this.f == c6101c.f;
    }

    public final String f() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((this.f10165a.hashCode() * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + Float.hashCode(this.e)) * 31) + this.f.hashCode();
    }

    public String toString() {
        return super.toString();
    }
}
