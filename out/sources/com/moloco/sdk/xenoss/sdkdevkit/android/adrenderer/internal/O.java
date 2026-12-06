package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class O implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y> {
    public static final a l = new a(null);
    public static final int m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f9143n = "VastFullscreenAdImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9144a;
    public final C5107e b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z c;
    public final MetricsRecorder d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j e;
    public final CoroutineScope f;
    public final L g;
    public final MutableStateFlow<Boolean> h;
    public final StateFlow<Boolean> i;
    public final MutableStateFlow<Boolean> j;
    public final StateFlow<Boolean> k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastFullscreenAdImpl$show$1", f = "VastFullscreenAd.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9145a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x c;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y d;

        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, O.class, "onClose", "onClose()V", 0);
            }

            public final void a() {
                ((O) this.receiver).o();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y yVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = xVar;
            this.d = yVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O.this.new b(this.c, this.d, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v23, types: [T, com.moloco.sdk.acm.CountEvent] */
        /* JADX WARN: Type inference failed for: r15v33, types: [T, com.moloco.sdk.acm.CountEvent] */
        /* JADX WARN: Type inference failed for: r15v36, types: [T, com.moloco.sdk.acm.CountEvent] */
        /* JADX WARN: Type inference failed for: r15v37, types: [T, com.moloco.sdk.acm.CountEvent] */
        /* JADX WARN: Type inference failed for: r15v38, types: [T, com.moloco.sdk.acm.CountEvent] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Throwable th;
            Integer numE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9145a;
            boolean z = false;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    bVar = this;
                    O.this.h.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    O.this.h.setValue(Boxing.boxBoolean(false));
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c> xVarD = O.this.g.d();
            if (xVarD instanceof x.a) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((x.a) xVarD).a();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar = this.c;
                if (xVar != null) {
                    xVar.a(cVar);
                }
                return Unit.INSTANCE;
            }
            if (!(xVarD instanceof x.b)) {
                throw new NoWhenBranchMatchedException();
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVarD).a();
            if (!aVar.j().j().exists()) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, O.f9143n, "VAST ad media file does not exist", null, false, 12, null);
                File fileJ = aVar.j().j();
                com.moloco.sdk.internal.utils.f fVar = com.moloco.sdk.internal.utils.f.f9062a;
                File cacheDir = O.this.f9144a.getCacheDir();
                Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
                com.moloco.sdk.internal.utils.e eVarA = fVar.a(cacheDir);
                String strB = (eVarA == null || (numE = eVarA.e()) == null) ? null : fVar.b(numE.intValue());
                String strA = fVar.a(fileJ, O.this.f9144a);
                File parentFile = fileJ.getParentFile();
                Integer numA = O.this.g.a();
                String strA2 = numA != null ? fVar.a(numA.intValue()) : null;
                MolocoLogger.info$default(molocoLogger, O.f9143n, StringsKt.trimIndent("\n                    ACM Event: vast_show_file_not_exists\n                    - storage_bucket_at_show: " + strB + "\n                    - storage_bucket_at_load: " + O.this.g.b() + "\n                    - download_bucket_at_show: " + strA2 + "\n                    - cache_location_type: " + strA + "\n                    - cache_dir_exists: " + (parentFile != null && parentFile.exists()) + "\n                "), null, false, 12, null);
                TimerEvent timerEventC = O.this.g.c();
                if (timerEventC != null) {
                    O.this.d.recordTimerEvent(timerEventC);
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.a0.c());
                if (parentFile != null && parentFile.exists()) {
                    z = true;
                }
                ?? WithTag = countEvent.withTag("cache_dir_exists", String.valueOf(z));
                objectRef.element = WithTag;
                if (strB != null) {
                    objectRef.element = WithTag.withTag("storage_bucket_at_show", strB);
                }
                String strB2 = O.this.g.b();
                if (strB2 != null) {
                    objectRef.element = ((CountEvent) objectRef.element).withTag("storage_bucket_at_load", strB2);
                }
                if (strA2 != null) {
                    objectRef.element = ((CountEvent) objectRef.element).withTag("download_bucket_at_show", strA2);
                }
                if (strA != null) {
                    objectRef.element = ((CountEvent) objectRef.element).withTag("cache_location_type", strA);
                }
                O.this.d.recordCountEvent((CountEvent) objectRef.element);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar2 = this.c;
                if (xVar2 != null) {
                    xVar2.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.d);
                }
                return Unit.INSTANCE;
            }
            try {
                VastActivity.Companion companion = VastActivity.INSTANCE;
                Context context = O.this.f9144a;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y yVar = this.d;
                a aVar2 = new a(O.this);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z zVar = O.this.c;
                String bundle = O.this.b.getBundle();
                MetricsRecorder metricsRecorder = O.this.d;
                final O o = O.this;
                final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar3 = this.c;
                Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b, Unit> function1 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.O$b$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O.b.a(o, xVar3, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) obj2);
                    }
                };
                this.f9145a = 1;
                bVar = this;
                try {
                    if (companion.a(aVar, context, yVar, aVar2, zVar, bundle, metricsRecorder, function1, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    O.this.h.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    O.this.h.setValue(Boxing.boxBoolean(false));
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                bVar = this;
            }
        }

        public static final Unit a(O o, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar) {
            o.a(bVar, xVar);
            return Unit.INSTANCE;
        }
    }

    public O(Context context, C5107e bid, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d loadVast, InterfaceC5159m decLoader, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z watermark, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(loadVast, "loadVast");
        Intrinsics.checkNotNullParameter(decLoader, "decLoader");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f9144a = context;
        this.b = bid;
        this.c = watermark;
        this.d = metricsRecorder;
        this.e = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f9826a;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f = CoroutineScope;
        this.g = new L(bid, CoroutineScope, loadVast, decLoader, z, metricsRecorder);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.h = MutableStateFlow;
        this.i = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.j = MutableStateFlow2;
        this.k = MutableStateFlow2;
    }

    public static Object h(O o) {
        return Reflection.property0(new PropertyReference0Impl(o.g, L.class, "isLoaded", "isLoaded()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.j.setValue(Boolean.TRUE);
        this.h.setValue(Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f, null, 1, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.e;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
    public StateFlow<Boolean> isLoaded() {
        return this.g.isLoaded();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n
    public StateFlow<Boolean> k() {
        return this.k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5143a
    public StateFlow<Boolean> l() {
        return this.i;
    }

    public final void q() {
        this.h.setValue(Boolean.TRUE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
    public void a(long j, InterfaceC5144b.a aVar) {
        this.g.a(j, aVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y options, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar) {
        Intrinsics.checkNotNullParameter(options, "options");
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new b(xVar, options, null), 3, null);
    }

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b event, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x xVar) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, b.g.b)) {
            q();
            return;
        }
        if (Intrinsics.areEqual(event, b.C1611b.b)) {
            q();
            return;
        }
        if (Intrinsics.areEqual(event, b.d.b)) {
            q();
            return;
        }
        if (Intrinsics.areEqual(event, b.i.b)) {
            if (xVar != null) {
                xVar.a(true);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(event, b.j.b)) {
            if (xVar != null) {
                xVar.a();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(event, b.c.b)) {
            if (xVar != null) {
                xVar.a(false);
            }
        } else if (Intrinsics.areEqual(event, b.a.b)) {
            if (xVar != null) {
                xVar.b();
            }
        } else if (event instanceof b.f) {
            if (xVar != null) {
                xVar.a(((b.f) event).a());
            }
        } else if (!Intrinsics.areEqual(event, b.h.b) && !Intrinsics.areEqual(event, b.e.b)) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
