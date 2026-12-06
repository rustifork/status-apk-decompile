package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4414df extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4895uf f6395a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4414df(C4895uf c4895uf, Continuation continuation) {
        super(2, continuation);
        this.f6395a = c4895uf;
    }

    public static final Unit a(C4895uf c4895uf, short s) {
        Y9 y9L = c4895uf.l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeRenderedState", "onAssetClickEvent " + ((int) s));
        }
        ((Sd) c4895uf.b.m.getValue()).a(s);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4414df(this.f6395a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4414df(this.f6395a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        C4729oi c4729oi = (C4729oi) this.f6395a.b.o.getValue();
        final C4895uf c4895uf = this.f6395a;
        C4672mi c4672mi = c4895uf.b.c;
        Function1 function1 = new Function1() { // from class: com.inmobi.media.df$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C4414df.a(c4895uf, ((Short) obj2).shortValue());
            }
        };
        c4729oi.getClass();
        C4729oi.a(c4672mi, function1);
        return Unit.INSTANCE;
    }
}
