package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4490g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6444a;
    public final float b;
    public final int c;
    public final int d;

    public C4490g7(float f, float f2, int i, int i2) {
        this.f6444a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4490g7)) {
            return false;
        }
        C4490g7 c4490g7 = (C4490g7) obj;
        return Float.compare(this.f6444a, c4490g7.f6444a) == 0 && Float.compare(this.b, c4490g7.b) == 0 && this.c == c4490g7.c && this.d == c4490g7.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + Hj.a(this.c, (Float.hashCode(this.b) + (Float.hashCode(this.f6444a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "ExposureRectangle(x=" + this.f6444a + ", y=" + this.b + ", width=" + this.c + ", height=" + this.d + ")";
    }
}
