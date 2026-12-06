package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.internal.NativeProtocol;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.common_adapter_internal.AdapterAccess;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class c extends WebView {
    public static final a i = new a(null);
    public static final int j = 8;
    public static final String k = "TemplateWebView";
    public static final String l = "webview_version";
    public static final long m = 1500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f9317a;
    public final h b;
    public final MetricsRecorder c;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.d d;
    public final CoroutineScope e;
    public final MutableStateFlow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b> f;
    public final StateFlow<l> g;
    public final StateFlow<Boolean> h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2", f = "TemplateWebView.kt", i = {0, 0}, l = {196}, m = "invokeSuspend", n = {"timerEvent", "webViewVersion"}, s = {"L$0", "L$1"})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super x<Unit, l>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9318a;
        public Object b;
        public int c;
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "TemplateWebView.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends l>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9319a;
            public final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$b$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1578a extends SuspendLambda implements Function3<Boolean, l, Continuation<? super Pair<? extends Boolean, ? extends l>>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9320a;
                public /* synthetic */ boolean b;
                public /* synthetic */ Object c;

                public C1578a(Continuation<? super C1578a> continuation) {
                    super(3, continuation);
                }

                public final Object a(boolean z, l lVar, Continuation<? super Pair<Boolean, ? extends l>> continuation) {
                    C1578a c1578a = new C1578a(continuation);
                    c1578a.b = z;
                    c1578a.c = lVar;
                    return c1578a.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Boolean bool, l lVar, Continuation<? super Pair<? extends Boolean, ? extends l>> continuation) {
                    return a(bool.booleanValue(), lVar, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f9320a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.b;
                    return TuplesKt.to(Boxing.boxBoolean(z), (l) this.c);
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$b$a$b, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1579b extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends l>, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9321a;
                public /* synthetic */ Object b;

                public C1579b(Continuation<? super C1579b> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Pair<Boolean, ? extends l> pair, Continuation<? super Boolean> continuation) {
                    return ((C1579b) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1579b c1579b = new C1579b(continuation);
                    c1579b.b = obj;
                    return c1579b;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f9321a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.b;
                    return Boxing.boxBoolean(((Boolean) pair.component1()).booleanValue() || ((l) pair.component2()) != null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, ? extends l>> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9319a;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Flow flowFlowCombine = FlowKt.flowCombine(this.b.d.b(), this.b.d.a(), new C1578a(null));
                C1579b c1579b = new C1579b(null);
                this.f9319a = 1;
                Object objFirst = FlowKt.first(flowFlowCombine, c1579b, this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.e = str;
            this.f = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super x<Unit, l>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.e, this.f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TimerEvent timerEventStartTimerEvent;
            Object objM16548withTimeoutOrNullKLykuaI;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                timerEventStartTimerEvent = c.this.c.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.r.c());
                String strB = c.this.b();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, c.k, "Loading ad in webView, with webview version: " + strB, null, false, 12, null);
                try {
                    c.this.loadDataWithBaseURL(null, this.e, "text/html", "UTF-8", null);
                    long j = this.f;
                    a aVar = new a(c.this, null);
                    this.f9318a = timerEventStartTimerEvent;
                    this.b = strB;
                    this.c = 1;
                    objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(j, aVar, this);
                    if (objM16548withTimeoutOrNullKLykuaI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strB;
                } catch (Exception e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, c.k, "loadHtml failed to load the provided html", e, false, 8, null);
                    MetricsRecorder metricsRecorder = c.this.c;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.G.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    CountEvent countEventWithTag = countEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                    com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.b;
                    metricsRecorder.recordCountEvent(countEventWithTag.withTag(dVar2.c(), "invalid_url").withTag(c.l, strB));
                    c.this.c.recordTimerEvent(timerEventStartTimerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar2.c(), "invalid_url").withTag(c.l, strB));
                    return new x.a(l.b);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.b;
                timerEventStartTimerEvent = (TimerEvent) this.f9318a;
                ResultKt.throwOnFailure(obj);
                objM16548withTimeoutOrNullKLykuaI = obj;
            }
            if (objM16548withTimeoutOrNullKLykuaI == null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, c.k, "Ad failed to load due to timeout", null, false, 12, null);
                MetricsRecorder metricsRecorder2 = c.this.c;
                CountEvent countEvent2 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.G.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.d;
                CountEvent countEventWithTag2 = countEvent2.withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.b;
                metricsRecorder2.recordCountEvent(countEventWithTag2.withTag(dVar4.c(), "timeout_error").withTag(c.l, str));
                c.this.c.recordTimerEvent(timerEventStartTimerEvent.withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar4.c(), "timeout_error").withTag(c.l, str));
                return new x.a(l.f);
            }
            boolean zBooleanValue = c.this.d.b().getValue().booleanValue();
            l value = c.this.d.a().getValue();
            if (value != null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, c.k, "Ad failed to load due to unrecoverable error: " + value.name(), null, false, 12, null);
                MetricsRecorder metricsRecorder3 = c.this.c;
                CountEvent countEvent3 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.G.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.d;
                CountEvent countEventWithTag3 = countEvent3.withTag(dVar5.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar6 = com.moloco.sdk.internal.client_metrics_data.d.b;
                metricsRecorder3.recordCountEvent(countEventWithTag3.withTag(dVar6.c(), value.name()).withTag(c.l, str));
                c.this.c.recordTimerEvent(timerEventStartTimerEvent.withTag(dVar5.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar6.c(), value.name()).withTag(c.l, str));
                return new x.a(value);
            }
            if (zBooleanValue) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, c.k, "Ad loaded successfully in webView", null, false, 12, null);
                MetricsRecorder metricsRecorder4 = c.this.c;
                CountEvent countEvent4 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.G.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar7 = com.moloco.sdk.internal.client_metrics_data.d.d;
                metricsRecorder4.recordCountEvent(countEvent4.withTag(dVar7.c(), "success").withTag(c.l, str));
                c.this.c.recordTimerEvent(timerEventStartTimerEvent.withTag(dVar7.c(), "success").withTag(c.l, str));
                return new x.b(Unit.INSTANCE);
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, c.k, "Ad failed to load due to unknown error", null, false, 12, null);
            MetricsRecorder metricsRecorder5 = c.this.c;
            CountEvent countEvent5 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.G.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar8 = com.moloco.sdk.internal.client_metrics_data.d.d;
            CountEvent countEventWithTag4 = countEvent5.withTag(dVar8.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder5.recordCountEvent(countEventWithTag4.withTag(dVar9.c(), "unknown_error").withTag(c.l, str));
            c.this.c.recordTimerEvent(timerEventStartTimerEvent.withTag(dVar8.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar9.c(), "unknown_error").withTag(c.l, str));
            return new x.a(l.f9340a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$c, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView", f = "TemplateWebView.kt", i = {0, 0}, l = {132}, m = "performRenderingCheck", n = {"this", NativeProtocol.WEB_DIALOG_PARAMS}, s = {"L$0", "L$1"})
    public static final class C1580c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9322a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public C1580c(Continuation<? super C1580c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return c.this.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a) null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1", f = "TemplateWebView.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9323a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a c;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a d;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f9324a;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a b;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$d$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1$1", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1581a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9325a;
                public final /* synthetic */ c b;
                public final /* synthetic */ h.a c;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$d$a$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C1582a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f9326a;

                    static {
                        int[] iArr = new int[h.a.values().length];
                        try {
                            iArr[h.a.d.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[h.a.c.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f9326a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1581a(c cVar, h.a aVar, Continuation<? super C1581a> continuation) {
                    super(2, continuation);
                    this.b = cVar;
                    this.c = aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1581a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1581a(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f9325a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    WebSettings settings = this.b.getSettings();
                    int i = C1582a.f9326a[this.c.ordinal()];
                    settings.setMediaPlaybackRequiresUserGesture(i != 1 ? i != 2 ? this.b.getSettings().getMediaPlaybackRequiresUserGesture() : false : true);
                    return Unit.INSTANCE;
                }
            }

            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1$2", f = "TemplateWebView.kt", i = {}, l = {112, 113}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9327a;
                public final /* synthetic */ c b;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(c cVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.b = cVar;
                    this.c = aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.b, this.c, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
                
                    if (r6.a(r1, r5) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9327a;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.f9327a = 1;
                        if (DelayKt.delay(1500L, this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    c cVar = this.b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar = this.c;
                    this.f9327a = 2;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$d$a$c, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1", f = "TemplateWebView.kt", i = {0, 0}, l = {98}, m = "emit", n = {"this", "creativeType"}, s = {"L$0", "L$1"})
            public static final class C1583c extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Object f9328a;
                public Object b;
                public /* synthetic */ Object c;
                public final /* synthetic */ a<T> d;
                public int e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C1583c(a<? super T> aVar, Continuation<? super C1583c> continuation) {
                    super(continuation);
                    this.d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.c = obj;
                    this.e |= Integer.MIN_VALUE;
                    return this.d.emit(null, this);
                }
            }

            public a(c cVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar2) {
                this.f9324a = cVar;
                this.b = aVar;
                this.c = aVar2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(h.a aVar, Continuation<? super Unit> continuation) {
                C1583c c1583c;
                a<T> aVar2;
                h.a aVar3 = aVar;
                if (continuation instanceof C1583c) {
                    c1583c = (C1583c) continuation;
                    int i = c1583c.e;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c1583c.e = i - Integer.MIN_VALUE;
                    } else {
                        c1583c = new C1583c(this, continuation);
                    }
                }
                Object obj = c1583c.c;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c1583c.e;
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, c.k, "Playlist item displaying event received: " + aVar3, null, false, 12, null);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        C1581a c1581a = new C1581a(this.f9324a, aVar3, null);
                        c1583c.f9328a = this;
                        c1583c.b = aVar3;
                        c1583c.e = 1;
                        if (BuildersKt.withContext(main, c1581a, c1583c) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        aVar2 = this;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar3 = (h.a) c1583c.b;
                        aVar2 = (a) c1583c.f9328a;
                        ResultKt.throwOnFailure(obj);
                    }
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.info$default(molocoLogger, c.k, "Set playback: " + aVar2.f9324a.getSettings().getMediaPlaybackRequiresUserGesture(), null, false, 12, null);
                    if (aVar3 == h.a.d) {
                        MolocoLogger.info$default(molocoLogger, c.k, "Playlist item displaying event is MRAID, setting orientation to: " + aVar2.b.e().getValue(), null, false, 12, null);
                        aVar2.f9324a.f.setValue(n.a.i.a(aVar2.b.e().getValue()));
                        aVar2.b.d();
                        if (aVar2.c != null) {
                            BuildersKt__Builders_commonKt.launch$default(aVar2.f9324a.e, null, null, new b(aVar2.f9324a, aVar2.c, null), 3, null);
                        }
                    } else {
                        MolocoLogger.info$default(molocoLogger, c.k, "Playlist item displaying event is not MRAID, setting orientation to none", null, false, 12, null);
                        aVar2.f9324a.f.setValue(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.d, false, 2, null));
                    }
                } catch (Exception e) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, c.k, "Failed to access WebView settings", e, false, 8, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = aVar;
            this.d = aVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9323a;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<h.a> mutableSharedFlowC = c.this.b.c();
                    a aVar = new a(c.this, this.c, this.d);
                    this.f9323a = 1;
                    if (mutableSharedFlowC.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Exception e) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, c.k, "Error collecting playlist item displaying events", e, false, 8, null);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(Context context, i iVar, h hVar, MetricsRecorder metricsRecorder, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.d dVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2 = (i2 & 16) != 0 ? true : z;
        this(context, iVar, hVar, metricsRecorder, z2, (i2 & 32) != 0 ? new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.d(iVar, metricsRecorder, z2) : dVar);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        super.destroy();
    }

    public final StateFlow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b> getOrientation$moloco_sdk_release() {
        return this.f;
    }

    public final StateFlow<l> getUnrecoverableError() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, k, "onDetachedFromWindow called, cancelling viewScope", null, false, 12, null);
        CoroutineScopeKt.cancel$default(this.e, null, 1, null);
    }

    public final String b() {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                return (currentWebViewPackage == null || (str = currentWebViewPackage.versionName) == null) ? "unknown" : str;
            }
            PackageManager packageManager = getContext().getPackageManager();
            for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"com.google.android.webview", "com.android.webview", "com.android.chrome"})) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str2, 0);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, k, "Pre-O, legacy webview version: " + str2 + " → " + packageInfo.versionName, null, false, 12, null);
                String versionName = packageInfo.versionName;
                Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
                if (versionName.length() > 0) {
                    String versionName2 = packageInfo.versionName;
                    Intrinsics.checkNotNullExpressionValue(versionName2, "versionName");
                    return versionName2;
                }
            }
            return "unknown";
        } catch (Exception e) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, k, "WebView version retrieval exception", e, false, 8, null);
            return "unknown";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, i contentLoadedEventHandler, h playListItemDisplayingEventHandler, MetricsRecorder metricsRecorder, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.d webViewClientImpl) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentLoadedEventHandler, "contentLoadedEventHandler");
        Intrinsics.checkNotNullParameter(playListItemDisplayingEventHandler, "playListItemDisplayingEventHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(webViewClientImpl, "webViewClientImpl");
        this.f9317a = contentLoadedEventHandler;
        this.b = playListItemDisplayingEventHandler;
        this.c = metricsRecorder;
        this.d = webViewClientImpl;
        this.e = CoroutineScopeKt.CoroutineScope(AdapterAccess.INSTANCE.DispatcherProvider().getMain());
        this.f = StateFlowKt.MutableStateFlow(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.d, false, 2, null));
        setWebViewClient(webViewClientImpl);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        setSaveEnabled(false);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        setBackgroundColor(0);
        this.g = webViewClientImpl.a();
        this.h = webViewClientImpl.c();
    }

    public final StateFlow<Boolean> a() {
        return this.h;
    }

    public static /* synthetic */ void a(c cVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aVar2 = null;
        }
        cVar.a(aVar, aVar2);
    }

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a mraidCommunicationHub, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar) {
        Intrinsics.checkNotNullParameter(mraidCommunicationHub, "mraidCommunicationHub");
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new d(mraidCommunicationHub, aVar, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar, Continuation<? super Unit> continuation) throws Throwable {
        C1580c c1580c;
        Exception exc;
        c cVar;
        c cVar2;
        String str;
        if (continuation instanceof C1580c) {
            c1580c = (C1580c) continuation;
            int i2 = c1580c.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1580c.e = i2 - Integer.MIN_VALUE;
            } else {
                c1580c = new C1580c(continuation);
            }
        }
        Object objA = c1580c.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c1580c.e;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objA);
                try {
                    e eVar = e.f9336a;
                    float f = aVar.f();
                    c1580c.f9322a = this;
                    c1580c.b = aVar;
                    c1580c.e = 1;
                    objA = eVar.a(this, f, c1580c);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cVar2 = this;
                } catch (Exception e) {
                    exc = e;
                    cVar = this;
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, k, "Creative rendering check failed to sample WebView", exc, false, 8, null);
                    cVar2 = cVar;
                    str = "capture_failed";
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a) c1580c.b;
                cVar2 = (c) c1580c.f9322a;
                try {
                    ResultKt.throwOnFailure(objA);
                } catch (Exception e2) {
                    exc = e2;
                    cVar = cVar2;
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, k, "Creative rendering check failed to sample WebView", exc, false, 8, null);
                    cVar2 = cVar;
                    str = "capture_failed";
                }
            }
            str = ((Boolean) objA).booleanValue() ? "black" : "rendered";
            MolocoLogger.info$default(MolocoLogger.INSTANCE, k, "Black screen creative rendering check: result=".concat(str), null, false, 12, null);
            String strB = cVar2.b();
            cVar2.c.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.g0.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), str).withTag(com.moloco.sdk.internal.client_metrics_data.d.h.c(), aVar.d()).withTag(l, strB));
            try {
                Uri uriBuild = Uri.parse(aVar.e()).buildUpon().appendQueryParameter("result", str).appendQueryParameter(l, strB).build();
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVarC = a.i.f9082a.c();
                String string = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iVarC.a(string);
            } catch (Exception e3) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, k, "Creative rendering check URL fire failed", e3, false, 8, null);
            }
            return Unit.INSTANCE;
        } catch (CancellationException unused) {
            return Unit.INSTANCE;
        }
    }

    public final Object a(String str, long j2, Continuation<? super x<Unit, l>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new b(str, j2, null), continuation);
    }
}
