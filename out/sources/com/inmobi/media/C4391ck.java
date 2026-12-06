package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4391ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6378a;
    public final long b;

    public C4391ck(int i, long j, int i2) {
        this.f6378a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4391ck)) {
            return false;
        }
        C4391ck c4391ck = (C4391ck) obj;
        return this.f6378a == c4391ck.f6378a && this.b == c4391ck.b && Double.compare(1.0d, 1.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(1.0d) + ((Long.hashCode(this.b) + (Integer.hashCode(this.f6378a) * 31)) * 31);
    }

    public final String toString() {
        return "RetryPolicy(maxRetries=" + this.f6378a + ", retryInterval=" + this.b + ", delayFactor=1.0)";
    }

    public C4391ck(long j, int i) {
        this.f6378a = i;
        this.b = j;
    }
}
