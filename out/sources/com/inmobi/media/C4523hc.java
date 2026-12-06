package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4523hc extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6467a;
    public final /* synthetic */ C4313a b;
    public final /* synthetic */ AbstractC4552ic c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4523hc(C4313a c4313a, AbstractC4552ic abstractC4552ic, Continuation continuation) {
        super(2, continuation);
        this.b = c4313a;
        this.c = abstractC4552ic;
    }

    public static final Unit a(AbstractC4552ic abstractC4552ic, X x) {
        abstractC4552ic.m.a(x);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4523hc(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4523hc(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6467a;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C4313a c4313a = this.b;
                final AbstractC4552ic abstractC4552ic = this.c;
                Function1 function1 = new Function1() { // from class: com.inmobi.media.hc$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C4523hc.a(abstractC4552ic, (X) obj2);
                    }
                };
                this.f6467a = 1;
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
            this.c.f6422a.getClass();
            AbstractC4552ic abstractC4552ic2 = this.c;
            AbstractC4426e0.a("native", abstractC4552ic2.d.h, adResponse, abstractC4552ic2.e);
            Z9 z9 = this.c.e;
            if (z9 != null) {
                z9.a("AUM-LoadResponseState", "AdResponse Parse Success");
            }
            this.c.a(adResponse);
        } catch (Z e) {
            Z9 z92 = this.c.e;
            if (z92 != null) {
                z92.b("AUM-LoadResponseState", "AdResponse Parse Failure " + e);
            }
            AbstractC4552ic abstractC4552ic3 = this.c;
            abstractC4552ic3.getClass();
            W w = e.b;
            if (w instanceof C5008yk) {
                C4682n0 c4682n0 = abstractC4552ic3.g;
                BuildersKt__Builders_commonKt.launch$default(c4682n0.f6585a, null, null, new C4654m0(c4682n0, null), 3, null);
                abstractC4552ic3.a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 0)), e.f6303a);
            } else if (w instanceof C4602k7) {
                abstractC4552ic3.a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Short.valueOf(((C4602k7) w).f6526a))), e.f6303a);
            } else if (w instanceof C4631l7) {
                abstractC4552ic3.a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Short.valueOf((short) ((C4631l7) w).f6547a))), e.f6303a);
            } else {
                if (!(w instanceof C4954wk)) {
                    throw new NoWhenBranchMatchedException();
                }
                abstractC4552ic3.a(((C4954wk) w).f6800a, e.f6303a);
            }
        }
        return Unit.INSTANCE;
    }
}
