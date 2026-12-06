package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: renamed from: com.inmobi.media.so, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4847so extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6716a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Flow c;
    public final /* synthetic */ Bo d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4847so(Flow flow, Continuation continuation, Bo bo) {
        super(2, continuation);
        this.c = flow;
        this.d = bo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4847so c4847so = new C4847so(this.c, continuation, this.d);
        c4847so.b = obj;
        return c4847so;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4847so) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6716a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.b;
            Flow flow = this.c;
            C4819ro c4819ro = new C4819ro(coroutineScope, this.d);
            this.f6716a = 1;
            if (flow.collect(c4819ro, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
