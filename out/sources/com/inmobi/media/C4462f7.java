package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4462f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6428a;
    public final C4490g7 b;
    public final ArrayList c;

    public C4462f7(float f, C4490g7 c4490g7, ArrayList arrayList) {
        this.f6428a = f;
        this.b = c4490g7;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4462f7)) {
            return false;
        }
        C4462f7 c4462f7 = (C4462f7) obj;
        return Float.compare(this.f6428a, c4462f7.f6428a) == 0 && Intrinsics.areEqual(this.b, c4462f7.b) && Intrinsics.areEqual(this.c, c4462f7.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f6428a) * 31;
        C4490g7 c4490g7 = this.b;
        int iHashCode2 = (iHashCode + (c4490g7 == null ? 0 : c4490g7.hashCode())) * 31;
        ArrayList arrayList = this.c;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.f6428a + ", visibleRectangle=" + this.b + ", occlusionRectangles=" + this.c + ")";
    }
}
