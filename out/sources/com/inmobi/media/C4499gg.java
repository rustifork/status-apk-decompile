package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4499gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6450a;
    public final String b;

    public C4499gg(String hyperId, String spHost) {
        Intrinsics.checkNotNullParameter(hyperId, "hyperId");
        Intrinsics.checkNotNullParameter("i6i", "sspId");
        Intrinsics.checkNotNullParameter(spHost, "spHost");
        Intrinsics.checkNotNullParameter("inmobi", "pubId");
        this.f6450a = hyperId;
        this.b = spHost;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4499gg)) {
            return false;
        }
        C4499gg c4499gg = (C4499gg) obj;
        return Intrinsics.areEqual(this.f6450a, c4499gg.f6450a) && Intrinsics.areEqual("i6i", "i6i") && Intrinsics.areEqual(this.b, c4499gg.b) && Intrinsics.areEqual("inmobi", "inmobi");
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (((this.f6450a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098;
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.f6450a + ", sspId=i6i, spHost=" + this.b + ", pubId=inmobi)";
    }
}
