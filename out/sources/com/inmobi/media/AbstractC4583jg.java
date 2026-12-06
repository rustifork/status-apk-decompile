package com.inmobi.media;

import android.os.Debug;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4583jg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CrashConfig f6512a;

    static {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(CrashConfig.class, "clazz");
        f6512a = (CrashConfig) AbstractC5020z4.f6856a.a(CrashConfig.class);
        System.currentTimeMillis();
    }

    public static void a(JSONObject payload, boolean z, boolean z2, long j) {
        int i;
        int i2;
        long j2;
        long j3;
        long[] jArr;
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (f6512a.getCrashConfig().getReportOOMInfo() && z) {
            AbstractC4993y5 crashType = z2 ? C4966x5.d : C4912v5.d;
            Intrinsics.checkNotNullParameter(crashType, "type");
            Db dbA = Ea.a();
            if (dbA != null) {
                String key = crashType.c;
                Intrinsics.checkNotNullParameter(key, "key");
                dbA.a(crashType.c, dbA.f5821a.getInt(key, 0) + 1, true);
            }
            Intrinsics.checkNotNullParameter(crashType, "crashType");
            Db dbA2 = Ea.a();
            if (dbA2 != null) {
                String key2 = crashType.f6831a;
                Intrinsics.checkNotNullParameter(key2, "key");
                long j4 = dbA2.f5821a.getLong(key2, 0L);
                String str = crashType.b;
                if (j4 == 0) {
                    dbA2.a(str, j, true);
                } else {
                    dbA2.a(str, j - j4, true);
                }
            }
            if (z2) {
                C4966x5 crashType2 = C4966x5.d;
                Intrinsics.checkNotNullParameter(crashType2, "type");
                Db dbA3 = Ea.a();
                if (dbA3 != null) {
                    String key3 = crashType2.c;
                    Intrinsics.checkNotNullParameter(key3, "key");
                    i = dbA3.f5821a.getInt(key3, 0);
                } else {
                    i = 0;
                }
                C4912v5 crashType3 = C4912v5.d;
                Intrinsics.checkNotNullParameter(crashType3, "type");
                Db dbA4 = Ea.a();
                if (dbA4 != null) {
                    String key4 = crashType3.c;
                    Intrinsics.checkNotNullParameter(key4, "key");
                    i2 = dbA4.f5821a.getInt(key4, 0);
                } else {
                    i2 = 0;
                }
                int i3 = i + i2;
                float f = i3 > 0 ? (i * 100.0f) / i3 : 0.0f;
                payload.put("inmobiOOMCount", i);
                payload.put("appOOMCount", i2);
                Intrinsics.checkNotNullParameter(crashType3, "crashType");
                Db dbA5 = Ea.a();
                if (dbA5 != null) {
                    String key5 = crashType3.b;
                    Intrinsics.checkNotNullParameter(key5, "key");
                    j2 = dbA5.f5821a.getLong(key5, 0L);
                } else {
                    j2 = 0;
                }
                payload.put("appOomCrashInterval", j2);
                Intrinsics.checkNotNullParameter(crashType2, "crashType");
                Db dbA6 = Ea.a();
                if (dbA6 != null) {
                    String key6 = crashType2.b;
                    Intrinsics.checkNotNullParameter(key6, "key");
                    j3 = dbA6.f5821a.getLong(key6, 0L);
                } else {
                    j3 = 0;
                }
                payload.put("inmOOMCrashInterval", j3);
                payload.put("oomRatioInMobiToApp", Float.valueOf(f));
                Y5.f6284a.getClass();
                if (Y5.y()) {
                    long jLongValue = 0;
                    long jLongValue2 = 0;
                    for (Map.Entry<String, String> entry : Debug.getRuntimeStats().entrySet()) {
                        String key7 = entry.getKey();
                        String value = entry.getValue();
                        if (Intrinsics.areEqual(key7, "art.gc.blocking-gc-count")) {
                            Intrinsics.checkNotNull(value);
                            Long longOrNull = StringsKt.toLongOrNull(value);
                            jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
                        } else if (Intrinsics.areEqual(key7, "art.gc.gc-count")) {
                            Intrinsics.checkNotNull(value);
                            Long longOrNull2 = StringsKt.toLongOrNull(value);
                            jLongValue2 = longOrNull2 != null ? longOrNull2.longValue() : 0L;
                        }
                    }
                    jArr = new long[]{jLongValue, jLongValue2};
                } else {
                    jArr = null;
                }
                if (jArr != null) {
                    payload.put("blockingGcCount", jArr[0]);
                    payload.put("gcCount", jArr[1]);
                }
            }
        }
    }
}
