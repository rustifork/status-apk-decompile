package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4935w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6785a;
    public final int b;

    public C4935w1(int i, int i2) {
        this.f6785a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4935w1)) {
            return false;
        }
        C4935w1 c4935w1 = (C4935w1) obj;
        return this.f6785a == c4935w1.f6785a && this.b == c4935w1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f6785a) * 31);
    }

    public final String toString() {
        return "BannerSize(widthDp=" + this.f6785a + ", heightDp=" + this.b + ")";
    }
}
