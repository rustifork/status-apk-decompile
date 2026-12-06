package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: renamed from: com.inmobi.media.sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4848sp extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6717a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C4876tp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4848sp(C4876tp c4876tp, Continuation continuation) {
        super(2, continuation);
        this.c = c4876tp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4848sp c4848sp = new C4848sp(this.c, continuation);
        c4848sp.b = obj;
        return c4848sp;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4848sp c4848sp = new C4848sp(this.c, (Continuation) obj2);
        c4848sp.b = (CoroutineScope) obj;
        return c4848sp.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[Catch: IllegalStateException -> 0x0041, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0041, blocks: (B:15:0x0034, B:10:0x0022), top: B:25:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:13:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6717a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.b;
        } else {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.b;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (IllegalStateException e) {
                    String str = "Exception in VideoProgressTracker: " + e;
                }
                j = this.c.c;
                this.b = coroutineScope;
                this.f6717a = 2;
                if (DelayKt.delay(j, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.b;
            ResultKt.throwOnFailure(obj);
        }
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            C4876tp c4876tp = this.c;
            this.b = coroutineScope;
            this.f6717a = 1;
            if (C4876tp.a(c4876tp, this) != coroutine_suspended) {
                j = this.c.c;
                this.b = coroutineScope;
                this.f6717a = 2;
                if (DelayKt.delay(j, this) != coroutine_suspended) {
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        return Unit.INSTANCE;
                    }
                }
            }
            return coroutine_suspended;
        }
    }
}
