package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4568j1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6500a;
    public final /* synthetic */ AbstractC4683n1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4568j1(AbstractC4683n1 abstractC4683n1, Continuation continuation) {
        super(2, continuation);
        this.b = abstractC4683n1;
    }

    public static final Unit a(AbstractC4683n1 abstractC4683n1, X x) {
        AbstractC4683n1.a(abstractC4683n1, x);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4568j1(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4568j1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6500a;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C4708nq c4708nq = new C4708nq(this.b.H(), this.b.i);
                        final AbstractC4683n1 abstractC4683n1 = this.b;
                        Function1 function1 = new Function1() { // from class: com.inmobi.media.j1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C4568j1.a(abstractC4683n1, (X) obj2);
                            }
                        };
                        this.f6500a = 1;
                        obj = c4708nq.a(function1, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    AdResponse adResponse = (AdResponse) obj;
                    AbstractC4683n1 abstractC4683n12 = this.b;
                    Z9 z9 = abstractC4683n12.i;
                    if (z9 != null) {
                        C4961x0 c4961x0 = abstractC4683n12.l;
                        AbstractC4426e0.a(c4961x0.e, c4961x0.f, adResponse, z9);
                    }
                    this.b.a(adResponse);
                } catch (Throwable th) {
                    Z9 z92 = this.b.i;
                    if (z92 != null) {
                        Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                        z92.a("n1", "doAdLoadWork: " + th);
                    }
                    Lazy lazy = Ba.f5784a;
                    Ba.a(new C4570j3(th));
                    AbstractC4683n1 abstractC4683n13 = this.b;
                    abstractC4683n13.getClass();
                    abstractC4683n13.b(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2363)));
                    abstractC4683n13.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                }
            } catch (Z e) {
                AbstractC4683n1.a(this.b, e);
            }
            this.b.b((byte) 0);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            this.b.b((byte) 0);
            throw th2;
        }
    }
}
