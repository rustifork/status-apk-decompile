package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class O6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f6070a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.O6$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return O6.a();
        }
    });

    public static final CoroutineScope a() {
        Intrinsics.checkNotNullExpressionValue("O6", "TAG");
        Intrinsics.checkNotNullParameter("O6", "name");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC4692na("O6", false));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceNewSingleThreadExecutor));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(F6 eventPayload, String url, int i, int i2, long j, Nm nm, M6 m6, boolean z) throws InterruptedException {
        long jPow;
        Intrinsics.checkNotNullExpressionValue("O6", "TAG");
        if (Sf.a() != null || !AbstractC4674mk.d.get()) {
            Intrinsics.checkNotNullExpressionValue("O6", "TAG");
            m6.getClass();
            Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
            String TAG = m6.e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            BuildersKt__BuildersKt.runBlocking$default(null, new I6(eventPayload, false, m6, null), 1, null);
            m6.a(System.currentTimeMillis());
            if (m6.d != null) {
                ArrayList eventIds = eventPayload.f5862a;
                Intrinsics.checkNotNullParameter(eventIds, "eventIds");
                Integer num = AbstractC4733om.c;
                if (num != null && eventIds.contains(Integer.valueOf(num.intValue()))) {
                    AbstractC4733om.c = null;
                }
            }
            m6.f.set(false);
            return;
        }
        if (url != null) {
            String payload = eventPayload.b;
            int i3 = i - i2;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(url, "url");
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("payload", payload));
            Intrinsics.checkNotNullParameter(mapHashMapOf, "<this>");
            JSONObject jSONObjectB = AbstractC5023z7.b();
            if (jSONObjectB != null) {
                String string = jSONObjectB.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                mapHashMapOf.put("consentObject", string);
            }
            Li.a(mapHashMapOf);
            Mf mf = new Mf(url, i3 > 0 ? MapsKt.mapOf(TuplesKt.to("X-im-retry-count", String.valueOf(i3))) : null, null, new B7(mapHashMapOf, 0), null, 52);
            if (z) {
                jPow = i2 != i ? ((long) Math.pow(2.0d, i3)) * j : 0L;
            } else if (i2 != i) {
                jPow = j;
            }
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) f6070a.getValue(), null, null, new N6(jPow, mf, i2, eventPayload, url, i, j, nm, m6, z, null), 3, null);
        }
    }
}
