package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4956wm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4648lm f6801a;
    public final C4532hk b;
    public final C4983xm c;

    public C4956wm(C4648lm telemetryConfigMetaData, List samplingEvents) {
        Intrinsics.checkNotNullParameter(telemetryConfigMetaData, "telemetryConfigMetaData");
        Intrinsics.checkNotNullParameter(samplingEvents, "samplingEvents");
        this.f6801a = telemetryConfigMetaData;
        double dRandom = Math.random();
        this.b = new C4532hk(telemetryConfigMetaData, dRandom, samplingEvents);
        this.c = new C4983xm(telemetryConfigMetaData, dRandom);
    }
}
