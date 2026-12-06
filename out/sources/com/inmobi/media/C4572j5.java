package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4572j5 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6502a;
    public final /* synthetic */ C4967x6 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4572j5(C4967x6 c4967x6, long j, Continuation continuation) {
        super(2, continuation);
        this.b = c4967x6;
        this.c = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4572j5(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4572j5(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6502a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4629l5 c4629l5 = C4629l5.f6545a;
            C4967x6 c4967x6 = this.b;
            int maxAdRecords = C4629l5.c().getContextualData().getMaxAdRecords();
            long j = this.c;
            this.f6502a = 1;
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            C4404d5 c4404d5 = (C4404d5) C4629l5.b.getValue();
            S9 s9 = c4404d5.f6390a;
            C4376c5 c4376c5 = new C4376c5(c4404d5, c4967x6, j, maxAdRecords, null);
            s9.getClass();
            Object objA = s9.a(new R9(s9, c4376c5, null), this);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
            if (objA == coroutine_suspended) {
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
