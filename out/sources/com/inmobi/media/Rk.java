package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Rk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6145a;
    public final Mutex b;

    public Rk(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f6145a = coroutineScope;
        this.b = MutexKt.Mutex$default(false, 1, null);
    }

    public abstract Ok a();

    public abstract void a(Ok ok);

    public final void a(Ok newState, Ok callerState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(callerState, "callerState");
        BuildersKt__Builders_commonKt.launch$default(this.f6145a, null, null, new Pk(this, newState, callerState, null), 3, null);
    }

    public final void b(Ok ok, Ok ok2) {
        if (Intrinsics.areEqual(a(), ok2) && !Intrinsics.areEqual(a(), ok)) {
            Intrinsics.checkNotNullExpressionValue(getClass().getSimpleName(), "getSimpleName(...)");
            String str = "[AdFlow] StateChange: " + a().getClass().getSimpleName() + " -> " + ok.getClass().getSimpleName();
            a().c();
            a(ok);
            a().a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Vd vd, Ok ok, ContinuationImpl continuationImpl) {
        Qk qk;
        Mutex mutex;
        Ok ok2;
        if (continuationImpl instanceof Qk) {
            qk = (Qk) continuationImpl;
            int i = qk.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                qk.f = i - Integer.MIN_VALUE;
            } else {
                qk = new Qk(this, continuationImpl);
            }
        }
        Object obj = qk.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qk.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.b;
            qk.f6121a = vd;
            qk.b = ok;
            qk.c = mutex;
            qk.f = 1;
            ok2 = vd;
            if (mutex.lock(null, qk) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = qk.c;
            ok = qk.b;
            Ok ok3 = qk.f6121a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            ok2 = ok3;
        }
        try {
            b(ok2, ok);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
