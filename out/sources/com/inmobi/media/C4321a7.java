package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4321a7 extends AbstractC4406d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f6325a;

    public C4321a7(short s) {
        this.f6325a = s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4321a7) && this.f6325a == ((C4321a7) obj).f6325a;
    }

    public final int hashCode() {
        return Short.hashCode(this.f6325a);
    }

    public final String toString() {
        return "Failure(errorCode=" + ((int) this.f6325a) + ")";
    }
}
