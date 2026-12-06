package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Za extends AbstractC4325ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vg f6309a;

    public Za(Vg ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.f6309a = ping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Za) && Intrinsics.areEqual(this.f6309a, ((Za) obj).f6309a);
    }

    public final int hashCode() {
        return this.f6309a.hashCode();
    }

    public final String toString() {
        return "Rejected(ping=" + this.f6309a + ")";
    }
}
