package com.inmobi.media;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4958wo extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6803a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Bo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4958wo(Bo bo, Continuation continuation) {
        super(2, continuation);
        this.c = bo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4958wo c4958wo = new C4958wo(this.c, continuation);
        c4958wo.b = obj;
        return c4958wo;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4958wo c4958wo = new C4958wo(this.c, (Continuation) obj2);
        c4958wo.b = (AbstractC4451eo) obj;
        return c4958wo.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mediaEvent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6803a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC4451eo abstractC4451eo = (AbstractC4451eo) this.b;
            MutableSharedFlow mutableSharedFlow = this.c.d;
            this.b = abstractC4451eo;
            this.f6803a = 1;
            if (mutableSharedFlow.emit(abstractC4451eo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mediaEvent = abstractC4451eo;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaEvent = (AbstractC4451eo) this.b;
            ResultKt.throwOnFailure(obj);
        }
        Ep ep = this.c.c.g;
        Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
        if (mediaEvent instanceof Po) {
            Map mapA = AbstractC4929vm.a(ep.f5853a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("VideoLoadStarted", mapA, EnumC4704nm.f6602a);
        } else if (mediaEvent instanceof So) {
            Map mapA2 = AbstractC4929vm.a(ep.f5853a);
            C4589jm c4589jm2 = C4589jm.f6516a;
            C4589jm.b("VideoLoadSuccess", mapA2, EnumC4704nm.f6602a);
        } else if (mediaEvent instanceof C5013yp) {
            boolean[] zArr = ep.b;
            if (!zArr[0]) {
                zArr[0] = true;
                Map mapA3 = AbstractC4929vm.a(ep.f5853a);
                C4589jm c4589jm3 = C4589jm.f6516a;
                C4589jm.b("VideoStart", mapA3, EnumC4704nm.f6602a);
            }
        } else if (mediaEvent instanceof Ko) {
            boolean[] zArr2 = ep.b;
            if (!zArr2[1]) {
                zArr2[1] = true;
                Map mapA4 = AbstractC4929vm.a(ep.f5853a);
                C4589jm c4589jm4 = C4589jm.f6516a;
                C4589jm.b("VideoFirstQuartile", mapA4, EnumC4704nm.f6602a);
            }
        } else if (mediaEvent instanceof C4959wp) {
            boolean[] zArr3 = ep.b;
            if (!zArr3[2]) {
                zArr3[2] = true;
                Map mapA5 = AbstractC4929vm.a(ep.f5853a);
                C4589jm c4589jm5 = C4589jm.f6516a;
                C4589jm.b("VideoSecondQuartile", mapA5, EnumC4704nm.f6602a);
            }
        } else if (mediaEvent instanceof Fp) {
            boolean[] zArr4 = ep.b;
            if (!zArr4[3]) {
                zArr4[3] = true;
                Map mapA6 = AbstractC4929vm.a(ep.f5853a);
                C4589jm c4589jm6 = C4589jm.f6516a;
                C4589jm.b("VideoThirdQuartile", mapA6, EnumC4704nm.f6602a);
            }
        } else if (mediaEvent instanceof C4367bo) {
            boolean[] zArr5 = ep.b;
            if (!zArr5[4]) {
                zArr5[4] = true;
                Map mapA7 = AbstractC4929vm.a(ep.f5853a);
                C4589jm c4589jm7 = C4589jm.f6516a;
                C4589jm.b("VideoComplete", mapA7, EnumC4704nm.f6602a);
            }
        } else if (mediaEvent instanceof C4395co) {
            ((C4395co) mediaEvent).getClass();
            Map mutableMap = MapsKt.toMutableMap(AbstractC4929vm.a(ep.f5853a));
            mutableMap.put("errorCode", (short) 66);
            C4589jm c4589jm8 = C4589jm.f6516a;
            C4589jm.b("VideoLoadFailure", mutableMap, EnumC4704nm.f6602a);
        }
        Yn yn = this.c.c.f;
        Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
        if (mediaEvent instanceof So) {
            yn.b.d = AbstractC4874tn.a(((So) mediaEvent).f6173a);
            yn.c.f.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4395co) {
            ((C4395co) mediaEvent).getClass();
            yn.c.m.a(new Tq(MapsKt.mapOf(TuplesKt.to("[ERRORCODE]", String.valueOf(TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE))), null, 2));
        } else if (mediaEvent instanceof C5013yp) {
            String str = ((C5013yp) mediaEvent).b;
            if (yn.f6300a.incrementAndGet() > 1) {
                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("trigger", str));
                C4589jm c4589jm9 = C4589jm.f6516a;
                C4589jm.b("MultipleVideoReadyFired", mapMutableMapOf, EnumC4704nm.f6602a);
            }
            C5001yd c5001yd = yn.c.g;
            Uf uf = Uf.f6207a;
            c5001yd.a(uf);
            yn.c.h.a(uf);
        } else if (mediaEvent instanceof C4932vp) {
            yn.c.l.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4396cp) {
            yn.c.k.a(Uf.f6207a);
        } else if (mediaEvent instanceof Ko) {
            yn.c.b.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4959wp) {
            yn.c.c.a(Uf.f6207a);
        } else if (mediaEvent instanceof Fp) {
            yn.c.d.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4367bo) {
            yn.c.e.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4651lp) {
            yn.b.e = ((C4651lp) mediaEvent).f6562a;
            yn.c.f6276n.a(Uf.f6207a);
        } else if (mediaEvent instanceof C4626l2) {
            if (((C4626l2) mediaEvent).f6542a) {
                yn.c.i.a(Uf.f6207a);
            } else {
                yn.c.j.a(Uf.f6207a);
            }
        } else if (mediaEvent instanceof C4965x4) {
            yn.c.o.a(new Tq(null, ((C4965x4) mediaEvent).f6809a, 1));
        }
        return Unit.INSTANCE;
    }
}
