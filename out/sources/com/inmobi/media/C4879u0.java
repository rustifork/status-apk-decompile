package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4879u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4852t1 f6741a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final byte e;
    public final String f;

    public C4879u0(C4852t1 adUnitTelemetry, String str, Boolean bool, String str2, byte b, String str3) {
        Intrinsics.checkNotNullParameter(adUnitTelemetry, "adUnitTelemetry");
        this.f6741a = adUnitTelemetry;
        this.b = str;
        this.c = bool;
        this.d = str2;
        this.e = b;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4879u0)) {
            return false;
        }
        C4879u0 c4879u0 = (C4879u0) obj;
        return Intrinsics.areEqual(this.f6741a, c4879u0.f6741a) && Intrinsics.areEqual(this.b, c4879u0.b) && Intrinsics.areEqual(this.c, c4879u0.c) && Intrinsics.areEqual(this.d, c4879u0.d) && this.e == c4879u0.e && Intrinsics.areEqual(this.f, c4879u0.f);
    }

    public final int hashCode() {
        int iHashCode = this.f6741a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (Byte.hashCode(this.e) + ((this.d.hashCode() + ((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AdNotReadyMetadata(adUnitTelemetry=" + this.f6741a + ", creativeType=" + this.b + ", isRewarded=" + this.c + ", markupType=" + this.d + ", adState=" + ((int) this.e) + ", impressionId=" + this.f + ")";
    }
}
