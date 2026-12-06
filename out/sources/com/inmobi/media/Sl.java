package com.inmobi.media;

/* JADX INFO: loaded from: classes13.dex */
public final class Sl extends Ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6170a;

    public Sl(int i) {
        this.f6170a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Sl) && this.f6170a == ((Sl) obj).f6170a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6170a);
    }

    public final String toString() {
        return "Failure(reasonCode=" + this.f6170a + ")";
    }
}
