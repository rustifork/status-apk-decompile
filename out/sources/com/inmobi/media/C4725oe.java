package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4725oe extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4753pe f6618a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4725oe(C4753pe c4753pe, Continuation continuation) {
        super(2, continuation);
        this.f6618a = c4753pe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4725oe(this.f6618a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4725oe(this.f6618a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Y9 y9L = this.f6618a.l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeLoadedState", "Initialize - notifying publisher of load success");
        }
        C4753pe c4753pe = this.f6618a;
        Hd hd = c4753pe.i;
        C4386cf c4386cf = c4753pe.f;
        H h = c4753pe.f6852a.b;
        hd.a(c4386cf, new AdMetaInfo(h.e, h.l));
        return Unit.INSTANCE;
    }
}
