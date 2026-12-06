package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Xa extends AbstractC4325ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vg f6264a;

    public Xa(Vg ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.f6264a = ping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Xa) && Intrinsics.areEqual(this.f6264a, ((Xa) obj).f6264a);
    }

    public final int hashCode() {
        return this.f6264a.hashCode();
    }

    public final String toString() {
        return "Inserted(ping=" + this.f6264a + ")";
    }
}
