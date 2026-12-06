package com.inmobi.media;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4532hk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4648lm f6475a;
    public final double b;
    public final List c;

    public C4532hk(C4648lm telemetryConfigMetaData, double d, List samplingEvents) {
        Intrinsics.checkNotNullParameter(telemetryConfigMetaData, "telemetryConfigMetaData");
        Intrinsics.checkNotNullParameter(samplingEvents, "samplingEvents");
        this.f6475a = telemetryConfigMetaData;
        this.b = d;
        this.c = samplingEvents;
        Intrinsics.checkNotNullExpressionValue("hk", "getSimpleName(...)");
    }

    public final boolean a(String eventType, Map keyValueMap) {
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C4648lm c4648lm = this.f6475a;
        if (c4648lm.e && !c4648lm.f.contains(eventType)) {
            String str = "Telemetry general events are disabled " + eventType;
            return false;
        }
        if (keyValueMap.isEmpty() || !Intrinsics.areEqual(eventType, "AssetDownloaded") || !keyValueMap.containsKey("assetType")) {
            return true;
        }
        if (Intrinsics.areEqual("image", keyValueMap.get("assetType")) && !this.f6475a.b) {
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm c4589jm2 = C4589jm.f6516a;
            String str2 = "Telemetry service is not enabled for assetType image for event" + eventType;
            return false;
        }
        if (Intrinsics.areEqual("gif", keyValueMap.get("assetType")) && !this.f6475a.c) {
            C4589jm c4589jm3 = C4589jm.f6516a;
            C4589jm c4589jm4 = C4589jm.f6516a;
            String str3 = "Telemetry service is not enabled for assetType gif for event" + eventType;
            return false;
        }
        if (!Intrinsics.areEqual("video", keyValueMap.get("assetType")) || this.f6475a.d) {
            return true;
        }
        C4589jm c4589jm5 = C4589jm.f6516a;
        C4589jm c4589jm6 = C4589jm.f6516a;
        String str4 = "Telemetry service is not enabled for assetType video for event" + eventType;
        return false;
    }

    public final int a(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!this.c.contains(eventType)) {
            return 1;
        }
        if (this.b < this.f6475a.g) {
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm c4589jm2 = C4589jm.f6516a;
            String str = "Event is not sampled " + eventType;
            return 2;
        }
        C4589jm c4589jm3 = C4589jm.f6516a;
        C4589jm c4589jm4 = C4589jm.f6516a;
        String str2 = "Event is sampled " + eventType;
        return 0;
    }
}
