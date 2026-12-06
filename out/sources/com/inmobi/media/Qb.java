package com.inmobi.media;

/* JADX INFO: loaded from: classes13.dex */
public final class Qb extends Sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6113a;

    public Qb(int i) {
        this.f6113a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Qb) && this.f6113a == ((Qb) obj).f6113a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6113a);
    }

    public final String toString() {
        return "InValid(errorCode=" + this.f6113a + ")";
    }
}
