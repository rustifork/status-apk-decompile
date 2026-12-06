package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4766q extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y9 f6647a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4766q(Y9 y9, Context context, long j, Continuation continuation) {
        super(2, continuation);
        this.f6647a = y9;
        this.b = context;
        this.c = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4766q(this.f6647a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4766q) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Y9 y9 = this.f6647a;
        if (y9 != null) {
            ((Z9) y9).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (r.b == null) {
            Object systemService = this.b.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            r.b = (AudioManager) systemService;
        }
        r rVar = r.f6670a;
        r.f = AbstractC4487g4.a(r.g, 0L, this.c, new C4738p(null));
        r.a(this.c);
        Context context = this.b;
        r.c = new C4623l();
        AbstractC4487g4.a(context, r.c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
        r.a(Float.valueOf(rVar.a()));
        return Unit.INSTANCE;
    }
}
