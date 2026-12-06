package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4982xl extends AbstractC5037zl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONArray f6821a;

    public C4982xl(JSONArray value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f6821a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4982xl) && Intrinsics.areEqual(this.f6821a, ((C4982xl) obj).f6821a);
    }

    public final int hashCode() {
        return this.f6821a.hashCode();
    }

    public final String toString() {
        return "ArrayPayload(value=" + this.f6821a + ")";
    }
}
