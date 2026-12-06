package com.inmobi.media;

import android.content.Context;
import android.os.Process;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ik extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5944a;

    public Ik(Continuation continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Ik(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new Ik((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f5944a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(Kk.b, "access$getTAG$p(...)");
            C5036zk c5036zk = C5036zk.f6866a;
            boolean sessionEnabled = Kk.a().getSessionEnabled();
            c5036zk.getClass();
            C5036zk.e = sessionEnabled;
            String string = null;
            if (!sessionEnabled) {
                C5036zk.d = null;
            }
            if (C5036zk.b().isForegroundBackgroundModelEnabled()) {
                C5036zk.f();
            } else if (!C5036zk.h.getAndSet(true)) {
                C5036zk.a(false);
                C5036zk.f = System.currentTimeMillis() - Process.getElapsedCpuTime();
                C5036zk.g();
            }
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "coppa_store");
                Intrinsics.checkNotNullParameter("im_accid", "key");
                string = dbA.f5821a.getString("im_accid", null);
            }
            if (string == null || Kk.a().getLocationEnabled()) {
                C4666mc c4666mc = C4666mc.f6575a;
                this.f5944a = 1;
                if (c4666mc.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
