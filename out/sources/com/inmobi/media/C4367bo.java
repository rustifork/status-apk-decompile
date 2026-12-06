package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4367bo extends AbstractC4451eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6360a;

    public C4367bo(long j) {
        this.f6360a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4367bo) && this.f6360a == ((C4367bo) obj).f6360a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6360a);
    }

    public final String toString() {
        return "VideoComplete(duration=" + this.f6360a + ")";
    }
}
