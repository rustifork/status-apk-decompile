package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4660m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6569a;
    public final int b;
    public final float c;

    public C4660m6(int i, int i2, float f) {
        this.f6569a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4660m6)) {
            return false;
        }
        C4660m6 c4660m6 = (C4660m6) obj;
        return this.f6569a == c4660m6.f6569a && this.b == c4660m6.b && Float.compare(this.c, c4660m6.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + Hj.a(this.b, Integer.hashCode(this.f6569a) * 31, 31);
    }

    public final String toString() {
        return "DisplayProperties(width=" + this.f6569a + ", height=" + this.b + ", density=" + this.c + ")";
    }
}
