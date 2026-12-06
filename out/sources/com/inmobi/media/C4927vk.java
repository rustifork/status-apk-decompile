package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4927vk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6779a;
    public final int b;
    public final int c;

    public C4927vk(int i, int i2, int i3) {
        this.f6779a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4927vk)) {
            return false;
        }
        C4927vk c4927vk = (C4927vk) obj;
        return this.f6779a == c4927vk.f6779a && this.b == c4927vk.b && this.c == c4927vk.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + Hj.a(this.b, Integer.hashCode(this.f6779a) * 31, 31);
    }

    public final String toString() {
        return "SemVer(major=" + this.f6779a + ", minor=" + this.b + ", patch=" + this.c + ")";
    }
}
