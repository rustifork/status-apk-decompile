package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5155i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class c {
    public static final int b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5155i f9242a;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final C5155i a() {
        return this.f9242a;
    }

    public final C5155i b() {
        return this.f9242a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f9242a, ((c) obj).f9242a);
    }

    public int hashCode() {
        C5155i c5155i = this.f9242a;
        if (c5155i == null) {
            return 0;
        }
        return c5155i.hashCode();
    }

    public String toString() {
        return "MraidAdData(dec=" + this.f9242a + ')';
    }

    public c(C5155i c5155i) {
        this.f9242a = c5155i;
    }

    public final c a(C5155i c5155i) {
        return new c(c5155i);
    }

    public static /* synthetic */ c a(c cVar, C5155i c5155i, int i, Object obj) {
        if ((i & 1) != 0) {
            c5155i = cVar.f9242a;
        }
        return cVar.a(c5155i);
    }

    public /* synthetic */ c(C5155i c5155i, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : c5155i);
    }
}
