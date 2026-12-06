package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Hm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5922a;
    public final Map b;

    public Hm(String str, Map map) {
        this.f5922a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Hm)) {
            return false;
        }
        Hm hm = (Hm) obj;
        return Intrinsics.areEqual(this.f5922a, hm.f5922a) && Intrinsics.areEqual(this.b, hm.b);
    }

    public final int hashCode() {
        String str = this.f5922a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "TokenMetaData(keywords=" + this.f5922a + ", extras=" + this.b + ")";
    }
}
