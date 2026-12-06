package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.TelemetryConfig;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4561im implements T4 {
    @Override // com.inmobi.media.T4
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof TelemetryConfig) {
            C4589jm c4589jm = C4589jm.f6516a;
            TelemetryConfig telemetryConfigB = C4589jm.b();
            C4589jm.h = new C4956wm(new C4648lm(telemetryConfigB.getEnabled(), telemetryConfigB.getAssetReporting().isImageEnabled(), telemetryConfigB.getAssetReporting().isGifEnabled(), telemetryConfigB.getAssetReporting().isVideoEnabled(), telemetryConfigB.getDisableAllGeneralEvents(), telemetryConfigB.getPriorityEventsList(), telemetryConfigB.getSamplingFactor()), CollectionsKt.toList(C4589jm.d));
            C4845sm c4845sm = C4589jm.j;
            if (c4845sm != null) {
                TelemetryConfig telemetryConfig = C4589jm.b();
                Intrinsics.checkNotNullParameter(telemetryConfig, "telemetryConfig");
                c4845sm.f6715a = telemetryConfig;
            }
        }
    }
}
