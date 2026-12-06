package com.inmobi.media;

import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4868th {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4587jk f6732a;

    static {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        f6732a = new C4587jk(((double) 1) - ((TelemetryConfig) AbstractC5020z4.f6856a.a(TelemetryConfig.class)).getPingSamplingFactor());
    }

    public static void a(String eventType, Map keyValueMap) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        if (Intrinsics.areEqual(eventType, "PingDBMaxLimitReached")) {
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b(eventType, keyValueMap, EnumC4704nm.f6602a);
            return;
        }
        if (f6732a.a()) {
            double d = 1;
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
            J4 j42 = AbstractC5020z4.f6856a;
            double pingSamplingFactor = d - ((TelemetryConfig) j42.a(TelemetryConfig.class)).getPingSamplingFactor();
            Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
            keyValueMap.put("samplingRate", Integer.valueOf((int) ((d - ((TelemetryConfig) j42.a(TelemetryConfig.class)).getSamplingFactor()) * pingSamplingFactor * ((double) 100))));
            C4589jm c4589jm2 = C4589jm.f6516a;
            C4589jm.b(eventType, keyValueMap, EnumC4704nm.f6602a);
        }
    }
}
