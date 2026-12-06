package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5009yl extends AbstractC5037zl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f6846a;

    public C5009yl(JSONObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f6846a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5009yl) && Intrinsics.areEqual(this.f6846a, ((C5009yl) obj).f6846a);
    }

    public final int hashCode() {
        return this.f6846a.hashCode();
    }

    public final String toString() {
        return "ObjectPayload(value=" + this.f6846a + ")";
    }
}
