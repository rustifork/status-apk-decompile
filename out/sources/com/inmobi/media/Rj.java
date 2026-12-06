package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
public final class Rj extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Tj f6144a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rj(Tj tj, Continuation continuation) {
        super(2, continuation);
        this.f6144a = tj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Rj(this.f6144a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Rj(this.f6144a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Tj tj = this.f6144a;
        if (tj.a(tj.c.b)) {
            Y9 y9L = this.f6144a.l();
            if (y9L != null) {
                ((Z9) y9L).b("AUM-RenderedState", "onAdImpression callback blocked.");
            }
        } else {
            this.f6144a.d.onAdImpression(null);
        }
        return Unit.INSTANCE;
    }
}
