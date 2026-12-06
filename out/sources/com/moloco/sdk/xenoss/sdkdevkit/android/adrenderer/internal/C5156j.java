package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5156j {
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9203a;
    public final String b;
    public final C5157k c;

    public C5156j(Integer num, String str, C5157k c5157k) {
        this.f9203a = num;
        this.b = str;
        this.c = c5157k;
    }

    public final Integer a() {
        return this.f9203a;
    }

    public final String b() {
        return this.b;
    }

    public final C5157k c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final C5157k e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5156j)) {
            return false;
        }
        C5156j c5156j = (C5156j) obj;
        return Intrinsics.areEqual(this.f9203a, c5156j.f9203a) && Intrinsics.areEqual(this.b, c5156j.b) && Intrinsics.areEqual(this.c, c5156j.c);
    }

    public final Integer f() {
        return this.f9203a;
    }

    public int hashCode() {
        Integer num = this.f9203a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C5157k c5157k = this.c;
        return iHashCode2 + (c5157k != null ? c5157k.hashCode() : 0);
    }

    public String toString() {
        return "DECAppIcon(size=" + this.f9203a + ", appIconUri=" + this.b + ", border=" + this.c + ')';
    }

    public final C5156j a(Integer num, String str, C5157k c5157k) {
        return new C5156j(num, str, c5157k);
    }

    public static /* synthetic */ C5156j a(C5156j c5156j, Integer num, String str, C5157k c5157k, int i, Object obj) {
        if ((i & 1) != 0) {
            num = c5156j.f9203a;
        }
        if ((i & 2) != 0) {
            str = c5156j.b;
        }
        if ((i & 4) != 0) {
            c5157k = c5156j.c;
        }
        return c5156j.a(num, str, c5157k);
    }
}
