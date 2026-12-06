package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.C5105c;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.C5108f;
import com.moloco.sdk.internal.publisher.A;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5143a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5154h;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes14.dex */
public final class w<T extends AdShowListener> implements FullscreenAd<T>, s {
    public static final a u = new a(null);
    public static final int v = 8;
    public static final String w = "FullscreenAdImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8896a;
    public final InterfaceC5130f b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a c;
    public final String d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i e;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r f;
    public final Function1<com.moloco.sdk.internal.ortb.model.B, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i> g;
    public final v<T> h;
    public final AdFormatType i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z j;
    public final C5111a k;
    public final MetricsRecorder l;
    public final CoroutineScope m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TimerEvent f8897n;
    public TimerEvent o;
    public final AdLoad p;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i q;
    public C5105c r;
    public Function1<? super Boolean, Unit> s;
    public Function0<Unit> t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<C5107e, InterfaceC5144b> {
        public b(Object obj) {
            super(1, obj, w.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5144b invoke(C5107e p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((w) this.receiver).a(p0);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {280, 282}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8898a;
        public final /* synthetic */ InterfaceC5143a b;
        public final /* synthetic */ A c;
        public final /* synthetic */ w<T> d;

        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8899a;
            public /* synthetic */ boolean b;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Object a(boolean z, Continuation<? super Boolean> continuation) {
                return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return a(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8899a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.b);
            }
        }

        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8900a;
            public /* synthetic */ boolean b;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            public final Object a(boolean z, Continuation<? super Boolean> continuation) {
                return ((b) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.b = ((Boolean) obj).booleanValue();
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return a(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8900a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5143a interfaceC5143a, A a2, w<? super T> wVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = interfaceC5143a;
            this.c = a2;
            this.d = wVar;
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

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.first(r7, r1, r6) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8898a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowL = this.b.l();
                a aVar = new a(null);
                this.f8898a = 1;
                if (FlowKt.first(stateFlowL, aVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                A a2 = this.c;
                if (a2 != null) {
                    a2.onAdHidden(MolocoAdKt.createAdInfo$default(this.d.d, null, null, 6, null));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            A a3 = this.c;
            if (a3 != null) {
                A.a.a(a3, MolocoAdKt.createAdInfo$default(this.d.d, null, null, 6, null), null, 2, null);
            }
            StateFlow<Boolean> stateFlowL2 = this.b.l();
            b bVar = new b(null);
            this.f8898a = 2;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$load$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8901a;
        public final /* synthetic */ w<T> b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdLoad.Listener d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(w<? super T> wVar, String str, AdLoad.Listener listener, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = wVar;
            this.c = str;
            this.d = listener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8901a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.p.load(this.c, this.d);
            return Unit.INSTANCE;
        }
    }

    public static final class f implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w<T> f8903a;
        public final /* synthetic */ A b;

        /* JADX WARN: Multi-variable type inference failed */
        public f(w<? super T> wVar, A a2) {
            this.f8903a = wVar;
            this.b = a2;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            w<T> wVar = this.f8903a;
            wVar.a(com.moloco.sdk.internal.u.a(wVar.d, MolocoAdError.ErrorType.AD_SHOW_ERROR, internalShowError, null, 8, null));
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void b() {
            A a2 = this.b;
            if (a2 != null) {
                a2.onAdClicked(MolocoAdKt.createAdInfo$default(this.f8903a.d, null, null, 6, null));
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void a() {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, w.w, "Template ad skip button shown, triggering reward callback", null, false, 12, null);
            Function0<Unit> function0C = this.f8903a.c();
            if (function0C != null) {
                function0C.invoke();
            }
            A a2 = this.b;
            if (a2 != null) {
                a2.a();
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$show$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8904a;
        public final /* synthetic */ T b;
        public final /* synthetic */ w<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(T t, w<? super T> wVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.b = t;
            this.c = wVar;
        }

        public static final C5121k b(w wVar) {
            return wVar.a();
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j c(w wVar) {
            return wVar.b();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8904a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InterfaceC5143a interfaceC5143a = null;
            if (this.b != null) {
                v vVar = this.c.h;
                T t = this.b;
                InterfaceC5130f interfaceC5130f = this.c.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar = this.c.c;
                final w<T> wVar = this.c;
                Function0 function0 = new Function0() { // from class: com.moloco.sdk.internal.publisher.w$g$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return w.g.a(wVar);
                    }
                };
                final w<T> wVar2 = this.c;
                Function0 function02 = new Function0() { // from class: com.moloco.sdk.internal.publisher.w$g$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return w.g.b(wVar2);
                    }
                };
                AdFormatType adFormatType = this.c.i;
                MetricsRecorder metricsRecorder = this.c.l;
                final w<T> wVar3 = this.c;
                vVar.a(new E(t, interfaceC5130f, aVar, function0, function02, adFormatType, metricsRecorder, new Function0() { // from class: com.moloco.sdk.internal.publisher.w$g$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return w.g.c(wVar3);
                    }
                }));
            } else {
                this.c.h.a((A) null);
            }
            A aD = this.c.h.d();
            if (this.c.h.a() instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA = this.c.h.a();
                if (mVarA instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) {
                    interfaceC5143a = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) mVarA;
                }
            } else {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA2 = this.c.h.a();
                if (mVarA2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p) {
                    interfaceC5143a = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p) mVarA2;
                }
            }
            if (interfaceC5143a == null || !this.c.isLoaded()) {
                if (aD != null) {
                    aD.a(com.moloco.sdk.internal.u.a(this.c.d, MolocoAdError.ErrorType.AD_SHOW_ERROR_NOT_LOADED, com.moloco.sdk.internal.o.f, null, 8, null));
                }
                return Unit.INSTANCE;
            }
            if (interfaceC5143a.l().getValue().booleanValue()) {
                if (aD != null) {
                    aD.a(com.moloco.sdk.internal.u.a(this.c.d, MolocoAdError.ErrorType.AD_SHOW_ERROR_ALREADY_DISPLAYING, com.moloco.sdk.internal.o.g, null, 8, null));
                }
                return Unit.INSTANCE;
            }
            this.c.a(interfaceC5143a, aD);
            if (interfaceC5143a instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) interfaceC5143a).a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u(), this.c.b(aD));
            } else if (interfaceC5143a instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p) interfaceC5143a).a(this.c.q, this.c.a(aD));
            }
            return Unit.INSTANCE;
        }

        public static final com.moloco.sdk.internal.ortb.model.D a(w wVar) {
            return wVar.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w(Context context, InterfaceC5130f appLifecycleTrackerService, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, String adUnitId, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i persistentHttpRequest, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r externalLinkHandler, Function1<? super com.moloco.sdk.internal.ortb.model.B, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i> generateAggregatedOptions, v<T> adDataHolder, AdFormatType adFormatType, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z watermark, C5111a adCreateLoadTimeoutManager, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(generateAggregatedOptions, "generateAggregatedOptions");
        Intrinsics.checkNotNullParameter(adDataHolder, "adDataHolder");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(adCreateLoadTimeoutManager, "adCreateLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f8896a = context;
        this.b = appLifecycleTrackerService;
        this.c = customUserEventBuilderService;
        this.d = adUnitId;
        this.e = persistentHttpRequest;
        this.f = externalLinkHandler;
        this.g = generateAggregatedOptions;
        this.h = adDataHolder;
        this.i = adFormatType;
        this.j = watermark;
        this.k = adCreateLoadTimeoutManager;
        this.l = metricsRecorder;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.m = CoroutineScope;
        TimerEvent timerEventStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.q.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.f8897n = timerEventStartTimerEvent.withTag(strC, lowerCase);
        this.p = C5115e.a(CoroutineScope, new Function1() { // from class: com.moloco.sdk.internal.publisher.w$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w.a(this.f$0, ((Long) obj).longValue());
            }
        }, adUnitId, new b(this), adFormatType, a.C1535a.f9074a.b(), metricsRecorder, new Function0() { // from class: com.moloco.sdk.internal.publisher.w$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return w.k(this.f$0);
            }
        });
        this.q = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) generateAggregatedOptions.invoke(null);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j k(w wVar) {
        return wVar.b();
    }

    @Override // com.moloco.sdk.internal.publisher.s
    public void a(long j, long j2) {
        this.k.a(j, j2);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.m, null, 1, null);
        a(this, null, 1, null);
        this.s = null;
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc */
    public long mo12807getCreateAdObjectDurationUwyO8pc() {
        return this.k.mo12807getCreateAdObjectDurationUwyO8pc();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.p.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(String bidResponseJson, AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.l.recordTimerEvent(this.f8897n);
        this.o = this.l.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.p.c());
        BuildersKt__Builders_commonKt.launch$default(this.m, null, null, new d(this, bidResponseJson, listener, null), 3, null);
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo */
    public void mo12808setCreateAdObjectDurationLRDsOJo(long j) {
        this.k.mo12808setCreateAdObjectDurationLRDsOJo(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // com.moloco.sdk.publisher.FullscreenAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void show(T t) {
        String lowerCase;
        String strName;
        TimerEvent timerEvent = this.o;
        if (timerEvent != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarB = b();
            if (jVarB == null || (strName = jVarB.name()) == null) {
                lowerCase = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.g.toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                MetricsRecorder metricsRecorder = this.l;
                String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
                String lowerCase2 = this.i.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                metricsRecorder.recordTimerEvent(timerEvent.withTag(strC, lowerCase2).withTag(com.moloco.sdk.internal.client_metrics_data.d.h.c(), lowerCase));
            } else {
                lowerCase = strName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                }
                MetricsRecorder metricsRecorder2 = this.l;
                String strC2 = com.moloco.sdk.internal.client_metrics_data.d.c.c();
                String lowerCase22 = this.i.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase22, "toLowerCase(...)");
                metricsRecorder2.recordTimerEvent(timerEvent.withTag(strC2, lowerCase22).withTag(com.moloco.sdk.internal.client_metrics_data.d.h.c(), lowerCase));
            }
        }
        MetricsRecorder metricsRecorder3 = this.l;
        CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.A.c());
        String strC3 = com.moloco.sdk.internal.client_metrics_data.d.c.c();
        String lowerCase3 = this.i.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        metricsRecorder3.recordCountEvent(countEvent.withTag(strC3, lowerCase3));
        BuildersKt__Builders_commonKt.launch$default(this.m, null, null, new g(t, this, null), 3, null);
    }

    public final Function0<Unit> c() {
        return this.t;
    }

    public final com.moloco.sdk.internal.ortb.model.D d() {
        return this.h.e();
    }

    public final Function1<Boolean, Unit> e() {
        return this.s;
    }

    public final Boolean f() {
        StateFlow<Boolean> stateFlowK;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA = this.h.a();
        if (mVarA == null || (stateFlowK = mVarA.k()) == null) {
            return null;
        }
        return stateFlowK.getValue();
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j b() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA = this.h.a();
        if (mVarA != null) {
            return mVarA.getCreativeType();
        }
        return null;
    }

    public final f b(A a2) {
        return new f(this, a2);
    }

    public final C5121k a() {
        return this.h.c();
    }

    public static /* synthetic */ void a(w wVar, com.moloco.sdk.internal.t tVar, int i, Object obj) {
        if ((i & 1) != 0) {
            tVar = null;
        }
        wVar.a(tVar);
    }

    public static final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w<T> f8902a;
        public final /* synthetic */ A b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(w<? super T> wVar, A a2) {
            this.f8902a = wVar;
            this.b = a2;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x
        public void a(boolean z) {
            String strC;
            C5105c c5105c = this.f8902a.r;
            if (c5105c != null) {
                w<T> wVar = this.f8902a;
                if (c5105c.getEnabled() && ((!z || c5105c.getOnSkip()) && (strC = c5105c.getEventLink()) != null)) {
                    wVar.e.a(strC);
                }
            }
            Function1<Boolean, Unit> function1E = this.f8902a.e();
            if (function1E != null) {
                function1E.invoke(Boolean.valueOf(z));
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void b() {
            A a2 = this.b;
            if (a2 != null) {
                a2.onAdClicked(MolocoAdKt.createAdInfo$default(this.f8902a.d, null, null, 6, null));
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void a() {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, w.w, "Ad skip button shown, triggering callback", null, false, 12, null);
            Function0<Unit> function0C = this.f8902a.c();
            if (function0C != null) {
                function0C.invoke();
            }
            A a2 = this.b;
            if (a2 != null) {
                a2.a();
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            w<T> wVar = this.f8902a;
            wVar.a(com.moloco.sdk.internal.u.a(wVar.d, MolocoAdError.ErrorType.AD_SHOW_ERROR, internalShowError, null, 8, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.moloco.sdk.internal.t tVar) {
        StateFlow<Boolean> stateFlowL;
        v<T> vVar = this.h;
        Job jobB = vVar.b();
        if (jobB != null) {
            Job.DefaultImpls.cancel$default(jobB, (CancellationException) null, 1, (Object) null);
        }
        vVar.a((Job) null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA = this.h.a();
        boolean z = (mVarA == null || (stateFlowL = mVarA.l()) == null || !stateFlowL.getValue().booleanValue()) ? false : true;
        v<T> vVar2 = this.h;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA2 = vVar2.a();
        if (mVarA2 != null) {
            mVarA2.destroy();
        }
        vVar2.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?>) null);
        v<T> vVar3 = this.h;
        A aD = vVar3.d();
        vVar3.a((A) null);
        if (tVar != null && aD != null) {
            aD.a(tVar);
        }
        if (z && aD != null) {
            aD.onAdHidden(MolocoAdKt.createAdInfo$default(this.d, null, null, 6, null));
        }
        this.h.a((com.moloco.sdk.internal.ortb.model.D) null);
        this.h.a((C5121k) null);
    }

    public static final Duration a(w wVar, long j) {
        return Duration.m16389boximpl(wVar.k.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5144b a(C5107e c5107e) {
        com.moloco.sdk.internal.ortb.model.B player;
        com.moloco.sdk.internal.ortb.model.u experimental;
        Boolean serverRenderingIgnoreNetErrFailed;
        boolean zBooleanValue = true;
        a(this, null, 1, null);
        com.moloco.sdk.internal.ortb.model.z configs = c5107e.getExt().getConfigs();
        if (configs != null ? Intrinsics.areEqual(configs.getServerRenderingEnabled(), Boolean.TRUE) : false) {
            com.moloco.sdk.internal.ortb.model.z configs2 = c5107e.getExt().getConfigs();
            if (configs2 != null && (experimental = configs2.getExperimental()) != null && (serverRenderingIgnoreNetErrFailed = experimental.getServerRenderingIgnoreNetErrFailed()) != null) {
                zBooleanValue = serverRenderingIgnoreNetErrFailed.booleanValue();
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u> mVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o.a(this.f8896a, c5107e.getAdm(), new com.moloco.sdk.internal.services.t(this.f, this.c), this.j, this.l, zBooleanValue, u.a(c5107e, C5154h.f9201a.c(c5107e.getAdm())));
            v<T> vVar = this.h;
            vVar.a(mVarA);
            C5108f ext = c5107e.getExt();
            vVar.a(ext != null ? ext.getSdkEvents() : null);
            vVar.a(c5107e.getBurl() != null ? new C5121k(c5107e.getBurl(), Float.valueOf(c5107e.getPrice())) : null);
            return mVarA;
        }
        Function1<com.moloco.sdk.internal.ortb.model.B, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i> function1 = this.g;
        C5108f ext2 = c5107e.getExt();
        this.q = function1.invoke(ext2 != null ? ext2.getPlayer() : null);
        C5108f ext3 = c5107e.getExt();
        this.r = (ext3 == null || (player = ext3.getPlayer()) == null) ? null : player.getAutoStore();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<?, ?> mVarA2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o.a(this.f8896a, this.c, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) null, c5107e, this.f, this.j, this.l, 4, (Object) null);
        v<T> vVar2 = this.h;
        vVar2.a(mVarA2);
        C5108f ext4 = c5107e.getExt();
        vVar2.a(ext4 != null ? ext4.getSdkEvents() : null);
        vVar2.a(c5107e.getBurl() != null ? new C5121k(c5107e.getBurl(), Float.valueOf(c5107e.getPrice())) : null);
        return mVarA2;
    }

    public final void a(InterfaceC5143a interfaceC5143a, A a2) {
        v<T> vVar = this.h;
        Job jobB = vVar.b();
        if (jobB != null) {
            Job.DefaultImpls.cancel$default(jobB, (CancellationException) null, 1, (Object) null);
        }
        vVar.a(BuildersKt__Builders_commonKt.launch$default(this.m, null, null, new c(interfaceC5143a, a2, this, null), 3, null));
    }

    public final void a(Function1<? super Boolean, Unit> function1) {
        this.s = function1;
    }

    public final void a(Function0<Unit> function0) {
        this.t = function0;
    }

    public final e a(A a2) {
        return new e(this, a2);
    }

    public /* synthetic */ w(Context context, InterfaceC5130f interfaceC5130f, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, Function1 function1, v vVar, AdFormatType adFormatType, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar, C5111a c5111a, MetricsRecorder metricsRecorder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interfaceC5130f, aVar, str, iVar, rVar, function1, (i & 128) != 0 ? new v(null, null, null, null, null, 31, null) : vVar, adFormatType, zVar, c5111a, metricsRecorder);
    }
}
