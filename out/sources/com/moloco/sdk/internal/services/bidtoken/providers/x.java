package com.moloco.sdk.internal.services.bidtoken.providers;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class x {
    public static final int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8973a;

    public x(String str) {
        this.f8973a = str;
    }

    public final String a() {
        return this.f8973a;
    }

    public final String b() {
        return this.f8973a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.areEqual(this.f8973a, ((x) obj).f8973a);
    }

    public int hashCode() {
        String str = this.f8973a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "TestConfigSignal(configJson=" + this.f8973a + ')';
    }

    public final x a(String str) {
        return new x(str);
    }

    public static /* synthetic */ x a(x xVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xVar.f8973a;
        }
        return xVar.a(str);
    }
}
