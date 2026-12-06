package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4928vl {
    public C4928vl() {
        Vl store = Ml.b;
        C4622kq clock = C4622kq.f6539a;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(clock, "clock");
    }

    public final boolean a(Context context, String collectorId, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig) {
        if (synapseCollectorConfig.getMaxRetries() > 0 && synapseCollectorConfig.getDisableOnMaxRetries()) {
            try {
                Ml ml = Ml.f6036a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(collectorId, "collectorId");
                Db dbA = Vl.a(context);
                String key = Vl.b(collectorId);
                Intrinsics.checkNotNullParameter(key, "key");
                return ((int) dbA.f5821a.getLong(key, 0L)) >= synapseCollectorConfig.getMaxRetries();
            } catch (Exception unused) {
                String str = "Store read failed for '" + collectorId + "' failureCount.";
            }
        }
        return false;
    }

    public final boolean b(Context context, InterfaceC4955wl interfaceC4955wl, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig) {
        long j;
        if (!synapseCollectorConfig.isEnabled()) {
            String str = "Skipping '" + interfaceC4955wl.a() + "': config disabled or refresh interval invalid.";
            return false;
        }
        if (!a(context, interfaceC4955wl.a(), synapseCollectorConfig.getRefreshAfterSecs())) {
            if (!a(context, interfaceC4955wl, synapseCollectorConfig)) {
                String str2 = "Skipping '" + interfaceC4955wl.a() + "': not due yet.";
                return false;
            }
            String str3 = "Collector '" + interfaceC4955wl.a() + "' due by config fingerprint change.";
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("trigger", interfaceC4955wl.a()), TuplesKt.to("errorCode", (short) 2505));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("SynapseCollectorTriggered", mapHashMapOf, EnumC4704nm.f6602a);
            return true;
        }
        String str4 = "Collector '" + interfaceC4955wl.a() + "' due by refresh interval.";
        try {
            Ml ml = Ml.f6036a;
            String collectorId = interfaceC4955wl.a();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(collectorId, "collectorId");
            Db dbA = Vl.a(context);
            String key = Vl.c(collectorId);
            Intrinsics.checkNotNullParameter(key, "key");
            j = dbA.f5821a.getLong(key, -1L);
        } catch (Exception unused) {
        }
        short s = ((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)) == 0 ? null : Long.valueOf(j)) == null ? (short) 2503 : (short) 2504;
        HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("trigger", interfaceC4955wl.a()), TuplesKt.to("errorCode", Short.valueOf(s)));
        C4589jm c4589jm2 = C4589jm.f6516a;
        C4589jm.b("SynapseCollectorTriggered", mapHashMapOf2, EnumC4704nm.f6602a);
        return true;
    }

    public final boolean a(Context context, String collectorId, int i) {
        try {
            Ml ml = Ml.f6036a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(collectorId, "collectorId");
            Db dbA = Vl.a(context);
            String key = Vl.c(collectorId);
            Intrinsics.checkNotNullParameter(key, "key");
            long j = dbA.f5821a.getLong(key, -1L);
            Long lValueOf = j == -1 ? null : Long.valueOf(j);
            return lValueOf == null || System.currentTimeMillis() - lValueOf.longValue() > ((long) i) * 1000;
        } catch (Exception unused) {
            String str = "Store read failed for '" + collectorId + "' lastRunAt - skipping.";
            return false;
        }
    }

    public final boolean a(Context context, InterfaceC4955wl interfaceC4955wl, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig) {
        try {
            if (interfaceC4955wl.a(synapseCollectorConfig) == null) {
                return false;
            }
            try {
                Ml ml = Ml.f6036a;
                String collectorId = interfaceC4955wl.a();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(collectorId, "collectorId");
                Db dbA = Vl.a(context);
                String key = Vl.a(collectorId);
                Intrinsics.checkNotNullParameter(key, "key");
                if (dbA.f5821a.getString(key, null) == null) {
                    return false;
                }
                return !Intrinsics.areEqual(r4, r6);
            } catch (Exception unused) {
                String str = "Store read failed for '" + interfaceC4955wl.a() + "' fingerprint - skipping config-change trigger.";
                return false;
            }
        } catch (Exception unused2) {
            String str2 = "getConfigFingerprint threw for '" + interfaceC4955wl.a() + "'.";
            return false;
        }
    }

    public final ArrayList a(Context context, SignalsConfig signalsConfig, List collectors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalsConfig, "signalsConfig");
        Intrinsics.checkNotNullParameter(collectors, "collectors");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectors.iterator();
        while (it.hasNext()) {
            InterfaceC4955wl interfaceC4955wl = (InterfaceC4955wl) it.next();
            SignalsConfig.SynapseCollectorConfig synapseCollectorConfigA = interfaceC4955wl.a(signalsConfig);
            Pair pair = null;
            if (synapseCollectorConfigA == null) {
                String str = "Skipping '" + interfaceC4955wl.a() + "': no config.";
            } else if (a(context, interfaceC4955wl.a(), synapseCollectorConfigA)) {
                String str2 = "Skipping '" + interfaceC4955wl.a() + "': permanently blocked after max retries.";
            } else if (b(context, interfaceC4955wl, synapseCollectorConfigA)) {
                pair = TuplesKt.to(interfaceC4955wl, synapseCollectorConfigA);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }
}
