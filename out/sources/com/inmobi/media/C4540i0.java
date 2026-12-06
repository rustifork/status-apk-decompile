package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4540i0 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f6482a;
    public final /* synthetic */ C4682n0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4540i0(C4682n0 c4682n0, Map map, Continuation continuation) {
        super(2, continuation);
        this.f6482a = map;
        this.b = c4682n0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4540i0(this.b, this.f6482a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Map map = this.f6482a;
        return new C4540i0(this.b, map, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        long jElapsedRealtime;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Object obj2 = this.f6482a.get("errorCode");
        Short sh = obj2 instanceof Short ? (Short) obj2 : null;
        Map mapA = AbstractC4929vm.a(this.b.b);
        C4682n0 c4682n0 = this.b;
        if (sh != null && sh.shortValue() == 2138) {
            j = c4682n0.c.c;
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if ((sh == null || sh.shortValue() != 2139) && (sh == null || sh.shortValue() != 2203)) {
            j = c4682n0.c.f6385a;
            CoroutineScope coroutineScope2 = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = c4682n0.c.e;
            CoroutineScope coroutineScope3 = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        mapA.put("latency", Boxing.boxLong(jElapsedRealtime - j));
        mapA.putAll(this.f6482a);
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdLoadFailed", mapA, EnumC4704nm.f6602a);
        return Unit.INSTANCE;
    }
}
