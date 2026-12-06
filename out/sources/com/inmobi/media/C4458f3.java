package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4458f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6425a;
    public final String b;
    public final Map c;

    public C4458f3(int i, int i2, String str) {
        str = (i2 & 2) != 0 ? null : str;
        this.f6425a = i;
        this.b = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4458f3)) {
            return false;
        }
        C4458f3 c4458f3 = (C4458f3) obj;
        return this.f6425a == c4458f3.f6425a && Intrinsics.areEqual(this.b, c4458f3.b) && Intrinsics.areEqual(this.c, c4458f3.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f6425a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BusEvent(eventId=" + this.f6425a + ", eventMessage=" + this.b + ", eventData=" + this.c + ")";
    }

    public C4458f3(int i, String str, Map map) {
        this.f6425a = i;
        this.b = str;
        this.c = map;
    }
}
