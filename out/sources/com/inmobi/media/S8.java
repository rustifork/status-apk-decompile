package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
public final class S8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U8 f6159a;
    public final /* synthetic */ InterfaceC4901ul b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S8(U8 u8, InterfaceC4901ul interfaceC4901ul, Continuation continuation) {
        super(2, continuation);
        this.f6159a = u8;
        this.b = interfaceC4901ul;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new S8(this.f6159a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new S8(this.f6159a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        U8 u8 = this.f6159a;
        u8.f = this.b;
        u8.d.a(u8.h);
        return Unit.INSTANCE;
    }
}
