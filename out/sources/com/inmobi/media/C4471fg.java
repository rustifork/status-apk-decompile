package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4471fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6433a;

    public C4471fg(Map requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.f6433a = requestParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4471fg) && Intrinsics.areEqual(this.f6433a, ((C4471fg) obj).f6433a);
    }

    public final int hashCode() {
        return this.f6433a.hashCode();
    }

    public final String toString() {
        return "NovatiqAdData(requestParams=" + this.f6433a + ")";
    }
}
