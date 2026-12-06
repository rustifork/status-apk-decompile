package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6184a;
    public final Integer b;

    public Tb(int i) {
        this.f6184a = i;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tb)) {
            return false;
        }
        Tb tb = (Tb) obj;
        return this.f6184a == tb.f6184a && Intrinsics.areEqual(this.b, tb.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f6184a) * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "OpenRequestResultData(result=" + this.f6184a + ", errorCode=" + this.b + ")";
    }

    public Tb(int i, Integer num) {
        this.f6184a = i;
        this.b = num;
    }
}
