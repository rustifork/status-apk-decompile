package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.zp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5041zp extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dp f6870a;
    public final /* synthetic */ InterfaceC4901ul b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5041zp(Dp dp, InterfaceC4901ul interfaceC4901ul, Continuation continuation) {
        super(2, continuation);
        this.f6870a = dp;
        this.b = interfaceC4901ul;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C5041zp(this.f6870a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C5041zp(this.f6870a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Dp dp = this.f6870a;
        dp.h = this.b;
        dp.f.a(dp.j);
        return Unit.INSTANCE;
    }
}
