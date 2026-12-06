package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4519h8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6463a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4519h8(Continuation continuation, C4803r8 c4803r8) {
        super(2, continuation);
        this.f6463a = c4803r8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4519h8(continuation, this.f6463a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4519h8((Continuation) obj2, this.f6463a).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f6463a.f6679n.pause();
        this.f6463a.x.a();
        C4942w8 c4942w8 = this.f6463a.y;
        c4942w8.b.setVolume(0.0f);
        c4942w8.d.a();
        C4803r8 c4803r8 = this.f6463a;
        c4803r8.j.set(Kh.e);
        C4803r8 c4803r82 = this.f6463a;
        c4803r82.a(new C4396cp(c4803r82.f6679n.getCurrentPosition()));
        return Unit.INSTANCE;
    }
}
