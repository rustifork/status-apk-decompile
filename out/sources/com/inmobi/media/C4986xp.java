package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.xp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4986xp extends AbstractC4451eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6825a;

    public C4986xp(long j) {
        this.f6825a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4986xp) && this.f6825a == ((C4986xp) obj).f6825a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6825a);
    }

    public final String toString() {
        return "VideoSkipped(currentPlaybackTime=" + this.f6825a + ")";
    }
}
