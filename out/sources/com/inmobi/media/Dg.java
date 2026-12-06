package com.inmobi.media;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5825a;
    public final Set b;

    public Dg(String appVersion, Set reportedEvents) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(reportedEvents, "reportedEvents");
        this.f5825a = appVersion;
        this.b = reportedEvents;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Dg)) {
            return false;
        }
        Dg dg = (Dg) obj;
        return Intrinsics.areEqual(this.f5825a, dg.f5825a) && Intrinsics.areEqual(this.b, dg.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5825a.hashCode() * 31);
    }

    public final String toString() {
        return "ReporterState(appVersion=" + this.f5825a + ", reportedEvents=" + this.b + ")";
    }
}
