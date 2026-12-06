package com.inmobi.media;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: com.inmobi.media.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4398d {
    public static void a(final Function0 execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        Lazy lazy = G0.f5881a;
        Function0 execute2 = new Function0() { // from class: com.inmobi.media.d$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4398d.b(execute);
            }
        };
        Intrinsics.checkNotNullParameter(execute2, "execute");
        CoroutineScope CoroutineScope = G0.f;
        if (CoroutineScope == null) {
            Intrinsics.checkNotNullParameter("AdQualityComponent-aqBeacon", "name");
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC4692na("AdQualityComponent-aqBeacon", false));
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            CoroutineScope = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceNewSingleThreadExecutor).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
            G0.f = CoroutineScope;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new E0(execute2, null), 3, null);
    }

    public static final Unit b(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
