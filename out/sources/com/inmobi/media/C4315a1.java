package com.inmobi.media;

import android.util.Log;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4315a1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC4484g1 f6321a;
    public final /* synthetic */ ViewGroup b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4315a1(AbstractC4484g1 abstractC4484g1, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f6321a = abstractC4484g1;
        this.b = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4315a1(this.f6321a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4315a1(this.f6321a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            AdSession adSession = this.f6321a.c;
            if (adSession != null) {
                adSession.registerAdView(this.b);
            }
        } catch (IllegalArgumentException e) {
            Y9 y9 = this.f6321a.b;
            if (y9 != null) {
                ((Z9) y9).a(AbstractC4484g1.f, "Failed to registerAdView. " + Log.getStackTraceString(e));
            }
        }
        return Unit.INSTANCE;
    }
}
