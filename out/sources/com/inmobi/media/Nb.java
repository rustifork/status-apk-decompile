package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
public final class Nb extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f6053a;
    public final /* synthetic */ Mb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nb(LinkedHashMap linkedHashMap, Mb mb, Continuation continuation) {
        super(2, continuation);
        this.f6053a = linkedHashMap;
        this.b = mb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Nb(this.f6053a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Nb(this.f6053a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f6053a.put("networkType", Y5.o());
        String str = this.b.f6027a;
        LinkedHashMap linkedHashMap = this.f6053a;
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b(str, linkedHashMap, EnumC4704nm.f6602a);
        return Unit.INSTANCE;
    }
}
