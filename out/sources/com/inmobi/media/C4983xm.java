package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4983xm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4648lm f6822a;
    public final double b;

    public C4983xm(C4648lm telemetryConfigMetaData, double d) {
        Intrinsics.checkNotNullParameter(telemetryConfigMetaData, "telemetryConfigMetaData");
        this.f6822a = telemetryConfigMetaData;
        this.b = d;
    }

    public final int a(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (this.b >= this.f6822a.g) {
            return 0;
        }
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm c4589jm2 = C4589jm.f6516a;
        String str = "Event is not sampled " + eventType;
        return 2;
    }
}
