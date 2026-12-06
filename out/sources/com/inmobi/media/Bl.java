package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Bl extends El {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5791a;
    public final AbstractC5037zl b;

    public Bl(String collectorId, AbstractC5037zl payload) {
        Intrinsics.checkNotNullParameter(collectorId, "collectorId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f5791a = collectorId;
        this.b = payload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bl)) {
            return false;
        }
        Bl bl = (Bl) obj;
        return Intrinsics.areEqual(this.f5791a, bl.f5791a) && Intrinsics.areEqual(this.b, bl.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5791a.hashCode() * 31);
    }

    public final String toString() {
        return "Content(collectorId=" + this.f5791a + ", payload=" + this.b + ")";
    }
}
