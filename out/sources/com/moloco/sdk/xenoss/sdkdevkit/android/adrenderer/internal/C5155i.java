package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5155i {
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9202a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final C5158l g;
    public final C5156j h;
    public final C5162p i;

    public C5155i(String str, String str2, String str3, String str4, String str5, Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p) {
        this.f9202a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = c5158l;
        this.h = c5156j;
        this.i = c5162p;
    }

    public final String a() {
        return this.f9202a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5155i)) {
            return false;
        }
        C5155i c5155i = (C5155i) obj;
        return Intrinsics.areEqual(this.f9202a, c5155i.f9202a) && Intrinsics.areEqual(this.b, c5155i.b) && Intrinsics.areEqual(this.c, c5155i.c) && Intrinsics.areEqual(this.d, c5155i.d) && Intrinsics.areEqual(this.e, c5155i.e) && Intrinsics.areEqual(this.f, c5155i.f) && Intrinsics.areEqual(this.g, c5155i.g) && Intrinsics.areEqual(this.h, c5155i.h) && Intrinsics.areEqual(this.i, c5155i.i);
    }

    public final Integer f() {
        return this.f;
    }

    public final C5158l g() {
        return this.g;
    }

    public final C5156j h() {
        return this.h;
    }

    public int hashCode() {
        String str = this.f9202a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        C5158l c5158l = this.g;
        int iHashCode7 = (iHashCode6 + (c5158l == null ? 0 : c5158l.hashCode())) * 31;
        C5156j c5156j = this.h;
        int iHashCode8 = (iHashCode7 + (c5156j == null ? 0 : c5156j.hashCode())) * 31;
        C5162p c5162p = this.i;
        return iHashCode8 + (c5162p != null ? c5162p.hashCode() : 0);
    }

    public final C5162p i() {
        return this.i;
    }

    public final String j() {
        return this.f9202a;
    }

    public final Integer k() {
        return this.f;
    }

    public final String l() {
        return this.c;
    }

    public final String m() {
        return this.b;
    }

    public final C5156j n() {
        return this.h;
    }

    public final C5158l o() {
        return this.g;
    }

    public final C5162p p() {
        return this.i;
    }

    public final String q() {
        return this.d;
    }

    public final String r() {
        return this.e;
    }

    public String toString() {
        return "DEC(appName=" + this.f9202a + ", ctaUrl=" + this.b + ", ctaTrackingUrl=" + this.c + ", impressionTrackingUrl=" + this.d + ", skipToDECTrackingUrl=" + this.e + ", appNameFontSize=" + this.f + ", decCta=" + this.g + ", decAppIcon=" + this.h + ", decRating=" + this.i + ')';
    }

    public final C5155i a(String str, String str2, String str3, String str4, String str5, Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p) {
        return new C5155i(str, str2, str3, str4, str5, num, c5158l, c5156j, c5162p);
    }

    public static /* synthetic */ C5155i a(C5155i c5155i, String str, String str2, String str3, String str4, String str5, Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5155i.f9202a;
        }
        if ((i & 2) != 0) {
            str2 = c5155i.b;
        }
        if ((i & 4) != 0) {
            str3 = c5155i.c;
        }
        if ((i & 8) != 0) {
            str4 = c5155i.d;
        }
        if ((i & 16) != 0) {
            str5 = c5155i.e;
        }
        if ((i & 32) != 0) {
            num = c5155i.f;
        }
        if ((i & 64) != 0) {
            c5158l = c5155i.g;
        }
        if ((i & 128) != 0) {
            c5156j = c5155i.h;
        }
        if ((i & 256) != 0) {
            c5162p = c5155i.i;
        }
        C5156j c5156j2 = c5156j;
        C5162p c5162p2 = c5162p;
        Integer num2 = num;
        C5158l c5158l2 = c5158l;
        String str6 = str5;
        String str7 = str3;
        return c5155i.a(str, str2, str7, str4, str6, num2, c5158l2, c5156j2, c5162p2);
    }
}
