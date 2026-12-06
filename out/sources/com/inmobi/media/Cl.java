package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Cl extends El {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5809a;
    public final short b;
    public final String c;
    public final Throwable d;

    public Cl(String collectorId, short s, String str, Exception exc, int i) {
        str = (i & 4) != 0 ? null : str;
        exc = (i & 8) != 0 ? null : exc;
        Intrinsics.checkNotNullParameter(collectorId, "collectorId");
        this.f5809a = collectorId;
        this.b = s;
        this.c = str;
        this.d = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cl)) {
            return false;
        }
        Cl cl2 = (Cl) obj;
        return Intrinsics.areEqual(this.f5809a, cl2.f5809a) && this.b == cl2.b && Intrinsics.areEqual(this.c, cl2.c) && Intrinsics.areEqual(this.d, cl2.d);
    }

    public final int hashCode() {
        int iHashCode = (Short.hashCode(this.b) + (this.f5809a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.d;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f5809a;
        short s = this.b;
        return "Failure(collectorId=" + str + ", errorCode=" + ((int) s) + ", reason=" + this.c + ", throwable=" + this.d + ")";
    }
}
