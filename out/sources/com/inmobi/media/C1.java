package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5796a;
    public final String b;

    public C1(String networkName, String format) {
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        Intrinsics.checkNotNullParameter(format, "format");
        this.f5796a = networkName;
        this.b = format;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1)) {
            return false;
        }
        C1 c1 = (C1) obj;
        return Intrinsics.areEqual(this.f5796a, c1.f5796a) && Intrinsics.areEqual(this.b, c1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5796a.hashCode() * 31);
    }

    public final String toString() {
        return "AppActivityMapping(networkName=" + this.f5796a + ", format=" + this.b + ")";
    }
}
