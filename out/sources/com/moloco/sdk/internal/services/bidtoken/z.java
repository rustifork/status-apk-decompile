package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.imageutils.JfifUtil;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.login.LoginLogger;
import com.facebook.react.bridge.BaseJavaModule;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.x;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes14.dex */
public final class z implements y {
    public static final int i = 8;
    public final InterfaceC5125a b;
    public final CoroutineScope c;
    public final v d;
    public final String e;
    public boolean f;
    public final Mutex g;
    public Job h;

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$bidToken$2", f = "ServerBidTokenService.kt", i = {}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, JfifUtil.MARKER_RST7}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super k>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8985a;
        public final /* synthetic */ MetricsRecorder c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MetricsRecorder metricsRecorder, Continuation<? super a> continuation) {
            super(1, continuation);
            this.c = metricsRecorder;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super k> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return z.this.new a(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8985a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] Acquired lock, fetching status of current token");
                v vVar = z.this.d;
                this.f8985a = 1;
                obj = vVar.a(this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            B b = (B) obj;
            z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken status: " + b);
            if (!b.b()) {
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] bidToken needs refresh, fetching new token");
                z zVar = z.this;
                MetricsRecorder metricsRecorder = this.c;
                k kVarB = e.b();
                this.f8985a = 2;
                Object objA = zVar.a(metricsRecorder, kVarB, false, false, this);
                return objA == coroutine_suspended ? coroutine_suspended : objA;
            }
            MetricsRecorder metricsRecorder2 = this.c;
            CountEvent countEventWithTag = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.v.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "true").withTag("initial_fetch", "false");
            B b2 = B.b;
            metricsRecorder2.recordCountEvent(countEventWithTag.withTag("expiring", b != b2 ? "false" : "true"));
            k kVarA = z.this.d.a();
            if (b != b2) {
                z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken doesn't need refresh, returning cached");
                return kVarA;
            }
            z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken is expiring, returning cached, and refreshing async");
            z.this.a(this.c);
            return kVarA;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl", f = "ServerBidTokenService.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {129, 173}, m = "fetchServerBidToken$moloco_sdk_release", n = {"this", "metricsRecorder", "defaultTokenOnError", "bidTokenTimer", "asyncFetch", "wasExpiring", "this", "bidTokenFetchResult"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8986a;
        public Object b;
        public Object c;
        public Object d;
        public boolean e;
        public boolean f;
        public /* synthetic */ Object g;
        public int i;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return z.this.a(null, null, false, false, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$fetchServerBidToken$bidTokenComponents$1", f = "ServerBidTokenService.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8987a;
        public final /* synthetic */ com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m> xVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.c = xVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return z.this.new c(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8987a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar = z.this.d;
                k kVar = (k) ((x.b) this.c).a();
                this.f8987a = 1;
                if (vVar.a(kVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$refreshTokenAsyncOnExpiry$1", f = "ServerBidTokenService.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8988a;
        public final /* synthetic */ MetricsRecorder c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MetricsRecorder metricsRecorder, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = metricsRecorder;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d dVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8988a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] Fetching token from server");
                z zVar = z.this;
                MetricsRecorder metricsRecorder = this.c;
                k kVarB = e.b();
                this.f8988a = 1;
                dVar = this;
                if (zVar.a(metricsRecorder, kVarB, true, true, dVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                dVar = this;
            }
            z.this.b("[Thread: " + Thread.currentThread().getName() + "] Finished fetching token from server");
            return Unit.INSTANCE;
        }
    }

    public z(InterfaceC5125a bidTokenApi, CoroutineScope scope, v tokenCache) {
        Intrinsics.checkNotNullParameter(bidTokenApi, "bidTokenApi");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(tokenCache, "tokenCache");
        this.b = bidTokenApi;
        this.c = scope;
        this.d = tokenCache;
        this.e = "ServerBidTokenServiceImpl";
        this.f = true;
        this.g = MutexKt.Mutex$default(false, 1, null);
    }

    public final void b(String str) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.e, "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, null, false, 12, null);
    }

    public final void a(MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        b("[Thread: " + Thread.currentThread().getName() + "] Refreshing token async");
        CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.x.c());
        Job job = this.h;
        metricsRecorder.recordCountEvent(countEvent.withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(job != null ? job.isActive() : false)));
        Job job2 = this.h;
        if (job2 != null && job2.isActive()) {
            b("[Thread: " + Thread.currentThread().getName() + "] Async refresh already in progress. Returning");
        } else {
            b("[Thread: " + Thread.currentThread().getName() + "] Scheduling to fetch token from server");
            this.h = BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new d(metricsRecorder, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MetricsRecorder metricsRecorder, k kVar, boolean z, boolean z2, Continuation<? super k> continuation) {
        b bVar;
        k kVar2;
        boolean z3;
        TimerEvent timerEvent;
        boolean z4;
        MetricsRecorder metricsRecorder2;
        z zVar;
        z zVar2;
        com.moloco.sdk.internal.x xVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.i = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.i;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            TimerEvent timerEventStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.m.c());
            b("[Thread: " + Thread.currentThread().getName() + "] fetchServerBidToken");
            InterfaceC5125a interfaceC5125a = this.b;
            bVar.f8986a = this;
            bVar.b = metricsRecorder;
            kVar2 = kVar;
            bVar.c = kVar2;
            bVar.d = timerEventStartTimerEvent;
            bVar.e = z;
            z3 = z2;
            bVar.f = z3;
            bVar.i = 1;
            Object objA = interfaceC5125a.a(metricsRecorder, bVar);
            if (objA != coroutine_suspended) {
                timerEvent = timerEventStartTimerEvent;
                obj = objA;
                z4 = z;
                metricsRecorder2 = metricsRecorder;
                zVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = (com.moloco.sdk.internal.x) bVar.b;
            zVar2 = (z) bVar.f8986a;
            ResultKt.throwOnFailure(obj);
            k kVar3 = (k) ((x.b) xVar).a();
            zVar2.f = false;
            return kVar3;
        }
        boolean z5 = bVar.f;
        z4 = bVar.e;
        timerEvent = (TimerEvent) bVar.d;
        kVar2 = (k) bVar.c;
        metricsRecorder2 = (MetricsRecorder) bVar.b;
        z zVar3 = (z) bVar.f8986a;
        ResultKt.throwOnFailure(obj);
        z3 = z5;
        zVar = zVar3;
        com.moloco.sdk.internal.x xVar2 = (com.moloco.sdk.internal.x) obj;
        if (xVar2 instanceof x.a) {
            CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.u.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
            CountEvent countEventWithTag = countEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.b;
            x.a aVar = (x.a) xVar2;
            metricsRecorder2.recordCountEvent(countEventWithTag.withTag(dVar2.c(), String.valueOf(((com.moloco.sdk.internal.m) aVar.a()).b())).withTag("initial_fetch", String.valueOf(zVar.f)).withTag("was_expiring", String.valueOf(z3)).withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z4)));
            metricsRecorder2.recordTimerEvent(timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar2.c(), String.valueOf(((com.moloco.sdk.internal.m) aVar.a()).b())).withTag("initial_fetch", String.valueOf(zVar.f)).withTag("was_expiring", String.valueOf(z3)).withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z4)));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, zVar.e, "bidtoken request failed: " + ((com.moloco.sdk.internal.m) aVar.a()).b() + ", details: " + ((com.moloco.sdk.internal.m) aVar.a()).a(), null, false, 12, null);
            return kVar2;
        }
        if (xVar2 instanceof x.b) {
            CountEvent countEvent2 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.u.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.d;
            metricsRecorder2.recordCountEvent(countEvent2.withTag(dVar3.c(), "success").withTag("initial_fetch", String.valueOf(zVar.f)).withTag("was_expiring", String.valueOf(z3)).withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z4)));
            metricsRecorder2.recordTimerEvent(timerEvent.withTag(dVar3.c(), "success").withTag("initial_fetch", String.valueOf(zVar.f)).withTag("was_expiring", String.valueOf(z3)).withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z4)));
            metricsRecorder2.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.v.c()).withTag(dVar3.c(), "false").withTag("initial_fetch", String.valueOf(zVar.f)).withTag(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z4)));
            zVar.b("[Thread: " + Thread.currentThread().getName() + "] bidtoken request success");
            Mutex mutex = zVar.g;
            c cVar = zVar.new c(xVar2, null);
            bVar.f8986a = zVar;
            bVar.b = xVar2;
            bVar.c = null;
            bVar.d = null;
            bVar.i = 2;
            if (com.moloco.sdk.internal.utils.a.a(mutex, cVar, bVar) != coroutine_suspended) {
                zVar2 = zVar;
                xVar = xVar2;
                k kVar32 = (k) ((x.b) xVar).a();
                zVar2.f = false;
                return kVar32;
            }
            return coroutine_suspended;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.y
    public Object a(MetricsRecorder metricsRecorder, Continuation<? super k> continuation) {
        b("[Thread: " + Thread.currentThread().getName() + "] Fetching bidToken(), acquiring lock");
        return com.moloco.sdk.internal.utils.a.a(this.g, new a(metricsRecorder, null), continuation);
    }

    public final void a(String str) {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.e, "[Thread: " + Thread.currentThread().getName() + "] " + str, false, 4, null);
    }
}
