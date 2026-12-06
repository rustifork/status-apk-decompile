package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class C4 extends Q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5799a;
    public final int b;
    public final long c;

    public C4(int i, long j, String configType) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        this.f5799a = configType;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4)) {
            return false;
        }
        C4 c4 = (C4) obj;
        return Intrinsics.areEqual(this.f5799a, c4.f5799a) && this.b == c4.b && this.c == c4.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + Hj.a(this.b, this.f5799a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ConfigFailure(configType=" + this.f5799a + ", errorCode=" + this.b + ", lastUpdatedTimestamp=" + this.c + ")";
    }
}
