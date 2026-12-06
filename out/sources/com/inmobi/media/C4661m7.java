package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4661m7 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4689n7 f6570a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4661m7(C4689n7 c4689n7, Continuation continuation) {
        super(2, continuation);
        this.f6570a = c4689n7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4661m7(this.f6570a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4661m7(this.f6570a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        C4689n7 c4689n7 = this.f6570a;
        Hd hd = c4689n7.f;
        InMobiAdRequestStatus status = c4689n7.e;
        hd.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        hd.onAdLoadFailed(status);
        return Unit.INSTANCE;
    }
}
