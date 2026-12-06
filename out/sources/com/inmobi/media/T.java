package com.inmobi.media;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
public final class T extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f6175a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(V v, Continuation continuation) {
        super(1, continuation);
        this.f6175a = v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new T(this.f6175a, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new T(this.f6175a, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Object objA = AbstractC4544i4.a(new S(this.f6175a));
        V v = this.f6175a;
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
        if (thM15027exceptionOrNullimpl != null) {
            v.a(thM15027exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
