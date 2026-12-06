package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4400d1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC4484g1 f6386a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4400d1(AbstractC4484g1 abstractC4484g1, Continuation continuation) {
        super(2, continuation);
        this.f6386a = abstractC4484g1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4400d1(this.f6386a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4400d1(this.f6386a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            AdSession adSession = this.f6386a.c;
            if (adSession != null) {
                adSession.start();
            }
        } catch (Exception e) {
            AbstractC4484g1 abstractC4484g1 = this.f6386a;
            abstractC4484g1.c = null;
            Y9 y9 = abstractC4484g1.b;
            if (y9 != null) {
                ((Z9) y9).a(AbstractC4484g1.f, "AdSession start error " + e);
            }
        }
        return Unit.INSTANCE;
    }
}
