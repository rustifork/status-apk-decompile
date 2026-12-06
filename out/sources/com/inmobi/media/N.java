package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f6042a;
    public final ArrayList b;
    public final int c;
    public final int d;

    public N(RectF visibleRect, ArrayList obstructions, int i, int i2) {
        Intrinsics.checkNotNullParameter(visibleRect, "visibleRect");
        Intrinsics.checkNotNullParameter(obstructions, "obstructions");
        this.f6042a = visibleRect;
        this.b = obstructions;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n2 = (N) obj;
        return Intrinsics.areEqual(this.f6042a, n2.f6042a) && Intrinsics.areEqual(this.b, n2.b) && this.c == n2.c && this.d == n2.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + Hj.a(this.c, (this.b.hashCode() + (this.f6042a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ExposureInputData(visibleRect=" + this.f6042a + ", obstructions=" + this.b + ", screenWidth=" + this.c + ", screenHeight=" + this.d + ")";
    }
}
