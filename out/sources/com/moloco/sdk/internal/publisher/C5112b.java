package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.Optimizer;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.InterfaceC5098a;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.error.b;
import com.moloco.sdk.internal.i;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.service_locator.a;
import io.bidmachine.displays.NativePlacementBuilder;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5112b {
    public static final a f = new a(null);
    public static final int g = 8;
    public static final String h = "UNABLE_TO_CREATE_AD";
    public static final String i = "AdCreator";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StateFlow<Initialization> f8794a;
    public final com.moloco.sdk.internal.services.I b;
    public final C5113c c;
    public final Function1<Continuation<? super InterfaceC5098a>, Object> d;
    public final CoroutineContext e;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C1511b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8795a;

        static {
            int[] iArr = new int[Initialization.values().length];
            try {
                iArr[Initialization.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Initialization.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8795a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$c */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator", f = "AdCreator.kt", i = {0, 0, 0}, l = {511}, m = "awaitAdFactoryWithTimeoutOrNull", n = {"createAdType", "metricsRecorder", "awaitTimer"}, s = {"L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8796a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return C5112b.this.a(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$d */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$awaitAdFactoryWithTimeoutOrNull$2", f = "AdCreator.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC5098a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8797a;
        public final /* synthetic */ Function1<Continuation<? super InterfaceC5098a>, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Continuation<? super InterfaceC5098a>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC5098a> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8797a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super InterfaceC5098a>, Object> function1 = this.b;
            this.f8797a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$e */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createAdaptiveBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {222}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8798a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MetricsRecorder metricsRecorder, String str, String str2, String str3, Integer num, Continuation<? super e> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
            this.k = num;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new e(this.g, this.h, this.i, this.j, this.k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.d;
                long jA = C5112b.this.b.a();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8798a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jA;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8798a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                ViewParent viewParentA = interfaceC5098a.a(contextA, interfaceC5130fE, str2, hVar.g(), hVar.f(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z) new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.INLINE_ADAPTIVE_BANNER, com.moloco.sdk.internal.mediators.b.a(this.j), null), hVar.j(), new i.c(this.k), this.g);
                if (viewParentA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (viewParentA instanceof s) {
                        ((s) viewParentA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(viewParentA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$f */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createAnchoredAdaptiveBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {Optimizer.OPTIMIZATION_STANDARD}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8799a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MetricsRecorder metricsRecorder, String str, String str2, String str3, Integer num, Continuation<? super f> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
            this.k = num;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new f(this.g, this.h, this.i, this.j, this.k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.e;
                long jA = C5112b.this.b.a();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8799a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jA;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8799a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                ViewParent viewParentA = interfaceC5098a.a(contextA, interfaceC5130fE, str2, hVar.g(), hVar.f(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z) new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.ANCHORED_ADAPTIVE_BANNER, com.moloco.sdk.internal.mediators.b.a(this.j), null), hVar.j(), new i.a(this.k), this.g);
                if (viewParentA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (viewParentA instanceof s) {
                        ((s) viewParentA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(viewParentA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$g */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {71}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8800a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new g(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.f8894a;
                long jInvoke = C5112b.this.b.invoke();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8800a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jInvoke;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jInvoke;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8800a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                ViewParent viewParentB = interfaceC5098a.b(contextA, interfaceC5130fE, str2, hVar.g(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.BANNER, com.moloco.sdk.internal.mediators.b.a(this.j), null), hVar.j(), i.e.d, this.g);
                if (viewParentB != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (viewParentB instanceof s) {
                        ((s) viewParentB).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(viewParentB);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$h */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createBannerTablet$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {NativePlacementBuilder.TITLE_ASSET_ID}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8801a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new h(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.b;
                long jInvoke = C5112b.this.b.invoke();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8801a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jInvoke;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jInvoke;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8801a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                ViewParent viewParentC = interfaceC5098a.c(contextA, interfaceC5130fE, str2, hVar.g(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.BANNER, com.moloco.sdk.internal.mediators.b.a(this.j), null), hVar.j(), i.f.d, this.g);
                if (viewParentC != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (viewParentC instanceof s) {
                        ((s) viewParentC).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(viewParentC);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$i */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {357}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<InterstitialAd, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8802a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super i> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<InterstitialAd, MolocoAdError.AdCreateError>> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new i(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.h;
                long jInvoke = C5112b.this.b.invoke();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8802a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jInvoke;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jInvoke;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8802a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                InterstitialAd interstitialAdA = interfaceC5098a.a(contextA, interfaceC5130fE, str2, hVar.k(), hVar.f(), a.i.f9082a.c(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.INTERSTITIAL, com.moloco.sdk.internal.mediators.b.b(this.j), null), this.g);
                if (interstitialAdA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (interstitialAdA instanceof s) {
                        ((s) interstitialAdA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(interstitialAdA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$j */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createMREC$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {171}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8803a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super j> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new j(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.c;
                long jA = C5112b.this.b.a();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8803a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jA;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8803a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                ViewParent viewParentA = interfaceC5098a.a(contextA, interfaceC5130fE, str2, hVar.g(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.MREC, com.moloco.sdk.internal.mediators.b.c(this.j), null), hVar.j(), i.d.d, this.g);
                if (viewParentA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (viewParentA instanceof s) {
                        ((s) viewParentA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(viewParentA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$k */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createNativeAd$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {307}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<NativeAd, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8804a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super k> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<NativeAd, MolocoAdError.AdCreateError>> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new k(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.f;
                long jA = C5112b.this.b.a();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8804a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jA;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8804a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                com.moloco.sdk.internal.services.n nVarI = a.e.f9078a.i();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                NativeAd nativeAdA = interfaceC5098a.a(contextA, interfaceC5130fE, nVarI, str2, hVar.k(), hVar.f(), a.i.f9082a.c(), hVar.j(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.NATIVE, com.moloco.sdk.internal.mediators.b.d(this.j), null), hVar.i(), this.g);
                if (nativeAdA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (nativeAdA instanceof s) {
                        ((s) nativeAdA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(nativeAdA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$l */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createRewardedInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {404}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<RewardedInterstitialAd, MolocoAdError.AdCreateError>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8805a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ MetricsRecorder g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(MetricsRecorder metricsRecorder, String str, String str2, String str3, Continuation<? super l> continuation) {
            super(2, continuation);
            this.g = metricsRecorder;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<RewardedInterstitialAd, MolocoAdError.AdCreateError>> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5112b.this.new l(this.g, this.h, this.i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strA;
            Object objA;
            TimerEvent timerEvent;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.i;
                long jInvoke = C5112b.this.b.invoke();
                strA = C5112b.this.a();
                TimerEvent timerEventWithTag = this.g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.h.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Creating " + tVar + " ad with adUnitId: " + this.h, null, false, 12, null);
                C5112b c5112b = C5112b.this;
                Function1 function1 = c5112b.d;
                MetricsRecorder metricsRecorder = this.g;
                this.f8805a = tVar;
                this.b = strA;
                this.c = timerEventWithTag;
                this.d = jInvoke;
                this.e = 1;
                objA = c5112b.a(function1, tVar, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerEvent = timerEventWithTag;
                j = jInvoke;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.d;
                TimerEvent timerEvent2 = (TimerEvent) this.c;
                strA = (String) this.b;
                tVar = (t) this.f8805a;
                ResultKt.throwOnFailure(obj);
                timerEvent = timerEvent2;
                objA = obj;
            }
            String str = strA;
            t tVar2 = tVar;
            InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objA;
            if (interfaceC5098a != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f9073a.a();
                InterfaceC5130f interfaceC5130fE = a.b.f9075a.e();
                String str2 = this.h;
                a.h hVar = a.h.f9081a;
                RewardedInterstitialAd rewardedInterstitialAdA = interfaceC5098a.a(contextA, interfaceC5130fE, str2, hVar.k(), hVar.f(), a.i.f9082a.c(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.i), new C5111a(AdFormatType.REWARDED, com.moloco.sdk.internal.mediators.b.b(this.j), null), this.g, a.c.f9076a.b());
                if (rewardedInterstitialAdA != null) {
                    MetricsRecorder metricsRecorder2 = this.g;
                    CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                    metricsRecorder2.recordCountEvent(countEvent.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag("initial_sdk_init_state", str));
                    this.g.recordTimerEvent(timerEvent.withTag(dVar.c(), "success"));
                    if (rewardedInterstitialAdA instanceof s) {
                        ((s) rewardedInterstitialAdA).a(j, C5112b.this.b.a());
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, C5112b.i, "Created " + tVar2 + " ad with adUnitId: " + this.h, null, false, 12, null);
                    return new x.b(rewardedInterstitialAdA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = C5112b.this.a(this.h, str, timerEvent, tVar2, this.g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, C5112b.i, "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new x.a(adCreateErrorA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5112b(StateFlow<? extends Initialization> initializationState, com.moloco.sdk.internal.services.I timeProviderService, C5113c adCreatorConfiguration, Function1<? super Continuation<? super InterfaceC5098a>, ? extends Object> awaitAdFactory) {
        Intrinsics.checkNotNullParameter(initializationState, "initializationState");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        Intrinsics.checkNotNullParameter(adCreatorConfiguration, "adCreatorConfiguration");
        Intrinsics.checkNotNullParameter(awaitAdFactory, "awaitAdFactory");
        this.f8794a = initializationState;
        this.b = timeProviderService;
        this.c = adCreatorConfiguration;
        this.d = awaitAdFactory;
        this.e = com.moloco.sdk.internal.scheduling.b.a().getDefault();
    }

    public final Object d(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new j(metricsRecorder, str2, str3, str, null), continuation);
    }

    public final Object e(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<NativeAd, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new k(metricsRecorder, str2, str3, str, null), continuation);
    }

    public final Object f(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<RewardedInterstitialAd, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new l(metricsRecorder, str2, str3, str, null), continuation);
    }

    public static /* synthetic */ Object d(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.d(str, str2, metricsRecorder, str3, continuation);
    }

    public static /* synthetic */ Object e(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.e(str, str2, metricsRecorder, str3, continuation);
    }

    public static /* synthetic */ Object f(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.f(str, str2, metricsRecorder, str3, continuation);
    }

    public final Object b(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new h(metricsRecorder, str2, str3, str, null), continuation);
    }

    public final Object c(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<InterstitialAd, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new i(metricsRecorder, str2, str3, str, null), continuation);
    }

    public static /* synthetic */ Object b(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.b(str, str2, metricsRecorder, str3, continuation);
    }

    public static /* synthetic */ Object c(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.c(str, str2, metricsRecorder, str3, continuation);
    }

    public final Object a(String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new g(metricsRecorder, str2, str3, str, null), continuation);
    }

    public final Object b(String str, Integer num, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new f(metricsRecorder, str2, str3, str, num, null), continuation);
    }

    public static /* synthetic */ Object a(C5112b c5112b, String str, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return c5112b.a(str, str2, metricsRecorder, str3, (Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>) continuation);
    }

    public static /* synthetic */ Object b(C5112b c5112b, String str, Integer num, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        return c5112b.b(str, num, str2, metricsRecorder, str3, continuation);
    }

    public final Object a(String str, Integer num, String str2, MetricsRecorder metricsRecorder, String str3, Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>> continuation) {
        return BuildersKt.withContext(this.e, new e(metricsRecorder, str2, str3, str, num, null), continuation);
    }

    public static /* synthetic */ Object a(C5112b c5112b, String str, Integer num, String str2, MetricsRecorder metricsRecorder, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        return c5112b.a(str, num, str2, metricsRecorder, str3, (Continuation<? super com.moloco.sdk.internal.x<Banner, MolocoAdError.AdCreateError>>) continuation);
    }

    public final MolocoAdError.AdCreateError a(String str, String str2, TimerEvent timerEvent, t tVar, MetricsRecorder metricsRecorder) {
        CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.j.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
        CountEvent countEventWithTag = countEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("initial_sdk_init_state", str2).withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar.name());
        Initialization value = this.f8794a.getValue();
        int i2 = value == null ? -1 : C1511b.f8795a[value.ordinal()];
        if (i2 == -1) {
            com.moloco.sdk.internal.error.b bVarF = a.b.f9075a.f();
            StringBuilder sb = new StringBuilder("CREATE_");
            String upperCase = tVar.name().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            b.a.a(bVarF, sb.append(upperCase).append("_AD_FAILED_SDK_INIT_NOT_COMPLETED").toString(), null, 2, null);
            TimerEvent timerEventWithTag = timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder.recordTimerEvent(timerEventWithTag.withTag(dVar2.c(), "sdk_init_not_completed"));
            metricsRecorder.recordCountEvent(countEventWithTag.withTag(dVar2.c(), "sdk_init_not_completed"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, i, "Cannot retrieve AdFactory as SDK init was not called or not completed", null, false, 12, null);
            return MolocoAdError.AdCreateError.SDK_INIT_WAS_NOT_COMPLETED;
        }
        if (i2 == 1) {
            b.a.a(a.b.f9075a.f(), h, null, 2, null);
            TimerEvent timerEventWithTag2 = timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder.recordTimerEvent(timerEventWithTag2.withTag(dVar3.c(), "unable_to_create_ad"));
            metricsRecorder.recordCountEvent(countEventWithTag.withTag(dVar3.c(), "unable_to_create_ad"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, i, "Could not find the adUnitId that was requested for load: " + str, null, false, 12, null);
            return MolocoAdError.AdCreateError.UNABLE_TO_CREATE_AD;
        }
        if (i2 == 2) {
            com.moloco.sdk.internal.error.b bVarF2 = a.b.f9075a.f();
            StringBuilder sb2 = new StringBuilder("CREATE_");
            String upperCase2 = tVar.name().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            b.a.a(bVarF2, sb2.append(upperCase2).append("_AD_FAILED_SDK_INIT_FAILED").toString(), null, 2, null);
            TimerEvent timerEventWithTag3 = timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder.recordTimerEvent(timerEventWithTag3.withTag(dVar4.c(), "sdk_init_failed"));
            metricsRecorder.recordCountEvent(countEventWithTag.withTag(dVar4.c(), "sdk_init_failed"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, i, "Cannot create AdFactory as SDK init was failure", null, false, 12, null);
            return MolocoAdError.AdCreateError.SDK_INIT_FAILED;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Function1<? super Continuation<? super InterfaceC5098a>, ? extends Object> function1, t tVar, MetricsRecorder metricsRecorder, Continuation<? super InterfaceC5098a> continuation) {
        c cVar;
        TimerEvent timerEventStartTimerEvent;
        Object objM16548withTimeoutOrNullKLykuaI;
        t tVar2 = tVar;
        MetricsRecorder metricsRecorder2 = metricsRecorder;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            timerEventStartTimerEvent = metricsRecorder2.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.i.c());
            Duration duration = this.c.c().get(tVar2);
            long rawValue = duration != null ? duration.getRawValue() : this.c.d();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, i, "Waiting for AdFactory with timeout: " + ((Object) Duration.m16431toStringimpl(rawValue)), null, false, 12, null);
            d dVar = new d(function1, null);
            cVar.f8796a = tVar2;
            cVar.b = metricsRecorder2;
            cVar.c = timerEventStartTimerEvent;
            cVar.f = 1;
            objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(rawValue, dVar, cVar);
            if (objM16548withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TimerEvent timerEvent = (TimerEvent) cVar.c;
            metricsRecorder2 = (MetricsRecorder) cVar.b;
            t tVar3 = (t) cVar.f8796a;
            ResultKt.throwOnFailure(obj);
            timerEventStartTimerEvent = timerEvent;
            tVar2 = tVar3;
            objM16548withTimeoutOrNullKLykuaI = obj;
        }
        InterfaceC5098a interfaceC5098a = (InterfaceC5098a) objM16548withTimeoutOrNullKLykuaI;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, i, "AdFactory received: " + (interfaceC5098a != null), null, false, 12, null);
        metricsRecorder2.recordTimerEvent(timerEventStartTimerEvent.withTag(com.moloco.sdk.internal.client_metrics_data.d.c.c(), tVar2.name()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), interfaceC5098a != null ? "success" : LoginLogger.EVENT_EXTRAS_FAILURE));
        return objM16548withTimeoutOrNullKLykuaI;
    }

    public final String a() {
        String strName;
        Initialization value = this.f8794a.getValue();
        if (value == null || (strName = value.name()) == null) {
            return "not_invoked_or_in_progress";
        }
        String lowerCase = strName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase == null ? "not_invoked_or_in_progress" : lowerCase;
    }
}
