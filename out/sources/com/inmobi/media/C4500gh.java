package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: renamed from: com.inmobi.media.gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4500gh extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC4331ah f6451a;
    public int b;
    public final /* synthetic */ AbstractC4556ih c;
    public final /* synthetic */ Vg d;
    public final /* synthetic */ Semaphore e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4500gh(AbstractC4556ih abstractC4556ih, Vg vg, Semaphore semaphore, Continuation continuation) {
        super(2, continuation);
        this.c = abstractC4556ih;
        this.d = vg;
        this.e = semaphore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4500gh(this.c, this.d, this.e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4500gh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r1.a((com.inmobi.media.C4388ch) r6, r5) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4331ah interfaceC4331ah;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AbstractC4556ih abstractC4556ih = this.c;
                interfaceC4331ah = abstractC4556ih.b;
                Vg vg = this.d;
                this.f6451a = interfaceC4331ah;
                this.b = 1;
                obj = abstractC4556ih.a(vg, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.e.release();
                return Unit.INSTANCE;
            }
            interfaceC4331ah = this.f6451a;
            ResultKt.throwOnFailure(obj);
            this.f6451a = null;
            this.b = 2;
        } catch (Throwable th) {
            this.e.release();
            throw th;
        }
    }
}
