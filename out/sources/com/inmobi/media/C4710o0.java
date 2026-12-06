package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4710o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6607a;
    public final Map b;
    public final long c;
    public final String d;
    public final String e;
    public final Map f;
    public final String g;
    public final boolean h;

    public C4710o0(String clientRequestId, Map map, long j, String monetizationContext, String str, Map map2, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
        Intrinsics.checkNotNullParameter("im", "integrationTypeString");
        Intrinsics.checkNotNullParameter(monetizationContext, "monetizationContext");
        Intrinsics.checkNotNullParameter("unifiedSdkJson", "adFormat");
        this.f6607a = clientRequestId;
        this.b = map;
        this.c = j;
        this.d = monetizationContext;
        this.e = str;
        this.f = map2;
        this.g = str2;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4710o0)) {
            return false;
        }
        C4710o0 c4710o0 = (C4710o0) obj;
        return Intrinsics.areEqual(this.f6607a, c4710o0.f6607a) && Intrinsics.areEqual("im", "im") && Intrinsics.areEqual(this.b, c4710o0.b) && this.c == c4710o0.c && Intrinsics.areEqual(this.d, c4710o0.d) && Intrinsics.areEqual(this.e, c4710o0.e) && Intrinsics.areEqual("unifiedSdkJson", "unifiedSdkJson") && Intrinsics.areEqual(this.f, c4710o0.f) && Intrinsics.areEqual(this.g, c4710o0.g) && this.h == c4710o0.h && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        int iHashCode = ((this.f6607a.hashCode() * 31) + 3364) * 31;
        Map map = this.b;
        int iHashCode2 = (this.d.hashCode() + ((Long.hashCode(this.c) + ((iHashCode + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + 1309392464) * 31;
        Map map2 = this.f;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.g;
        return (Boolean.hashCode(this.h) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
    }

    public final String toString() {
        return "AdMetaData(clientRequestId=" + this.f6607a + ", integrationTypeString=im, extras=" + this.b + ", imPlacementId=" + this.c + ", monetizationContext=" + this.d + ", adType=" + this.e + ", adFormat=unifiedSdkJson, adSpecificRequestParams=" + this.f + ", keywords=" + this.g + ", isApplicationMutedByPub=" + this.h + ", extraInfo=null)";
    }
}
