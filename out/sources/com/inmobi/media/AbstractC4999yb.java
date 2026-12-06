package com.inmobi.media;

import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: com.inmobi.media.yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4999yb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f6837a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.yb$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC4999yb.a();
        }
    });

    public static final C4972xb a() {
        return new C4972xb(CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) L.f5996a).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))));
    }
}
