package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4908v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6762a;
    public final C4935w1 b;

    public C4908v1(Map map, C4935w1 c4935w1) {
        this.f6762a = map;
        this.b = c4935w1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4908v1)) {
            return false;
        }
        C4908v1 c4908v1 = (C4908v1) obj;
        return Intrinsics.areEqual(this.f6762a, c4908v1.f6762a) && Intrinsics.areEqual(this.b, c4908v1.b);
    }

    public final int hashCode() {
        Map map = this.f6762a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        C4935w1 c4935w1 = this.b;
        return iHashCode + (c4935w1 != null ? c4935w1.hashCode() : 0);
    }

    public final String toString() {
        return "BannerLoadResolution(extras=" + this.f6762a + ", adaptiveSize=" + this.b + ")";
    }
}
