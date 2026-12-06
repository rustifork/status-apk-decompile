package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f5784a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Ba$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ba.b();
        }
    });
    public static final Aa b;
    public static final V5 c;
    public static final Kb d;

    static {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b = new Aa();
        d = new Kb(a());
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            c = new V5(context, a(), (C4974xd) AbstractC4674mk.f.getValue());
        }
        if (a().getCrashConfig().getReportSessionInfo()) {
            C4939w5 type = C4939w5.d;
            Intrinsics.checkNotNullParameter(type, "type");
            Db dbA = Ea.a();
            if (dbA != null) {
                dbA.a(type.f6831a, jCurrentTimeMillis, true);
            }
            Db dbA2 = Ea.a();
            if (dbA2 != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                dbA2.a("s-cnt", 0, false);
            }
        }
        if (AbstractC4583jg.f6512a.getCrashConfig().getReportOOMInfo()) {
            for (AbstractC4993y5 type2 : CollectionsKt.listOf((Object[]) new AbstractC4993y5[]{C4966x5.d, C4912v5.d})) {
                Intrinsics.checkNotNullParameter(type2, "type");
                Db dbA3 = Ea.a();
                if (dbA3 != null) {
                    dbA3.a(type2.f6831a, jCurrentTimeMillis, true);
                }
            }
        }
    }

    public static CrashConfig a() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(CrashConfig.class, "clazz");
        return (CrashConfig) AbstractC5020z4.f6856a.a(CrashConfig.class);
    }

    public static final C5026za b() {
        return new C5026za(T9.b());
    }

    public static void c() {
        Db dbA;
        if (a().getCrashConfig().getReportSessionInfo() && (dbA = Ea.a()) != null) {
            Intrinsics.checkNotNullParameter("s-cnt", "key");
            dbA.a("s-cnt", dbA.f5821a.getInt("s-cnt", 0) + 1, false);
        }
        V5 v5 = c;
        if (v5 != null) {
            Iterator it = v5.c.iterator();
            while (it.hasNext()) {
                ((U5) it.next()).a();
            }
        }
        Kb kb = d;
        kb.getClass();
        AbstractC4903un.a(new Hb(kb, null));
        ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{2, 1, 152, 150, 151}, kb.d);
        J4 j4 = AbstractC5020z4.f6856a;
        AbstractC5020z4.a("crashReporting", b);
    }

    public static void a(C4570j3 incident) {
        Intrinsics.checkNotNullParameter(incident, "event");
        Kb kb = d;
        kb.getClass();
        Intrinsics.checkNotNullParameter(incident, "incident");
        if (kb.f5982a.getCatchConfig().getEnabled() && kb.c.b.a()) {
            AbstractC4903un.a(new Gb(kb, incident, null));
        }
    }

    public static void a(JSONObject payload, boolean z, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (a().getCrashConfig().getReportSessionInfo() && z) {
            C4939w5 crashType = C4939w5.d;
            Intrinsics.checkNotNullParameter(crashType, "crashType");
            Db dbA = Ea.a();
            long j2 = 0;
            if (dbA != null) {
                String key = crashType.f6831a;
                Intrinsics.checkNotNullParameter(key, "key");
                long j3 = dbA.f5821a.getLong(key, 0L);
                String str = crashType.b;
                if (j3 == 0) {
                    dbA.a(str, j, true);
                } else {
                    dbA.a(str, j - j3, true);
                }
            }
            Intrinsics.checkNotNullParameter(crashType, "crashType");
            Db dbA2 = Ea.a();
            if (dbA2 != null) {
                String key2 = crashType.b;
                Intrinsics.checkNotNullParameter(key2, "key");
                j2 = dbA2.f5821a.getLong(key2, 0L);
            }
            payload.put("crashFreeSessionLength", j2);
            Db dbA3 = Ea.a();
            int i = 0;
            if (dbA3 != null) {
                Intrinsics.checkNotNullParameter("s-cnt", "key");
                i = dbA3.f5821a.getInt("s-cnt", 0);
            }
            payload.put("crashFreeSessionCount", i);
        }
    }
}
