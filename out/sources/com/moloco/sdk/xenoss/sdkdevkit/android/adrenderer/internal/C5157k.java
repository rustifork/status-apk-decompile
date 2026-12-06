package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5157k {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9204a;
    public final List<String> b;

    public C5157k(Integer num, List<String> gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        this.f9204a = num;
        this.b = gradient;
    }

    public final Integer a() {
        return this.f9204a;
    }

    public final List<String> b() {
        return this.b;
    }

    public final Integer c() {
        return this.f9204a;
    }

    public final List<String> d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5157k)) {
            return false;
        }
        C5157k c5157k = (C5157k) obj;
        return Intrinsics.areEqual(this.f9204a, c5157k.f9204a) && Intrinsics.areEqual(this.b, c5157k.b);
    }

    public int hashCode() {
        Integer num = this.f9204a;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "DECBorder(borderWidth=" + this.f9204a + ", gradient=" + this.b + ')';
    }

    public final C5157k a(Integer num, List<String> gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        return new C5157k(num, gradient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C5157k a(C5157k c5157k, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = c5157k.f9204a;
        }
        if ((i & 2) != 0) {
            list = c5157k.b;
        }
        return c5157k.a(num, list);
    }

    public /* synthetic */ C5157k(Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
