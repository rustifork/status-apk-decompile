package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.inmobi.media.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4708nq extends T0 {
    public final Mf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4708nq(Mf networkRequest, Z9 z9) {
        super(z9);
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        this.b = networkRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.T0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        C4680mq c4680mq;
        if (continuation instanceof C4680mq) {
            c4680mq = (C4680mq) continuation;
            int i = c4680mq.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4680mq.c = i - Integer.MIN_VALUE;
            } else {
                c4680mq = new C4680mq(this, (ContinuationImpl) continuation);
            }
        }
        Object objA = c4680mq.f6584a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4680mq.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            C4851t0 c4851t0 = C4851t0.f6719a;
            Mf mf = this.b;
            c4680mq.c = 1;
            objA = c4851t0.a(mf, c4680mq);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Of of = (Of) objA;
        IntRange intRange = Tf.f6187a;
        Intrinsics.checkNotNullParameter(of, "<this>");
        return of.d().string(Charsets.UTF_8);
    }

    @Override // com.inmobi.media.T0
    public final Unit a(AdResponse adResponse, Function1 function1) {
        String str = "validateAdResponse: " + adResponse;
        X0.a(adResponse, this.f6176a, function1);
        return Unit.INSTANCE;
    }
}
