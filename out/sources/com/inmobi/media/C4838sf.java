package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: renamed from: com.inmobi.media.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4838sf extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6709a;
    public final /* synthetic */ C4895uf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4838sf(C4895uf c4895uf, Continuation continuation) {
        super(2, continuation);
        this.b = c4895uf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4838sf(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4838sf(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6709a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Y9 y9L = this.b.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeRenderedState", "Track Views Attached to Telemetry Started - waiting for window state change");
            }
            MutableStateFlow mutableStateFlow = ((Mq) this.b.b.l.getValue()).b;
            C4810rf c4810rf = new C4810rf(null);
            this.f6709a = 1;
            if (FlowKt.first(mutableStateFlow, c4810rf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        C4922vf c4922vf = this.b.b;
        c4922vf.b.b = true;
        c4922vf.f.b.e.a(Uf.f6207a);
        C4895uf c4895uf = this.b;
        Wd.a(c4895uf.b.c, c4895uf.l());
        C4399d0 c4399d0 = this.b.f6852a.f6827a.d;
        c4399d0.getClass();
        c4399d0.e = SystemClock.elapsedRealtime();
        Dd dd = (Dd) this.b.b.g.f.getValue();
        C4672mi publisherNativeViewData = this.b.b.c;
        dd.getClass();
        Intrinsics.checkNotNullParameter(publisherNativeViewData, "publisherNativeViewData");
        Map mapA = AbstractC4929vm.a(dd.f5823a);
        ViewGroup parentView = publisherNativeViewData.f6579a.getParentView();
        int i2 = 0;
        for (Pair pair : Wd.a(publisherNativeViewData)) {
            View view = (View) pair.component1();
            short sShortValue = ((Number) pair.component2()).shortValue();
            if (view != null && view.getVisibility() == 0 && Jp.a(view, parentView)) {
                i2 |= 1 << sShortValue;
            }
        }
        mapA.put("viewState", Integer.valueOf(i2));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("ViewStateOnParentAttached", mapA, EnumC4704nm.f6602a);
        return Unit.INSTANCE;
    }
}
