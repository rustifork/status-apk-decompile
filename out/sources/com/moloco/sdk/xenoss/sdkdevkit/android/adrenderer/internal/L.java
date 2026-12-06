package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.C5108f;
import com.moloco.sdk.internal.ortb.model.C5110h;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class L implements InterfaceC5144b {
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5107e f9130a;
    public final CoroutineScope b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d c;
    public final InterfaceC5159m d;
    public final boolean e;
    public final MetricsRecorder f;
    public com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c> g;
    public final MutableStateFlow<Boolean> h;
    public final StateFlow<Boolean> i;
    public Job j;
    public TimerEvent k;
    public String l;

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$captureLoadMetrics$2", f = "VastAdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9131a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return L.this.new a(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numE;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9131a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            L l = L.this;
            com.moloco.sdk.internal.utils.f fVar = com.moloco.sdk.internal.utils.f.f9062a;
            com.moloco.sdk.internal.utils.e eVarA = fVar.a(this.c.j().j());
            l.l = (eVarA == null || (numE = eVarA.e()) == null) ? null : fVar.b(numE.intValue());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1", f = "VastAdLoad.kt", i = {0}, l = {118, 132, 135}, m = "invokeSuspend", n = {"decDeferred"}, s = {"L$0"})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9132a;
        public /* synthetic */ Object b;
        public final /* synthetic */ InterfaceC5144b.a d;
        public final /* synthetic */ long e;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1", f = "VastAdLoad.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C5155i>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9133a;
            public final /* synthetic */ long b;
            public final /* synthetic */ C5155i c;
            public final /* synthetic */ L d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.L$b$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1542a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C5155i>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9134a;
                public final /* synthetic */ C5155i b;
                public final /* synthetic */ L c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1542a(C5155i c5155i, L l, Continuation<? super C1542a> continuation) {
                    super(2, continuation);
                    this.b = c5155i;
                    this.c = l;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C5155i> continuation) {
                    return ((C1542a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1542a(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9134a;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C5155i c5155i = this.b;
                        if (c5155i == null) {
                            return null;
                        }
                        L l = this.c;
                        InterfaceC5159m interfaceC5159m = l.d;
                        C5108f ext = l.f9130a.getExt();
                        String mtid = ext != null ? ext.getMtid() : null;
                        this.f9134a = 1;
                        obj = interfaceC5159m.a(c5155i, mtid, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (C5155i) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, C5155i c5155i, L l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = j;
                this.c = c5155i;
                this.d = l;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C5155i> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9133a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.b;
                    C1542a c1542a = new C1542a(this.c, this.d, null);
                    this.f9133a = 1;
                    obj = TimeoutKt.m16548withTimeoutOrNullKLykuaI(j, c1542a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C5155i c5155i = (C5155i) obj;
                return c5155i == null ? this.c : c5155i;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.L$b$b, reason: collision with other inner class name */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1", f = "VastAdLoad.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
        public static final class C1543b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9135a;
            public final /* synthetic */ long b;
            public final /* synthetic */ L c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.L$b$b$a */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9136a;
                public final /* synthetic */ L b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(L l, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.b = l;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9136a;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar = this.b.c;
                    String adm = this.b.f9130a.getAdm();
                    String strD = C5110h.d(this.b.f9130a);
                    this.f9136a = 1;
                    Object objA = dVar.a(adm, strD, false, this);
                    return objA == coroutine_suspended ? coroutine_suspended : objA;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1543b(long j, L l, Continuation<? super C1543b> continuation) {
                super(2, continuation);
                this.b = j;
                this.c = l;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
                return ((C1543b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1543b(this.b, this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9135a;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                long j = this.b;
                a aVar = new a(this.c, null);
                this.f9135a = 1;
                Object objM16547withTimeoutKLykuaI = TimeoutKt.m16547withTimeoutKLykuaI(j, aVar, this);
                return objM16547withTimeoutKLykuaI == coroutine_suspended ? coroutine_suspended : objM16547withTimeoutKLykuaI;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC5144b.a aVar, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.d = aVar;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = L.this.new b(this.d, this.e, continuation);
            bVar.b = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
        
            if (r1.a(r15, r14) != r0) goto L45;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r1v10, types: [kotlinx.coroutines.Deferred] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.internal.ortb.model.n dec;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.f9132a;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.b;
                    if (L.this.d() instanceof x.b) {
                        InterfaceC5144b.a aVar2 = this.d;
                        if (aVar2 != null) {
                            aVar2.a();
                        }
                        return Unit.INSTANCE;
                    }
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new C1543b(this.e, L.this, null), 3, null);
                    com.moloco.sdk.internal.ortb.model.B player = L.this.f9130a.getExt().getPlayer();
                    Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new a(this.e, (player == null || (dec = player.getDec()) == null) ? null : com.moloco.sdk.internal.l.a(dec), L.this, null), 3, null);
                    this.b = deferredAsync$default2;
                    this.f9132a = 1;
                    obj = deferredAsync$default.await(this);
                    r1 = deferredAsync$default2;
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r1 == 1) {
                    Deferred deferred = (Deferred) this.b;
                    ResultKt.throwOnFailure(obj);
                    r1 = deferred;
                } else {
                    if (r1 != 2) {
                        if (r1 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        L.this.h.setValue(Boxing.boxBoolean(true));
                        InterfaceC5144b.a aVar3 = this.d;
                        if (aVar3 != null) {
                            aVar3.a();
                        }
                        return Unit.INSTANCE;
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) this.b;
                    ResultKt.throwOnFailure(obj);
                    aVar = aVar4;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a.a(aVar, null, null, null, null, (C5155i) obj, 15, null);
                    L.this.a(new x.b(aVarA));
                    L l = L.this;
                    MetricsRecorder metricsRecorder = l.f;
                    l.k = metricsRecorder == null ? metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.w.c()) : null;
                    L l2 = L.this;
                    this.b = null;
                    this.f9132a = 3;
                }
                com.moloco.sdk.internal.x xVar = (com.moloco.sdk.internal.x) obj;
                if (!(xVar instanceof x.b)) {
                    if (!(xVar instanceof x.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    L.this.a((Deferred<C5155i>) r1, this.d, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((x.a) xVar).a());
                    return Unit.INSTANCE;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar).a();
                this.b = aVar5;
                this.f9132a = 2;
                Object objAwait = r1.await(this);
                if (objAwait != coroutine_suspended) {
                    aVar = aVar5;
                    obj = objAwait;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVarA2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a.a(aVar, null, null, null, null, (C5155i) obj, 15, null);
                    L.this.a(new x.b(aVarA2));
                    L l3 = L.this;
                    MetricsRecorder metricsRecorder2 = l3.f;
                    l3.k = metricsRecorder2 == null ? metricsRecorder2.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.w.c()) : null;
                    L l22 = L.this;
                    this.b = null;
                    this.f9132a = 3;
                }
                return coroutine_suspended;
            } catch (TimeoutCancellationException unused) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, M.f9140a, "main VAST ad didn't load due to timeout", false, 4, null);
                Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.b;
                L.this.a(new x.a(aVar6));
                InterfaceC5144b.a aVar7 = this.d;
                if (aVar7 != null) {
                    aVar7.a(aVar6);
                }
                return Unit.INSTANCE;
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1", f = "VastAdLoad.kt", i = {0, 1, 1}, l = {158, 173, 175, 178}, m = "invokeSuspend", n = {"$this$launch", "vastAdDeferred", "decDeferred"}, s = {"L$0", "L$0", "L$1"})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9137a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ InterfaceC5144b.a e;
        public final /* synthetic */ long f;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1", f = "VastAdLoad.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C5155i>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9138a;
            public final /* synthetic */ long b;
            public final /* synthetic */ C5155i c;
            public final /* synthetic */ L d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.L$c$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1544a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C5155i>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9139a;
                public final /* synthetic */ C5155i b;
                public final /* synthetic */ L c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1544a(C5155i c5155i, L l, Continuation<? super C1544a> continuation) {
                    super(2, continuation);
                    this.b = c5155i;
                    this.c = l;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C5155i> continuation) {
                    return ((C1544a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1544a(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9139a;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C5155i c5155i = this.b;
                        if (c5155i == null) {
                            return null;
                        }
                        L l = this.c;
                        InterfaceC5159m interfaceC5159m = l.d;
                        String mtid = l.f9130a.getExt().getMtid();
                        this.f9139a = 1;
                        obj = interfaceC5159m.a(c5155i, mtid, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (C5155i) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, C5155i c5155i, L l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = j;
                this.c = c5155i;
                this.d = l;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C5155i> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9138a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.b;
                    C1544a c1544a = new C1544a(this.c, this.d, null);
                    this.f9138a = 1;
                    obj = TimeoutKt.m16548withTimeoutOrNullKLykuaI(j, c1544a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C5155i c5155i = (C5155i) obj;
                return c5155i == null ? this.c : c5155i;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC5144b.a aVar, long j, Continuation<? super c> continuation) {
            super(2, continuation);
            this.e = aVar;
            this.f = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = L.this.new c(this.e, this.f, continuation);
            cVar.c = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x013b, code lost:
        
            if (r4.a(r2, r17) != r1) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0155  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object objA;
            Object objA2;
            com.moloco.sdk.internal.x xVar;
            Deferred deferred;
            com.moloco.sdk.internal.ortb.model.n dec;
            com.moloco.sdk.internal.x xVar2;
            Object objAwait;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.c;
                if (L.this.d() instanceof x.b) {
                    InterfaceC5144b.a aVar2 = this.e;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                    return Unit.INSTANCE;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar = L.this.c;
                String adm = L.this.f9130a.getAdm();
                String strD = C5110h.d(L.this.f9130a);
                this.c = coroutineScope;
                this.b = 1;
                objA = dVar.a(adm, strD, true, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.c;
                ResultKt.throwOnFailure(obj);
                objA = obj;
            } else {
                if (i == 2) {
                    deferred = (Deferred) this.f9137a;
                    com.moloco.sdk.internal.x xVar3 = (com.moloco.sdk.internal.x) this.c;
                    ResultKt.throwOnFailure(obj);
                    xVar = xVar3;
                    objA2 = obj;
                    xVar2 = (com.moloco.sdk.internal.x) objA2;
                    if (xVar2 instanceof x.b) {
                        if (!(xVar2 instanceof x.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MolocoLogger.debug$default(MolocoLogger.INSTANCE, M.f9140a, "main VAST ad didn't load due to failure or timeout", false, 4, null);
                        x.a aVar3 = (x.a) xVar2;
                        if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k) aVar3.a()).d()) {
                            L.this.b(deferred, this.e, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) aVar3.a());
                        } else {
                            L.this.a((Deferred<C5155i>) deferred, this.e, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) aVar3.a());
                        }
                        return Unit.INSTANCE;
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar).a();
                    this.c = aVar4;
                    this.f9137a = null;
                    this.b = 3;
                    objAwait = deferred.await(this);
                    if (objAwait != coroutine_suspended) {
                        aVar = aVar4;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a.a(aVar, null, null, null, null, (C5155i) objAwait, 15, null);
                        L.this.a(new x.b(aVarA));
                        L l = L.this;
                        MetricsRecorder metricsRecorder = l.f;
                        l.k = metricsRecorder == null ? metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.w.c()) : null;
                        L l2 = L.this;
                        this.c = null;
                        this.b = 4;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    L.this.h.setValue(Boxing.boxBoolean(true));
                    InterfaceC5144b.a aVar5 = this.e;
                    if (aVar5 != null) {
                        aVar5.a();
                    }
                    return Unit.INSTANCE;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) this.c;
                ResultKt.throwOnFailure(obj);
                aVar = aVar6;
                objAwait = obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVarA2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a.a(aVar, null, null, null, null, (C5155i) objAwait, 15, null);
                L.this.a(new x.b(aVarA2));
                L l3 = L.this;
                MetricsRecorder metricsRecorder2 = l3.f;
                l3.k = metricsRecorder2 == null ? metricsRecorder2.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.w.c()) : null;
                L l22 = L.this;
                this.c = null;
                this.b = 4;
            }
            CoroutineScope coroutineScope2 = coroutineScope;
            com.moloco.sdk.internal.x xVar4 = (com.moloco.sdk.internal.x) objA;
            com.moloco.sdk.internal.ortb.model.B player = L.this.f9130a.getExt().getPlayer();
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new a(this.f, (player == null || (dec = player.getDec()) == null) ? null : com.moloco.sdk.internal.l.a(dec), L.this, null), 3, null);
            if (!(xVar4 instanceof x.b)) {
                if (!(xVar4 instanceof x.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                L.this.a((Deferred<C5155i>) deferredAsync$default, this.e, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((x.a) xVar4).a());
                return Unit.INSTANCE;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar2 = L.this.c;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar4).a();
            long j = this.f;
            this.c = xVar4;
            this.f9137a = deferredAsync$default;
            this.b = 2;
            objA2 = dVar2.a(aVar7, j, this);
            if (objA2 != coroutine_suspended) {
                xVar = xVar4;
                deferred = deferredAsync$default;
                xVar2 = (com.moloco.sdk.internal.x) objA2;
                if (xVar2 instanceof x.b) {
                }
            }
            return coroutine_suspended;
        }
    }

    public L(C5107e bid, CoroutineScope scope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d loadVast, InterfaceC5159m decLoader, boolean z, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(loadVast, "loadVast");
        Intrinsics.checkNotNullParameter(decLoader, "decLoader");
        this.f9130a = bid;
        this.b = scope;
        this.c = loadVast;
        this.d = decLoader;
        this.e = z;
        this.f = metricsRecorder;
        this.g = new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.f9192a);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.h = MutableStateFlow;
        this.i = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
    public StateFlow<Boolean> isLoaded() {
        return this.i;
    }

    public final TimerEvent c() {
        return this.k;
    }

    public final com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c> d() {
        return this.g;
    }

    public final String b() {
        return this.l;
    }

    public final void c(long j, InterfaceC5144b.a aVar) {
        Job job = this.j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.j = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new c(aVar, j, null), 3, null);
    }

    public final void b(long j, InterfaceC5144b.a aVar) {
        Job job = this.j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.j = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new b(aVar, j, null), 3, null);
    }

    public final void a(com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c> xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.g = xVar;
    }

    public final void b(Deferred<C5155i> deferred, InterfaceC5144b.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.b;
        this.g = new x.a(cVar);
        if (aVar != null) {
            aVar.a(aVar2);
        }
    }

    public final Integer a() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar;
        com.moloco.sdk.internal.x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c> xVar = this.g;
        x.b bVar = xVar instanceof x.b ? (x.b) xVar : null;
        if (bVar == null || (aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) bVar.a()) == null) {
            return null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVarA = this.c.a(aVar.j().l());
        if (cVarA instanceof c.a) {
            return 100;
        }
        if (cVarA instanceof c.C1561c) {
            c.d dVarD = ((c.C1561c) cVarA).d();
            if (dVarD.d() > 0) {
                return Integer.valueOf((int) ((dVarD.c() * ((long) 100)) / dVarD.d()));
            }
        } else if (!(cVarA instanceof c.b)) {
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }

    public /* synthetic */ L(C5107e c5107e, CoroutineScope coroutineScope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar, InterfaceC5159m interfaceC5159m, boolean z, MetricsRecorder metricsRecorder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5107e, coroutineScope, dVar, interfaceC5159m, z, (i & 32) != 0 ? null : metricsRecorder);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
    public void a(long j, InterfaceC5144b.a aVar) {
        if (this.e) {
            c(j, aVar);
        } else {
            b(j, aVar);
        }
    }

    public final void a(Deferred<C5155i> deferred, InterfaceC5144b.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, M.f9140a, "Vast AD failed to load: " + cVar, null, false, 12, null);
        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        this.g = new x.a(cVar);
        if (aVar != null) {
            aVar.a(cVar);
        }
    }

    public final Object a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new a(aVar, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
