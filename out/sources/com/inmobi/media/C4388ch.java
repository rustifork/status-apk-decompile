package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4388ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vg f6375a;
    public final int b;
    public final String c;
    public final long d;

    public C4388ch(Vg ping, int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.f6375a = ping;
        this.b = i;
        this.c = str;
        this.d = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4388ch)) {
            return false;
        }
        C4388ch c4388ch = (C4388ch) obj;
        return Intrinsics.areEqual(this.f6375a, c4388ch.f6375a) && this.b == c4388ch.b && Intrinsics.areEqual(this.c, c4388ch.c) && this.d == c4388ch.d;
    }

    public final int hashCode() {
        int iA = Hj.a(this.b, this.f6375a.hashCode() * 31, 31);
        String str = this.c;
        return Long.hashCode(this.d) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PingResult(ping=" + this.f6375a + ", statusCode=" + this.b + ", error=" + this.c + ", timestamp=" + this.d + ")";
    }
}
