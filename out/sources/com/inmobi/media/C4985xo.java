package com.inmobi.media;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4985xo extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6824a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Bo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4985xo(Bo bo, Continuation continuation) {
        super(2, continuation);
        this.c = bo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4985xo c4985xo = new C4985xo(this.c, continuation);
        c4985xo.b = obj;
        return c4985xo;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4985xo c4985xo = new C4985xo(this.c, (Continuation) obj2);
        c4985xo.b = (AbstractC4451eo) obj;
        return c4985xo.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6824a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC4451eo abstractC4451eo = (AbstractC4451eo) this.b;
            Bo bo = this.c;
            this.f6824a = 1;
            if (bo.c.b.isEmpty()) {
                Z9 z9 = bo.e;
                if (z9 != null) {
                    z9.a("VideoExperienceManager", "Companion Ads are Empty");
                }
                objWithContext = Unit.INSTANCE;
            } else {
                if (bo.i == null) {
                    bo.i = new C4628l4(bo.f5883a, bo.b, bo.c.h, bo.e);
                    bo.c();
                }
                C4628l4 c4628l4 = bo.i;
                if ((c4628l4 == null || !Intrinsics.areEqual(c4628l4.i, C4686n4.f6589a)) ? false : abstractC4451eo instanceof C4959wp) {
                    C4628l4 c4628l42 = bo.i;
                    if (c4628l42 != null) {
                        c4628l42.a(bo.c.b);
                    }
                } else if (abstractC4451eo instanceof C4367bo) {
                    C4628l4 c4628l43 = bo.i;
                    if (c4628l43 == null) {
                        objWithContext = Unit.INSTANCE;
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                    } else {
                        if (Intrinsics.areEqual(c4628l43.i, C4658m4.f6567a)) {
                            objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C5040zo(bo, c4628l43, null), this);
                            if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                objWithContext = Unit.INSTANCE;
                            }
                        } else {
                            Z9 z92 = bo.e;
                            if (z92 != null) {
                                z92.a("VideoExperienceManager", "Companion Ad is not Available");
                            }
                            Map mapA = AbstractC4929vm.a(bo.c.h.f6788a);
                            C4589jm c4589jm = C4589jm.f6516a;
                            C4589jm.b("CompanionAdDropped", mapA, EnumC4704nm.f6602a);
                            objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C5012yo(c4628l43, null), this);
                            if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                objWithContext = Unit.INSTANCE;
                            }
                        }
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        }
                    }
                }
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
