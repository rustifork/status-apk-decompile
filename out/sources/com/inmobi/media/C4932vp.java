package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4932vp extends AbstractC4451eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6782a;

    public C4932vp(long j) {
        this.f6782a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4932vp) && this.f6782a == ((C4932vp) obj).f6782a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6782a);
    }

    public final String toString() {
        return "VideoResume(currentPlaybackTime=" + this.f6782a + ")";
    }
}
