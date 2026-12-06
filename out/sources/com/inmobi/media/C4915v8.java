package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4915v8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4942w8 f6767a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4915v8(C4942w8 c4942w8, Continuation continuation) {
        super(2, continuation);
        this.f6767a = c4942w8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4915v8(this.f6767a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4915v8(this.f6767a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.f6767a.d.e()) {
            C4942w8 c4942w8 = this.f6767a;
            c4942w8.b.setVolume(1.0f);
            AbstractC4772q5.a(c4942w8.c, c4942w8.f6790a, new C4626l2(1.0f, false));
            c4942w8.e = false;
        } else {
            this.f6767a.a();
        }
        return Unit.INSTANCE;
    }
}
