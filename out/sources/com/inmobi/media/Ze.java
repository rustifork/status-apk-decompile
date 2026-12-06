package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
public final class Ze extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4357bf f6311a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ze(C4357bf c4357bf, Continuation continuation) {
        super(2, continuation);
        this.f6311a = c4357bf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Ze(this.f6311a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Ze(this.f6311a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f6311a.g.setActivated(true);
        this.f6311a.g.setFocusable(true);
        C4357bf c4357bf = this.f6311a;
        if (c4357bf.i) {
            c4357bf.a();
        } else {
            AbstractC4772q5.a(c4357bf.b, new C4329af(c4357bf, null));
        }
        return Unit.INSTANCE;
    }
}
