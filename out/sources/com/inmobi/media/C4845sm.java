package com.inmobi.media;

import android.os.Build;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4845sm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TelemetryConfig f6715a;

    public C4845sm(TelemetryConfig telemetryConfig) {
        Intrinsics.checkNotNullParameter(telemetryConfig, "telemetryConfig");
        this.f6715a = telemetryConfig;
        ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{150, 152}, new Function1() { // from class: com.inmobi.media.sm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4845sm.a(this.f$0, (C4458f3) obj);
            }
        });
    }

    public static final Unit a(C4845sm c4845sm, C4458f3 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        switch (it.f6425a) {
            case 150:
                Map map = it.c;
                Object obj = map != null ? map.get("data") : null;
                c4845sm.a("CrashEventOccurred", obj instanceof C4884u5 ? (C4884u5) obj : null);
                break;
            case 151:
                Map map2 = it.c;
                Object obj2 = map2 != null ? map2.get("data") : null;
                C4652lq c4652lq = obj2 instanceof C4652lq ? (C4652lq) obj2 : null;
                c4845sm.getClass();
                if (c4652lq != null && AbstractC4903un.a(c4652lq)) {
                    Y5.f6284a.getClass();
                    if (!Y5.t()) {
                        c4845sm.a("MainThreadBlockedEvent", c4652lq);
                    }
                }
                break;
            case 152:
                Map map3 = it.c;
                Object obj3 = map3 != null ? map3.get("data") : null;
                c4845sm.a(obj3 instanceof T1 ? (T1) obj3 : null);
                break;
        }
        return Unit.INSTANCE;
    }

    public final void a(T1 t1) {
        if (Build.VERSION.SDK_INT < 30 || t1 == null || t1.g != 6) {
            return;
        }
        a("ANREvent", t1);
    }

    public final void a(String str, Ca ca) {
        if (this.f6715a.getPriorityEventsList().contains(str) && ca != null && AbstractC4903un.a(ca)) {
            C4589jm.b(str, new LinkedHashMap(), EnumC4704nm.f6602a);
        }
    }
}
