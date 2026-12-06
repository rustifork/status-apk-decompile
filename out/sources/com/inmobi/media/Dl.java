package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Dl extends El {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5828a;

    public Dl(String collectorId) {
        Intrinsics.checkNotNullParameter(collectorId, "collectorId");
        this.f5828a = collectorId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Dl) && Intrinsics.areEqual(this.f5828a, ((Dl) obj).f5828a);
    }

    public final int hashCode() {
        return this.f5828a.hashCode();
    }

    public final String toString() {
        return "NoContent(collectorId=" + this.f5828a + ")";
    }
}
