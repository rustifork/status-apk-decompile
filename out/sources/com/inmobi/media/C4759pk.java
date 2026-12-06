package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4759pk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6641a;
    public final boolean b;
    public final boolean c;
    public final Short d;

    public C4759pk(String str, boolean z, boolean z2, Short sh) {
        this.f6641a = str;
        this.b = z;
        this.c = z2;
        this.d = sh;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4759pk)) {
            return false;
        }
        C4759pk c4759pk = (C4759pk) obj;
        return Intrinsics.areEqual(this.f6641a, c4759pk.f6641a) && this.b == c4759pk.b && this.c == c4759pk.c && Intrinsics.areEqual(this.d, c4759pk.d);
    }

    public final int hashCode() {
        String str = this.f6641a;
        int iHashCode = (Boolean.hashCode(this.c) + ((Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31;
        Short sh = this.d;
        return iHashCode + (sh != null ? sh.hashCode() : 0);
    }

    public final String toString() {
        return "ProviderInitSettings(persistedAccountId=" + this.f6641a + ", accountIdResetEnabled=" + this.b + ", appLaunchTimeEnabled=" + this.c + ", errorCode=" + this.d + ")";
    }
}
