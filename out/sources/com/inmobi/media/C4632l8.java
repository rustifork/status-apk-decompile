package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4632l8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6548a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4632l8(Continuation continuation, C4803r8 c4803r8) {
        super(2, continuation);
        this.f6548a = c4803r8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4632l8(continuation, this.f6548a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4632l8((Continuation) obj2, this.f6548a).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f6548a.f6679n.stop();
        this.f6548a.f6679n.clearMediaItems();
        this.f6548a.f6679n.release();
        this.f6548a.z.a();
        this.f6548a.y.d.d();
        return Unit.INSTANCE;
    }
}
