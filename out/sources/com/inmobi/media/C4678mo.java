package com.inmobi.media;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4678mo extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bo f6582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4678mo(Bo bo, Continuation continuation) {
        super(2, continuation);
        this.f6582a = bo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4678mo(this.f6582a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4678mo(this.f6582a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ViewGroup viewGroup = this.f6582a.j;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        return Unit.INSTANCE;
    }
}
