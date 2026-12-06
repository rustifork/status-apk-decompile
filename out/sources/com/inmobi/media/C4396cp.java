package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4396cp extends AbstractC4451eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6383a;

    public C4396cp(long j) {
        this.f6383a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4396cp) && this.f6383a == ((C4396cp) obj).f6383a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6383a);
    }

    public final String toString() {
        return "VideoPause(currentPlaybackTime=" + this.f6383a + ")";
    }
}
