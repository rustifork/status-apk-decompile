package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5006yi extends Ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6843a;
    public final String b;

    public C5006yi(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f6843a = i;
        this.b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5006yi)) {
            return false;
        }
        C5006yi c5006yi = (C5006yi) obj;
        return this.f6843a == c5006yi.f6843a && Intrinsics.areEqual(this.b, c5006yi.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f6843a) * 31);
    }

    public final String toString() {
        return "Failure(statusCode=" + this.f6843a + ", message=" + this.b + ")";
    }
}
