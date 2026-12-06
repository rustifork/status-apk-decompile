package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4585ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6513a;
    public final boolean b;

    public C4585ji(String str, boolean z) {
        this.f6513a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4585ji)) {
            return false;
        }
        C4585ji c4585ji = (C4585ji) obj;
        return Intrinsics.areEqual(this.f6513a, c4585ji.f6513a) && this.b == c4585ji.b;
    }

    public final int hashCode() {
        String str = this.f6513a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "PublisherAccountSnapshot(persistedAccountId=" + this.f6513a + ", accountIdResetEnabled=" + this.b + ")";
    }
}
