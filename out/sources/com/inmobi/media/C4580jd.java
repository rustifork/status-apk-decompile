package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4580jd extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4637ld f6509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4580jd(C4637ld c4637ld, Continuation continuation) {
        super(2, continuation);
        this.f6509a = c4637ld;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4580jd(this.f6509a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4580jd(this.f6509a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Z9 z9 = this.f6509a.f6553a;
        if (z9 != null) {
            z9.a("MediaViewManager", "destroy called");
        }
        G2 g2 = this.f6509a.b;
        if (g2 != null) {
            g2.a();
        }
        this.f6509a.b = null;
        return Unit.INSTANCE;
    }
}
