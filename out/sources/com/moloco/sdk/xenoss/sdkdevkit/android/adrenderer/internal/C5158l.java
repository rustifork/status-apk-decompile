package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5158l {
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9205a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final C5157k e;
    public final String f;
    public final String g;

    public C5158l(Integer num, String str, Integer num2, Integer num3, C5157k c5157k, String str2, String str3) {
        this.f9205a = num;
        this.b = str;
        this.c = num2;
        this.d = num3;
        this.e = c5157k;
        this.f = str2;
        this.g = str3;
    }

    public final Integer a() {
        return this.f9205a;
    }

    public final String b() {
        return this.b;
    }

    public final Integer c() {
        return this.c;
    }

    public final Integer d() {
        return this.d;
    }

    public final C5157k e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5158l)) {
            return false;
        }
        C5158l c5158l = (C5158l) obj;
        return Intrinsics.areEqual(this.f9205a, c5158l.f9205a) && Intrinsics.areEqual(this.b, c5158l.b) && Intrinsics.areEqual(this.c, c5158l.c) && Intrinsics.areEqual(this.d, c5158l.d) && Intrinsics.areEqual(this.e, c5158l.e) && Intrinsics.areEqual(this.f, c5158l.f) && Intrinsics.areEqual(this.g, c5158l.g);
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.f9205a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C5157k c5157k = this.e;
        int iHashCode5 = (iHashCode4 + (c5157k == null ? 0 : c5157k.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final C5157k i() {
        return this.e;
    }

    public final Integer j() {
        return this.c;
    }

    public final String k() {
        return this.b;
    }

    public final Integer l() {
        return this.d;
    }

    public final String m() {
        return this.f;
    }

    public final Integer n() {
        return this.f9205a;
    }

    public String toString() {
        return "DECCta(verticalSpacing=" + this.f9205a + ", ctaText=" + this.b + ", buttonWidth=" + this.c + ", fontSize=" + this.d + ", border=" + this.e + ", foregroundColor=" + this.f + ", backgroundColor=" + this.g + ')';
    }

    public final C5158l a(Integer num, String str, Integer num2, Integer num3, C5157k c5157k, String str2, String str3) {
        return new C5158l(num, str, num2, num3, c5157k, str2, str3);
    }

    public static /* synthetic */ C5158l a(C5158l c5158l, Integer num, String str, Integer num2, Integer num3, C5157k c5157k, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = c5158l.f9205a;
        }
        if ((i & 2) != 0) {
            str = c5158l.b;
        }
        if ((i & 4) != 0) {
            num2 = c5158l.c;
        }
        if ((i & 8) != 0) {
            num3 = c5158l.d;
        }
        if ((i & 16) != 0) {
            c5157k = c5158l.e;
        }
        if ((i & 32) != 0) {
            str2 = c5158l.f;
        }
        if ((i & 64) != 0) {
            str3 = c5158l.g;
        }
        String str4 = str2;
        String str5 = str3;
        C5157k c5157k2 = c5157k;
        Integer num4 = num2;
        return c5158l.a(num, str, num4, num3, c5157k2, str4, str5);
    }
}
