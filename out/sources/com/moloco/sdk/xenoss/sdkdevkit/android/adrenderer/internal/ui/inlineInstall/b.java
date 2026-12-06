package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class b {
    public static final int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9384a;
    public final String b;

    public b(boolean z, String str) {
        this.f9384a = z;
        this.b = str;
    }

    public final boolean a() {
        return this.f9384a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.f9384a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9384a == bVar.f9384a && Intrinsics.areEqual(this.b, bVar.b);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f9384a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AndroidInlineControllerData(enabled=" + this.f9384a + ", url=" + this.b + ')';
    }

    public final b a(boolean z, String str) {
        return new b(z, str);
    }

    public static /* synthetic */ b a(b bVar, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bVar.f9384a;
        }
        if ((i & 2) != 0) {
            str = bVar.b;
        }
        return bVar.a(z, str);
    }
}
