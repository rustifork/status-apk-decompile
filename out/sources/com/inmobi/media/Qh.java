package com.inmobi.media;

/* JADX INFO: loaded from: classes13.dex */
public final class Qh extends AbstractC4538hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6118a;

    public Qh(int i) {
        this.f6118a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Qh) && this.f6118a == ((Qh) obj).f6118a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6118a);
    }

    public final String toString() {
        return "PollingVisibilityTrackerConfig(pollingIntervalInMillis=" + this.f6118a + ")";
    }
}
