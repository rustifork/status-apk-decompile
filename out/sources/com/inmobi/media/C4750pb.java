package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4750pb extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4890ub f6634a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4750pb(C4890ub c4890ub, Continuation continuation) {
        super(2, continuation);
        this.f6634a = c4890ub;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4750pb(this.f6634a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4750pb(this.f6634a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Y9 y9 = this.f6634a.c;
        if (y9 != null) {
            String str = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((Z9) y9).a(str, "destroyVideoPlayer is called");
        }
        Ej ej = this.f6634a.f6748a;
        ej.c1 = null;
        C4351b9 c4351b9 = ej.a1;
        if (c4351b9 != null) {
            c4351b9.a();
        }
        return Unit.INSTANCE;
    }
}
