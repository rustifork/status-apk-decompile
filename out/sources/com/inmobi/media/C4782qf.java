package com.inmobi.media;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: renamed from: com.inmobi.media.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4782qf extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6659a;
    public final /* synthetic */ C4895uf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4782qf(C4895uf c4895uf, Continuation continuation) {
        super(2, continuation);
        this.b = c4895uf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4782qf(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4782qf(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6659a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Y9 y9L = this.b.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeRenderedState", "MRC50 Tracking Started");
            }
            Flow flowB = ((Fe) this.b.b.k.getValue()).f5869a.b();
            C4754pf c4754pf = new C4754pf(null);
            this.f6659a = 1;
            if (FlowKt.first(flowB, c4754pf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Y9 y9L2 = this.b.l();
        if (y9L2 != null) {
            ((Z9) y9L2).a("NativeRenderedState", "MRC50 Event Occurred");
        }
        C4922vf c4922vf = this.b.b;
        c4922vf.b.d = true;
        Map mapA = AbstractC4929vm.a(((Dd) c4922vf.g.f.getValue()).f5823a);
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("MRCViewable50Rendered", mapA, EnumC4704nm.f6602a);
        this.b.b.f.b.g.a(Uf.f6207a);
        ((Fe) this.b.b.k.getValue()).f5869a.a();
        return Unit.INSTANCE;
    }
}
