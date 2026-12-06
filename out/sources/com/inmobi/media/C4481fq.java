package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: renamed from: com.inmobi.media.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4481fq extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6439a;
    public /* synthetic */ Object b;
    public final /* synthetic */ WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4481fq(WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.c = weakReference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4481fq c4481fq = new C4481fq(this.c, continuation);
        c4481fq.b = obj;
        return c4481fq;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4481fq c4481fq = new C4481fq(this.c, (Continuation) obj2);
        c4481fq.b = (CoroutineScope) obj;
        return c4481fq.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6439a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.b;
            AbstractC4509gq abstractC4509gq = (AbstractC4509gq) this.c.get();
            if (abstractC4509gq == null) {
                return Unit.INSTANCE;
            }
            long jC = abstractC4509gq.c();
            this.b = coroutineScope2;
            this.f6439a = 1;
            if (DelayKt.delay(jC, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.b;
            ResultKt.throwOnFailure(obj);
        }
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            return Unit.INSTANCE;
        }
        AbstractC4509gq abstractC4509gq2 = (AbstractC4509gq) this.c.get();
        if (abstractC4509gq2 == null) {
            return Unit.INSTANCE;
        }
        if (abstractC4509gq2.g.get()) {
            return Unit.INSTANCE;
        }
        abstractC4509gq2.b.removeCallbacks((RunnableC4397cq) abstractC4509gq2.i.getValue());
        abstractC4509gq2.b.post((RunnableC4397cq) abstractC4509gq2.i.getValue());
        return Unit.INSTANCE;
    }
}
