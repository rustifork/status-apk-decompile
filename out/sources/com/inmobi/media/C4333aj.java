package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.inmobi.media.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4333aj extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4445ej f6339a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4333aj(C4445ej c4445ej, Continuation continuation) {
        super(1, continuation);
        this.f6339a = c4445ej;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C4333aj(this.f6339a, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C4333aj(this.f6339a, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        int andIncrement = this.f6339a.k.getAndIncrement();
        this.f6339a.getClass();
        String str = "saving checkpoint - " + (andIncrement + 1);
        this.f6339a.a(false);
        return Unit.INSTANCE;
    }
}
