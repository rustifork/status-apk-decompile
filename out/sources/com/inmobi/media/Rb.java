package com.inmobi.media;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Rb extends Sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f6138a;
    public final String b;

    public Rb(Activity activity, String finalUrl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        this.f6138a = activity;
        this.b = finalUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rb)) {
            return false;
        }
        Rb rb = (Rb) obj;
        return Intrinsics.areEqual(this.f6138a, rb.f6138a) && Intrinsics.areEqual(this.b, rb.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6138a.hashCode() * 31);
    }

    public final String toString() {
        return "Valid(activity=" + this.f6138a + ", finalUrl=" + this.b + ")";
    }
}
