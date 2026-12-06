package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4383cc extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4411dc f6371a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4383cc(C4411dc c4411dc, Continuation continuation) {
        super(2, continuation);
        this.f6371a = c4411dc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4383cc(this.f6371a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4383cc(this.f6371a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        C4411dc c4411dc = this.f6371a;
        Hd hd = c4411dc.f;
        InMobiAdRequestStatus status = c4411dc.e;
        hd.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        hd.onAdLoadFailed(status);
        return Unit.INSTANCE;
    }
}
