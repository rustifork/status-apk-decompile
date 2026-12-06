package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4609kd extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6530a;
    public final /* synthetic */ C4637ld b;
    public final /* synthetic */ Z6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4609kd(C4637ld c4637ld, Z6 z6, Continuation continuation) {
        super(2, continuation);
        this.b = c4637ld;
        this.c = z6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4609kd(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4609kd(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r1.a(r13, r12) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        G2 bo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6530a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4637ld c4637ld = this.b;
            Y6 y6 = c4637ld.d;
            Z6 experienceModel = this.c;
            y6.getClass();
            Intrinsics.checkNotNullParameter(experienceModel, "experienceModel");
            if (experienceModel instanceof C4588jl) {
                bo = new C4560il(y6.f6286a, y6.b, (C4588jl) experienceModel, y6.c, y6.d);
            } else {
                if (!(experienceModel instanceof Co)) {
                    throw new NoWhenBranchMatchedException();
                }
                bo = new Bo(y6.f6286a, y6.b, (Co) experienceModel, y6.c, y6.d);
            }
            c4637ld.b = bo;
            G2 g2 = this.b.b;
            if (g2 != null) {
                this.f6530a = 1;
                if (g2.a(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.b.c;
            }
            ResultKt.throwOnFailure(obj);
        }
        C4637ld c4637ld2 = this.b;
        G2 g22 = c4637ld2.b;
        if (g22 != null) {
            MediaView mediaView = c4637ld2.c;
            this.f6530a = 2;
        }
        return this.b.c;
    }
}
