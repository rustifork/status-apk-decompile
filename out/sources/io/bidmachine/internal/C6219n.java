package io.bidmachine.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6219n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10815a;
    private final String b;
    private final Long c;
    private final Long d;
    private final Long e;
    private final Long f;
    private final Boolean g;

    public C6219n(String str, String str2, Long l, Long l2, Long l3, Long l4, Boolean bool) {
        this.f10815a = str;
        this.b = str2;
        this.c = l;
        this.d = l2;
        this.e = l3;
        this.f = l4;
        this.g = bool;
    }

    public final Long a() {
        return this.d;
    }

    public final Long b() {
        return this.f;
    }

    public final Long c() {
        return this.c;
    }

    public final Long d() {
        return this.e;
    }

    public final String e() {
        return this.f10815a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6219n)) {
            return false;
        }
        C6219n c6219n = (C6219n) obj;
        return Intrinsics.areEqual(this.f10815a, c6219n.f10815a) && Intrinsics.areEqual(this.b, c6219n.b) && Intrinsics.areEqual(this.c, c6219n.c) && Intrinsics.areEqual(this.d, c6219n.d) && Intrinsics.areEqual(this.e, c6219n.e) && Intrinsics.areEqual(this.f, c6219n.f) && Intrinsics.areEqual(this.g, c6219n.g);
    }

    public final String f() {
        return this.b;
    }

    public final boolean g() {
        if (this.f10815a != null || this.b != null) {
            return false;
        }
        Long l = this.c;
        if (l != null && (l == null || l.longValue() != 0)) {
            return false;
        }
        Long l2 = this.d;
        if (l2 != null && (l2 == null || l2.longValue() != 0)) {
            return false;
        }
        Long l3 = this.e;
        if (l3 != null && (l3 == null || l3.longValue() != 0)) {
            return false;
        }
        Long l4 = this.f;
        return (l4 == null || (l4 != null && l4.longValue() == 0)) && this.g == null;
    }

    public final boolean h() {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        if (this.f10815a == null || this.b == null || (l = this.c) == null) {
            return false;
        }
        if ((l != null && l.longValue() == 0) || (l2 = this.d) == null) {
            return false;
        }
        if ((l2 != null && l2.longValue() == 0) || (l3 = this.e) == null) {
            return false;
        }
        if ((l3 != null && l3.longValue() == 0) || (l4 = this.f) == null) {
            return false;
        }
        return (l4 == null || l4.longValue() != 0) && this.g != null;
    }

    public int hashCode() {
        String str = this.f10815a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Boolean bool = this.g;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean i() {
        return this.g;
    }

    public String toString() {
        return "InstallInfo(installReferrerUrl=" + this.f10815a + ", installVersion=" + this.b + ", installReferrerClickSec=" + this.c + ", installBeginSec=" + this.d + ", installReferrerClickServerSec=" + this.e + ", installBeginServerSec=" + this.f + ", isGooglePlayInstant=" + this.g + ')';
    }
}
