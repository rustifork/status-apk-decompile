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

/* JADX INFO: renamed from: com.inmobi.media.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4625l1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6541a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ AbstractC4683n1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4625l1(byte[] bArr, AbstractC4683n1 abstractC4683n1, Continuation continuation) {
        super(2, continuation);
        this.b = bArr;
        this.c = abstractC4683n1;
    }

    public static final Unit a(AbstractC4683n1 abstractC4683n1, X x) {
        AbstractC4683n1.a(abstractC4683n1, x);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4625l1(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4625l1(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6541a;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                byte[] bArr = this.b;
                AbstractC4683n1 abstractC4683n1 = this.c;
                C4313a c4313a = new C4313a(bArr, abstractC4683n1.l.f6808a, abstractC4683n1.i);
                final AbstractC4683n1 abstractC4683n12 = this.c;
                Function1 function1 = new Function1() { // from class: com.inmobi.media.l1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C4625l1.a(abstractC4683n12, (X) obj2);
                    }
                };
                this.f6541a = 1;
                obj = c4313a.a(function1, this);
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
            AbstractC4683n1 abstractC4683n13 = this.c;
            Z9 z9 = abstractC4683n13.i;
            if (z9 != null) {
                C4961x0 c4961x0 = abstractC4683n13.l;
                AbstractC4426e0.a(c4961x0.e, c4961x0.f, adResponse, z9);
            }
            this.c.a(adResponse);
        } catch (Z e) {
            AbstractC4683n1 abstractC4683n14 = this.c;
            W w = e.b;
            if (w instanceof C4954wk) {
                abstractC4683n14.b(((C4954wk) w).f6800a);
            }
            abstractC4683n14.b(e.f6303a, true, (short) 0);
        } catch (Throwable th) {
            Z9 z92 = this.c.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                z92.a("n1", "doAdLoadWork: " + th);
            }
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(th));
            AbstractC4683n1 abstractC4683n15 = this.c;
            abstractC4683n15.getClass();
            abstractC4683n15.b(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2363)));
            abstractC4683n15.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        return Unit.INSTANCE;
    }
}
