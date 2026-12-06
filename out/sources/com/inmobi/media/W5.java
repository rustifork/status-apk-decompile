package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class W5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6241a;
    public final String b;

    public W5(String str, boolean z) {
        this.f6241a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W5)) {
            return false;
        }
        W5 w5 = (W5) obj;
        return this.f6241a == w5.f6241a && Intrinsics.areEqual(this.b, w5.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f6241a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PlayStoreSnapshot(disabled=" + this.f6241a + ", version=" + this.b + ")";
    }
}
