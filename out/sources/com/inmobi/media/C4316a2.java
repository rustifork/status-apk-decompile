package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4316a2 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4344b2 f6322a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316a2(C4344b2 c4344b2, Continuation continuation) {
        super(2, continuation);
        this.f6322a = c4344b2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4316a2(this.f6322a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4316a2(this.f6322a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C4344b2 c4344b2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        boolean z = 0;
        z = 0;
        try {
            try {
                C4344b2 c4344b22 = this.f6322a;
                c4344b22.c = c4344b22.f6347a.invoke();
                c4344b2 = this.f6322a;
            } catch (Exception e) {
                String str = "Exception occurred while refreshing property value: " + e.getMessage();
                c4344b2 = this.f6322a;
            }
            c4344b2.d.set(false);
            z = Unit.INSTANCE;
            return z;
        } catch (Throwable th) {
            this.f6322a.d.set(z);
            throw th;
        }
    }
}
