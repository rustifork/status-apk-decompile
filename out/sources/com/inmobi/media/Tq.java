package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Tq extends Z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6195a;
    public final List b;

    public /* synthetic */ Tq(Map map, ArrayList arrayList, int i) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? CollectionsKt.emptyList() : arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tq)) {
            return false;
        }
        Tq tq = (Tq) obj;
        return Intrinsics.areEqual(this.f6195a, tq.f6195a) && Intrinsics.areEqual(this.b, tq.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6195a.hashCode() * 31);
    }

    public final String toString() {
        return "WithExtras(macros=" + this.f6195a + ", trackers=" + this.b + ")";
    }

    public Tq(Map macros, List trackers) {
        Intrinsics.checkNotNullParameter(macros, "macros");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.f6195a = macros;
        this.b = trackers;
    }
}
