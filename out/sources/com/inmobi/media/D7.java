package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUserDataModel;
import io.ktor.sse.ServerSentEventKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes13.dex */
public final class D7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D7 f5818a = new D7();
    public static InMobiUserDataModel b;
    public static final Mutex c;

    static {
        Intrinsics.checkNotNullExpressionValue("D7", "getSimpleName(...)");
        c = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InMobiUserDataModel inMobiUserDataModel, ContinuationImpl continuationImpl) {
        C7 c7;
        Mutex mutex;
        if (continuationImpl instanceof C7) {
            c7 = (C7) continuationImpl;
            int i = c7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7.d = i - Integer.MIN_VALUE;
            } else {
                c7 = new C7(continuationImpl);
            }
        }
        Object obj = c7.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c7.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = c;
            c7.f5801a = inMobiUserDataModel;
            c7.b = mutex;
            c7.d = 1;
            if (mutex.lock(null, c7) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = c7.b;
            InMobiUserDataModel inMobiUserDataModel2 = c7.f5801a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            inMobiUserDataModel = inMobiUserDataModel2;
        }
        try {
            String str = "setHashedPII " + b + ServerSentEventKt.SPACE + inMobiUserDataModel;
            b = inMobiUserDataModel;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    public final String toString() {
        return String.valueOf(b);
    }
}
