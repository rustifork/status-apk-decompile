package com.moloco.sdk.internal.publisher;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.a;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.C5108f;
import com.moloco.sdk.internal.ortb.model.C5109g;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdErrorKt;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5114d implements AdLoad {
    public static final a p = new a(null);
    public static final int q = 8;

    @Deprecated
    public static final String r = "AdLoad";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1<Long, Duration> f8808a;
    public final String b;
    public final Function1<C5107e, InterfaceC5144b> c;
    public final com.moloco.sdk.internal.ortb.b d;
    public final q e;
    public final AdFormatType f;
    public final com.moloco.sdk.internal.services.K g;
    public final MetricsRecorder h;
    public final Function0<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> i;
    public final CoroutineScope j;
    public boolean k;
    public String l;
    public C5109g m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TimerEvent f8809n;
    public Job o;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$b */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$load$2", f = "AdLoad.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8810a;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdLoad.Listener d;
        public final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AdLoad.Listener listener, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = str;
            this.d = listener;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5114d.this.new b(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C5108f ext;
            C5108f ext2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8810a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C5114d c5114d = C5114d.this;
                String str = this.c;
                this.f8810a = 1;
                obj = c5114d.a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            if (str2 == null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdLoadImpl", "Could not pre-process the bid response. Failing the load() call.", null, false, 12, null);
                AdLoad.Listener listener = this.d;
                if (listener != null) {
                    listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(C5114d.this.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR));
                }
                MetricsRecorder metricsRecorder = C5114d.this.h;
                TimerEvent timerEventWithTag = C5114d.this.f8809n.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.b;
                String strC = dVar.c();
                MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
                TimerEvent timerEventWithTag2 = timerEventWithTag.withTag(strC, String.valueOf(errorType.getErrorCode()));
                com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.c;
                String strC2 = dVar2.c();
                String strName = C5114d.this.f.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                metricsRecorder.recordTimerEvent(timerEventWithTag2.withTag(strC2, lowerCase));
                MetricsRecorder metricsRecorder2 = C5114d.this.h;
                CountEvent countEventWithTag = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.m.c()).withTag(dVar.c(), String.valueOf(errorType.getErrorCode()));
                String strC3 = dVar2.c();
                String lowerCase2 = C5114d.this.f.name().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                metricsRecorder2.recordCountEvent(countEventWithTag.withTag(strC3, lowerCase2));
                return Unit.INSTANCE;
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, C5114d.r, "Processed the bidResponse, proceeding with the load() call.", null, false, 12, null);
            z zVarA = C5117g.a(this.d, C5114d.this.f8809n, C5114d.this.f, C5114d.this.h, C5114d.this.i);
            if (Intrinsics.areEqual(C5114d.this.l, str2)) {
                if (C5114d.this.isLoaded()) {
                    com.moloco.sdk.internal.ortb.model.D sdkEvents = null;
                    MolocoAd molocoAdCreateAdInfo$default = MolocoAdKt.createAdInfo$default(C5114d.this.b, null, null, 6, null);
                    long j = this.e;
                    C5114d c5114d2 = C5114d.this;
                    C5107e c5107eA = c5114d2.a(c5114d2.m);
                    zVarA.a(molocoAdCreateAdInfo$default, j, (c5107eA == null || (ext2 = c5107eA.getExt()) == null) ? null : ext2.getSdkEvents());
                    C5114d c5114d3 = C5114d.this;
                    C5107e c5107eA2 = c5114d3.a(c5114d3.m);
                    if (c5107eA2 != null && (ext = c5107eA2.getExt()) != null) {
                        sdkEvents = ext.getSdkEvents();
                    }
                    zVarA.a(molocoAdCreateAdInfo$default, sdkEvents);
                    return Unit.INSTANCE;
                }
                Job job = C5114d.this.o;
                if (job != null && job.isActive()) {
                    MolocoLogger.info$default(molocoLogger, C5114d.r, "Already loading ad " + C5114d.this.f + ' ' + C5114d.this.b + ". Returning", null, false, 12, null);
                    return Unit.INSTANCE;
                }
            }
            C5114d.this.a(str2, this.e, zVarA);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$c */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl", f = "AdLoad.kt", i = {0}, l = {169}, m = "processBidResponse", n = {"bidResponseJson"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8811a;
        public /* synthetic */ Object b;
        public int d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C5114d.this.a((String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1", f = "AdLoad.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    public static final class C1512d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8812a;
        public long b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ String f;
        public final /* synthetic */ z g;
        public final /* synthetic */ long h;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a */
        public static final class a implements InterfaceC5144b.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C5114d f8813a;
            public final /* synthetic */ z b;
            public final /* synthetic */ C5107e c;

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoad$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1513a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f8814a;
                public final /* synthetic */ C5114d b;
                public final /* synthetic */ z c;
                public final /* synthetic */ C5107e d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1513a(C5114d c5114d, z zVar, C5107e c5107e, Continuation<? super C1513a> continuation) {
                    super(2, continuation);
                    this.b = c5114d;
                    this.c = zVar;
                    this.d = c5107e;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1513a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1513a(this.b, this.c, this.d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C5108f ext;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f8814a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.b.k = true;
                    z zVar = this.c;
                    MolocoAd molocoAdCreateAdInfo = MolocoAdKt.createAdInfo(this.b.b, Boxing.boxFloat(this.d.getPrice()), this.d.getCrid());
                    C5114d c5114d = this.b;
                    C5107e c5107eA = c5114d.a(c5114d.m);
                    zVar.a(molocoAdCreateAdInfo, (c5107eA == null || (ext = c5107eA.getExt()) == null) ? null : ext.getSdkEvents());
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$b */
            @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadError$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f8815a;
                public final /* synthetic */ C5114d b;
                public final /* synthetic */ z c;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C5114d c5114d, z zVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.b = c5114d;
                    this.c = zVar;
                    this.d = cVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.b, this.c, this.d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C5108f ext;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f8815a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.b.k = false;
                    z zVar = this.c;
                    com.moloco.sdk.internal.t tVarA = com.moloco.sdk.internal.u.a(this.b.b, MolocoAdError.ErrorType.AD_LOAD_FAILED, this.d, null, 8, null);
                    C5114d c5114d = this.b;
                    C5107e c5107eA = c5114d.a(c5114d.m);
                    zVar.a(tVarA, (c5107eA == null || (ext = c5107eA.getExt()) == null) ? null : ext.getSdkEvents());
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$c */
            @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadTimeout$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f8816a;
                public final /* synthetic */ C5114d b;
                public final /* synthetic */ z c;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C5114d c5114d, z zVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.b = c5114d;
                    this.c = zVar;
                    this.d = aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.b, this.c, this.d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C5108f ext;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f8816a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.b.k = false;
                    z zVar = this.c;
                    com.moloco.sdk.internal.t tVarA = com.moloco.sdk.internal.u.a(this.b.b, MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR, this.d, null, 8, null);
                    C5114d c5114d = this.b;
                    C5107e c5107eA = c5114d.a(c5114d.m);
                    zVar.a(tVarA, (c5107eA == null || (ext = c5107eA.getExt()) == null) ? null : ext.getSdkEvents());
                    return Unit.INSTANCE;
                }
            }

            public a(C5114d c5114d, z zVar, C5107e c5107e) {
                this.f8813a = c5114d;
                this.b = zVar;
                this.c = c5107e;
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
            public void a() {
                BuildersKt__Builders_commonKt.launch$default(this.f8813a.j, null, null, new C1513a(this.f8813a, this.b, this.c, null), 3, null);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
            public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a timeoutError) {
                Intrinsics.checkNotNullParameter(timeoutError, "timeoutError");
                BuildersKt__Builders_commonKt.launch$default(this.f8813a.j, null, null, new c(this.f8813a, this.b, timeoutError, null), 3, null);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
            public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalError) {
                Intrinsics.checkNotNullParameter(internalError, "internalError");
                BuildersKt__Builders_commonKt.launch$default(this.f8813a.j, null, null, new b(this.f8813a, this.b, internalError, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1512d(String str, z zVar, long j, Continuation<? super C1512d> continuation) {
            super(2, continuation);
            this.f = str;
            this.g = zVar;
            this.h = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C1512d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1512d c1512d = C5114d.this.new C1512d(this.f, this.g, this.h, continuation);
            c1512d.d = obj;
            return c1512d;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0177  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01a5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C5109g c5109g;
            C5114d c5114d;
            long j;
            Object objA;
            z zVar;
            C5107e c5107eA;
            C5108f ext;
            C5108f ext2;
            String strJoinToString$default;
            Map mapEmptyMap;
            String strJoinToString$default2;
            C5108f ext3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            com.moloco.sdk.internal.ortb.model.D sdkEvents = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.d;
                C5114d.this.k = false;
                if (!Intrinsics.areEqual(C5114d.this.l, this.f)) {
                    C5114d.this.l = this.f;
                    C5114d.this.m = null;
                }
                c5109g = C5114d.this.m;
                if (c5109g == null) {
                    c5114d = C5114d.this;
                    String str = this.f;
                    z zVar2 = this.g;
                    j = this.h;
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    com.moloco.sdk.internal.ortb.b bVar = c5114d.d;
                    this.d = c5114d;
                    this.f8812a = zVar2;
                    this.b = j;
                    this.c = 1;
                    objA = bVar.a(str, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zVar = zVar2;
                }
                c5107eA = c5109g == null ? C5114d.this.a(c5109g) : null;
                if (c5107eA != null) {
                    z zVar3 = this.g;
                    C5114d c5114d2 = C5114d.this;
                    com.moloco.sdk.internal.t tVarA = com.moloco.sdk.internal.u.a(c5114d2.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.e, null, 8, null);
                    C5107e c5107eA2 = c5114d2.a(c5114d2.m);
                    if (c5107eA2 != null && (ext2 = c5107eA2.getExt()) != null) {
                        sdkEvents = ext2.getSdkEvents();
                    }
                    zVar3.a(tVarA, sdkEvents);
                    return Unit.INSTANCE;
                }
                com.moloco.sdk.internal.t tVarA2 = C5115e.a(C5114d.this.f, c5107eA, C5114d.this.b);
                if (tVarA2 == null) {
                    ((InterfaceC5144b) C5114d.this.c.invoke(c5107eA)).a(((Duration) C5114d.this.f8808a.invoke(Boxing.boxLong(this.h))).getRawValue(), new a(C5114d.this, this.g, c5107eA));
                    return Unit.INSTANCE;
                }
                MolocoLogger.INSTANCE.error(C5114d.r, "Adaptive banner bid response missing required dimension fields: " + tVarA2.d().get("missing_fields"), null, true);
                z zVar4 = this.g;
                C5114d c5114d3 = C5114d.this;
                C5107e c5107eA3 = c5114d3.a(c5114d3.m);
                if (c5107eA3 != null && (ext = c5107eA3.getExt()) != null) {
                    sdkEvents = ext.getSdkEvents();
                }
                zVar4.a(tVarA2, sdkEvents);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = this.b;
            zVar = (z) this.f8812a;
            c5114d = (C5114d) this.d;
            ResultKt.throwOnFailure(obj);
            j = j2;
            objA = obj;
            com.moloco.sdk.internal.x xVar = (com.moloco.sdk.internal.x) objA;
            if (!(xVar instanceof x.b)) {
                if (!(xVar instanceof x.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                x.a aVar = (x.a) xVar;
                com.moloco.sdk.internal.o oVarA = c5114d.a((com.moloco.sdk.internal.ortb.a) aVar.a());
                Object objA2 = aVar.a();
                a.C1507a c1507a = objA2 instanceof a.C1507a ? (a.C1507a) objA2 : null;
                Exception excB = c1507a != null ? c1507a.b() : null;
                Object objA3 = aVar.a();
                a.b bVar2 = objA3 instanceof a.b ? (a.b) objA3 : null;
                List<String> listB = bVar2 != null ? bVar2.b() : null;
                if (listB == null) {
                    strJoinToString$default = "";
                } else {
                    List<String> list = !listB.isEmpty() ? listB : null;
                    if (list == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, com.amazon.a.a.o.b.f.f4369a, " missingFields=", null, 0, null, null, 60, null)) == null) {
                    }
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, C5114d.r, "startLoadJob failed to parse BID json string. subType=" + oVarA + strJoinToString$default, excB, false, 8, null);
                if (listB == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    List<String> list2 = !listB.isEmpty() ? listB : null;
                    if (list2 == null || (strJoinToString$default2 = CollectionsKt.joinToString$default(list2, com.amazon.a.a.o.b.f.f4369a, null, null, 0, null, null, 62, null)) == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("missing_fields", strJoinToString$default2))) == null) {
                    }
                }
                zVar.a(com.moloco.sdk.internal.u.a(c5114d.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, oVarA, mapEmptyMap), (com.moloco.sdk.internal.ortb.model.D) null);
                return Unit.INSTANCE;
            }
            C5109g c5109g2 = (C5109g) ((x.b) xVar).a();
            c5114d.m = c5109g2;
            MolocoAd molocoAdCreateAdInfo$default = MolocoAdKt.createAdInfo$default(c5114d.b, null, null, 6, null);
            C5107e c5107eA4 = c5114d.a(c5114d.m);
            zVar.a(molocoAdCreateAdInfo$default, j, (c5107eA4 == null || (ext3 = c5107eA4.getExt()) == null) ? null : ext3.getSdkEvents());
            c5109g = c5109g2;
            if (c5109g == null) {
            }
            if (c5107eA != null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5114d(CoroutineScope scope, Function1<? super Long, Duration> timeout, String adUnitId, Function1<? super C5107e, ? extends InterfaceC5144b> recreateXenossAdLoader, com.moloco.sdk.internal.ortb.b parseBidResponse, q adLoadPreprocessor, AdFormatType adFormatType, com.moloco.sdk.internal.services.K webViewChecker, MetricsRecorder metricsRecorder, Function0<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> function0) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(recreateXenossAdLoader, "recreateXenossAdLoader");
        Intrinsics.checkNotNullParameter(parseBidResponse, "parseBidResponse");
        Intrinsics.checkNotNullParameter(adLoadPreprocessor, "adLoadPreprocessor");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(webViewChecker, "webViewChecker");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f8808a = timeout;
        this.b = adUnitId;
        this.c = recreateXenossAdLoader;
        this.d = parseBidResponse;
        this.e = adLoadPreprocessor;
        this.f = adFormatType;
        this.g = webViewChecker;
        this.h = metricsRecorder;
        this.i = function0;
        this.j = CoroutineScopeKt.plus(scope, com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f8809n = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.j.c());
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(String bidResponseJson, AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(this.g.a());
        if (thM15027exceptionOrNullimpl != null) {
            MolocoLogger.INSTANCE.error(r, "WebView Error: " + thM15027exceptionOrNullimpl.getMessage(), thM15027exceptionOrNullimpl, true);
            if (listener != null) {
                listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(this.b, MolocoAdError.ErrorType.AD_LOAD_WEBVIEW_FAILED));
                return;
            }
            return;
        }
        long jA = a.h.f9081a.i().a();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdLoadImpl", "load() called with bidResponseJson: " + bidResponseJson, false, 4, null);
        this.f8809n.startTimer();
        MetricsRecorder metricsRecorder = this.h;
        CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.k.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
        String lowerCase = this.f.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordCountEvent(countEvent.withTag(strC, lowerCase));
        BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new b(bidResponseJson, listener, jA, null), 3, null);
    }

    public final C5107e a(C5109g c5109g) {
        List<com.moloco.sdk.internal.ortb.model.E> listB;
        com.moloco.sdk.internal.ortb.model.E e;
        List<C5107e> listB2;
        if (c5109g == null || (listB = c5109g.b()) == null || (e = listB.get(0)) == null || (listB2 = e.b()) == null) {
            return null;
        }
        return listB2.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Continuation<? super String> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            q qVar = this.e;
            cVar.f8811a = str;
            cVar.d = 1;
            objA = qVar.a(str, cVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) cVar.f8811a;
            ResultKt.throwOnFailure(objA);
        }
        String str2 = (String) objA;
        return str2 != null ? str2 : str;
    }

    public final void a(String str, long j, z zVar) {
        Job job = this.o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.o = BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new C1512d(str, zVar, j, null), 3, null);
    }

    public final com.moloco.sdk.internal.o a(com.moloco.sdk.internal.ortb.a aVar) {
        if (aVar instanceof a.C1507a) {
            return com.moloco.sdk.internal.o.c;
        }
        if (aVar instanceof a.b) {
            return com.moloco.sdk.internal.o.d;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ C5114d(CoroutineScope coroutineScope, Function1 function1, String str, Function1 function12, com.moloco.sdk.internal.ortb.b bVar, q qVar, AdFormatType adFormatType, com.moloco.sdk.internal.services.K k, MetricsRecorder metricsRecorder, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function1, str, function12, bVar, qVar, adFormatType, k, metricsRecorder, (i & 512) != 0 ? null : function0);
    }
}
