package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes14.dex */
public final class m implements l {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f8956a;
    public final q b;
    public final String c;
    public final Mutex d;

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenServiceImpl", f = "BidTokenService.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {117, 53, 60}, m = "bidToken", n = {"this", "metricsRecorder", "$this$withLock_u24default$iv", "this", "metricsRecorder", "$this$withLock_u24default$iv", "bidTokenTimer", "this", "metricsRecorder", "$this$withLock_u24default$iv", "bidTokenTimer", "serverBidToken"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8957a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= Integer.MIN_VALUE;
            return m.this.a(null, this);
        }
    }

    public m(y serverBidTokenService, q clientBidTokenService) {
        Intrinsics.checkNotNullParameter(serverBidTokenService, "serverBidTokenService");
        Intrinsics.checkNotNullParameter(clientBidTokenService, "clientBidTokenService");
        this.f8956a = serverBidTokenService;
        this.b = clientBidTokenService;
        this.c = "BidTokenServiceImpl";
        this.d = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:21:0x006c, B:34:0x00c4, B:36:0x00d0), top: B:59:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:14:0x0046, B:40:0x00f1, B:43:0x00f8, B:45:0x0100, B:51:0x0131, B:46:0x0112), top: B:61:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:14:0x0046, B:40:0x00f1, B:43:0x00f8, B:45:0x0100, B:51:0x0131, B:46:0x0112), top: B:61:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.moloco.sdk.internal.services.bidtoken.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(MetricsRecorder metricsRecorder, Continuation<? super String> continuation) throws Throwable {
        a aVar;
        MetricsRecorder metricsRecorder2;
        Mutex mutex;
        m mVar;
        Mutex mutex2;
        TimerEvent timerEvent;
        Mutex mutex3;
        MetricsRecorder metricsRecorder3;
        String strD;
        String str;
        Object objA;
        MetricsRecorder metricsRecorder4;
        m mVar2;
        String str2;
        String str3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.h = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.h;
        String str4 = "";
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex4 = this.d;
                aVar.f8957a = this;
                metricsRecorder2 = metricsRecorder;
                aVar.b = metricsRecorder2;
                aVar.c = mutex4;
                aVar.h = 1;
                if (mutex4.lock(null, aVar) != coroutine_suspended) {
                    mutex = mutex4;
                    mVar = this;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) aVar.e;
                    timerEvent = (TimerEvent) aVar.d;
                    mutex2 = (Mutex) aVar.c;
                    metricsRecorder4 = (MetricsRecorder) aVar.b;
                    mVar2 = (m) aVar.f8957a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objA = ((Result) obj).getValue();
                        if (Result.m15030isFailureimpl(objA)) {
                            objA = "";
                        }
                        str3 = (String) objA;
                        if (str3.length() != 0) {
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, mVar2.c, "CBT has error", null, false, 12, null);
                            str = "client";
                        } else {
                            str4 = str2 + AbstractJsonLexerKt.COLON + str3;
                            str = null;
                        }
                        mVar = mVar2;
                        metricsRecorder3 = metricsRecorder4;
                        mVar.a(timerEvent, metricsRecorder3, str);
                        mutex2.unlock(null);
                        return str4;
                    } catch (Throwable th) {
                        th = th;
                        mutex3 = mutex2;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                timerEvent = (TimerEvent) aVar.d;
                mutex3 = (Mutex) aVar.c;
                metricsRecorder3 = (MetricsRecorder) aVar.b;
                mVar = (m) aVar.f8957a;
                try {
                    ResultKt.throwOnFailure(obj);
                    k kVar = (k) obj;
                    strD = kVar.d();
                    if (strD.length() > 0) {
                        str = "server";
                        mutex2 = mutex3;
                        mVar.a(timerEvent, metricsRecorder3, str);
                        mutex2.unlock(null);
                        return str4;
                    }
                    String strF = kVar.f();
                    f fVarE = kVar.e();
                    q qVar = mVar.b;
                    aVar.f8957a = mVar;
                    aVar.b = metricsRecorder3;
                    aVar.c = mutex3;
                    aVar.d = timerEvent;
                    aVar.e = strD;
                    aVar.h = 3;
                    objA = qVar.a(metricsRecorder3, strF, fVarE, aVar);
                    if (objA != coroutine_suspended) {
                        mutex2 = mutex3;
                        metricsRecorder4 = metricsRecorder3;
                        mVar2 = mVar;
                        str2 = strD;
                        if (Result.m15030isFailureimpl(objA)) {
                        }
                        str3 = (String) objA;
                        if (str3.length() != 0) {
                        }
                        mVar = mVar2;
                        metricsRecorder3 = metricsRecorder4;
                        mVar.a(timerEvent, metricsRecorder3, str);
                        mutex2.unlock(null);
                        return str4;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.unlock(null);
                    throw th;
                }
            }
            Mutex mutex5 = (Mutex) aVar.c;
            MetricsRecorder metricsRecorder5 = (MetricsRecorder) aVar.b;
            mVar = (m) aVar.f8957a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex5;
            metricsRecorder2 = metricsRecorder5;
            TimerEvent timerEventStartTimerEvent = metricsRecorder2.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.l.c());
            y yVar = mVar.f8956a;
            aVar.f8957a = mVar;
            aVar.b = metricsRecorder2;
            aVar.c = mutex;
            aVar.d = timerEventStartTimerEvent;
            aVar.h = 2;
            Object objA2 = yVar.a(metricsRecorder2, aVar);
            if (objA2 != coroutine_suspended) {
                MetricsRecorder metricsRecorder6 = metricsRecorder2;
                timerEvent = timerEventStartTimerEvent;
                obj = objA2;
                mutex3 = mutex;
                metricsRecorder3 = metricsRecorder6;
                k kVar2 = (k) obj;
                strD = kVar2.d();
                if (strD.length() > 0) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex3 = mutex2;
            mutex3.unlock(null);
            throw th;
        }
    }

    public final void a(TimerEvent timerEvent, MetricsRecorder metricsRecorder, String str) {
        if (str != null) {
            CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.r.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
            CountEvent countEventWithTag = countEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder.recordCountEvent(countEventWithTag.withTag(dVar2.c(), str));
            metricsRecorder.recordTimerEvent(timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar2.c(), str));
            return;
        }
        CountEvent countEvent2 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.r.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.d;
        metricsRecorder.recordCountEvent(countEvent2.withTag(dVar3.c(), "success"));
        metricsRecorder.recordTimerEvent(timerEvent.withTag(dVar3.c(), "success"));
    }
}
