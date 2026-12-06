package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
public final class T2 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U2 f6177a;
    public final /* synthetic */ AbstractC4451eo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T2(U2 u2, AbstractC4451eo abstractC4451eo, Continuation continuation) {
        super(2, continuation);
        this.f6177a = u2;
        this.b = abstractC4451eo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new T2(this.f6177a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new T2(this.f6177a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        U2 u2 = this.f6177a;
        AbstractC4451eo abstractC4451eo = this.b;
        int i = U2.h;
        u2.b(abstractC4451eo);
        return Unit.INSTANCE;
    }
}
