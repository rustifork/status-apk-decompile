package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Rp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6150a;
    public final int b;

    public Rp(CoroutineScope coroutineScope, int i) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f6150a = coroutineScope;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rp)) {
            return false;
        }
        Rp rp = (Rp) obj;
        return Intrinsics.areEqual(this.f6150a, rp.f6150a) && this.b == rp.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f6150a.hashCode() * 31);
    }

    public final String toString() {
        return "ViewabilityTrackerConfig(coroutineScope=" + this.f6150a + ", impressionMinDuration=" + this.b + ")";
    }
}
