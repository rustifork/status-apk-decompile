package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Wa extends AbstractC4325ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vg f6246a;

    public Wa(Vg ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.f6246a = ping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Wa) && Intrinsics.areEqual(this.f6246a, ((Wa) obj).f6246a);
    }

    public final int hashCode() {
        return this.f6246a.hashCode();
    }

    public final String toString() {
        return "Duplicate(ping=" + this.f6246a + ")";
    }
}
