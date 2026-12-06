package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4671mh extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6578a;
    public final /* synthetic */ C4699nh b;
    public final /* synthetic */ Vg c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4671mh(C4699nh c4699nh, Vg vg, Continuation continuation) {
        super(2, continuation);
        this.b = c4699nh;
        this.c = vg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4671mh(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4671mh(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6578a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4699nh c4699nh = this.b;
            String str = this.c.e;
            Oj oj = c4699nh.b;
            if (oj != null) {
                oj.b(str);
            }
            C4699nh c4699nh2 = this.b;
            Vg vg = this.c;
            this.f6578a = 1;
            c4699nh2.getClass();
            if (C4699nh.a(vg, this) == coroutine_suspended) {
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
