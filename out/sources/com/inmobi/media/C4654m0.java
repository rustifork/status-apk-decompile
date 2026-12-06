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

/* JADX INFO: renamed from: com.inmobi.media.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4654m0 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4682n0 f6564a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4654m0(C4682n0 c4682n0, Continuation continuation) {
        super(2, continuation);
        this.f6564a = c4682n0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4654m0(this.f6564a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4654m0(this.f6564a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Map mapA = AbstractC4929vm.a(this.f6564a.b);
        long j = this.f6564a.c.b;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        mapA.put("latency", Boxing.boxLong(SystemClock.elapsedRealtime() - j));
        mapA.put("networkType", Y5.o());
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("ServerNoFill", mapA, EnumC4704nm.f6602a);
        return Unit.INSTANCE;
    }
}
