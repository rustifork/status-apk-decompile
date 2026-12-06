package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5163q {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9282a;
    public final C5158l b;
    public final C5156j c;
    public final C5162p d;

    public C5163q(Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p) {
        this.f9282a = num;
        this.b = c5158l;
        this.c = c5156j;
        this.d = c5162p;
    }

    public final Integer a() {
        return this.f9282a;
    }

    public final C5158l b() {
        return this.b;
    }

    public final C5156j c() {
        return this.c;
    }

    public final C5162p d() {
        return this.d;
    }

    public final Integer e() {
        return this.f9282a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5163q)) {
            return false;
        }
        C5163q c5163q = (C5163q) obj;
        return Intrinsics.areEqual(this.f9282a, c5163q.f9282a) && Intrinsics.areEqual(this.b, c5163q.b) && Intrinsics.areEqual(this.c, c5163q.c) && Intrinsics.areEqual(this.d, c5163q.d);
    }

    public final C5156j f() {
        return this.c;
    }

    public final C5158l g() {
        return this.b;
    }

    public final C5162p h() {
        return this.d;
    }

    public int hashCode() {
        Integer num = this.f9282a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C5158l c5158l = this.b;
        int iHashCode2 = (iHashCode + (c5158l == null ? 0 : c5158l.hashCode())) * 31;
        C5156j c5156j = this.c;
        int iHashCode3 = (iHashCode2 + (c5156j == null ? 0 : c5156j.hashCode())) * 31;
        C5162p c5162p = this.d;
        return iHashCode3 + (c5162p != null ? c5162p.hashCode() : 0);
    }

    public String toString() {
        return "DECRenderingData(appNameFontSize=" + this.f9282a + ", decCTA=" + this.b + ", decAppIcon=" + this.c + ", decRating=" + this.d + ')';
    }

    public final C5163q a(Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p) {
        return new C5163q(num, c5158l, c5156j, c5162p);
    }

    public static /* synthetic */ C5163q a(C5163q c5163q, Integer num, C5158l c5158l, C5156j c5156j, C5162p c5162p, int i, Object obj) {
        if ((i & 1) != 0) {
            num = c5163q.f9282a;
        }
        if ((i & 2) != 0) {
            c5158l = c5163q.b;
        }
        if ((i & 4) != 0) {
            c5156j = c5163q.c;
        }
        if ((i & 8) != 0) {
            c5162p = c5163q.d;
        }
        return c5163q.a(num, c5158l, c5156j, c5162p);
    }
}
