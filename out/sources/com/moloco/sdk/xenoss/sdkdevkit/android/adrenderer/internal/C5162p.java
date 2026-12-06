package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5162p {
    public static final int f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f9281a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public C5162p(Float f2, String foregroundColor, String backgroundColor, int i, int i2) {
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.f9281a = f2;
        this.b = foregroundColor;
        this.c = backgroundColor;
        this.d = i;
        this.e = i2;
    }

    public final Float a() {
        return this.f9281a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5162p)) {
            return false;
        }
        C5162p c5162p = (C5162p) obj;
        return Intrinsics.areEqual((Object) this.f9281a, (Object) c5162p.f9281a) && Intrinsics.areEqual(this.b, c5162p.b) && Intrinsics.areEqual(this.c, c5162p.c) && this.d == c5162p.d && this.e == c5162p.e;
    }

    public final String f() {
        return this.c;
    }

    public final int g() {
        return this.e;
    }

    public final String h() {
        return this.b;
    }

    public int hashCode() {
        Float f2 = this.f9281a;
        return ((((((((f2 == null ? 0 : f2.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e);
    }

    public final int i() {
        return this.d;
    }

    public final Float j() {
        return this.f9281a;
    }

    public String toString() {
        return "DECRating(value=" + this.f9281a + ", foregroundColor=" + this.b + ", backgroundColor=" + this.c + ", size=" + this.d + ", fontSize=" + this.e + ')';
    }

    public final C5162p a(Float f2, String foregroundColor, String backgroundColor, int i, int i2) {
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new C5162p(f2, foregroundColor, backgroundColor, i, i2);
    }

    public static /* synthetic */ C5162p a(C5162p c5162p, Float f2, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f2 = c5162p.f9281a;
        }
        if ((i3 & 2) != 0) {
            str = c5162p.b;
        }
        if ((i3 & 4) != 0) {
            str2 = c5162p.c;
        }
        if ((i3 & 8) != 0) {
            i = c5162p.d;
        }
        if ((i3 & 16) != 0) {
            i2 = c5162p.e;
        }
        int i4 = i2;
        String str3 = str2;
        return c5162p.a(f2, str, str3, i, i4);
    }
}
