package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5147b extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h> {
    public static final int B = 8;
    public final StateFlow<Boolean> A;
    public final Context j;
    public final C5107e k;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i l;
    public final r m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z f9158n;
    public final com.moloco.sdk.internal.C o;
    public final CoroutineScope p;
    public final com.moloco.sdk.internal.services.s q;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h r;
    public final String s;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j t;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h u;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x> v;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e> w;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e> x;
    public final InterfaceC5144b y;
    public final MutableStateFlow<Boolean> z;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a */
    public static final class a implements InterfaceC5144b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MutableStateFlow<Boolean> f9159a;
        public final StateFlow<Boolean> b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a d;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C1548a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f9160a;

            static {
                int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.values().length];
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f9826a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.d.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.e.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.g.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f9160a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b, reason: collision with other inner class name */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$load$1", f = "AggregatedBanner.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
        public static final class C1549b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9161a;
            public final /* synthetic */ C5147b c;
            public final /* synthetic */ long d;
            public final /* synthetic */ InterfaceC5144b.a e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b$a, reason: collision with other inner class name */
            public static final class C1550a implements InterfaceC5144b.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC5144b.a f9162a;
                public final /* synthetic */ C5147b b;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C1551a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f9163a;

                    static {
                        int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.values().length];
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f9826a.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.b.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.c.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.d.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.e.ordinal()] = 5;
                        } catch (NoSuchFieldError unused5) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f.ordinal()] = 6;
                        } catch (NoSuchFieldError unused6) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.g.ordinal()] = 7;
                        } catch (NoSuchFieldError unused7) {
                        }
                        f9163a = iArr;
                    }
                }

                public C1550a(InterfaceC5144b.a aVar, C5147b c5147b) {
                    this.f9162a = aVar;
                    this.b = c5147b;
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
                public void a() {
                    InterfaceC5144b.a aVar = this.f9162a;
                    if (aVar != null) {
                        aVar.a();
                    }
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
                public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a timeoutError) {
                    Intrinsics.checkNotNullParameter(timeoutError, "timeoutError");
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType = this.b.getCreativeType();
                    switch (creativeType == null ? -1 : C1551a.f9163a[creativeType.ordinal()]) {
                        case -1:
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.b.s, "creativeType is null", new Throwable(), false, 8, null);
                            return;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            InterfaceC5144b.a aVar = this.f9162a;
                            if (aVar != null) {
                                aVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.h);
                                return;
                            }
                            return;
                        case 2:
                            InterfaceC5144b.a aVar2 = this.f9162a;
                            if (aVar2 != null) {
                                aVar2.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.i);
                                return;
                            }
                            return;
                        case 3:
                            InterfaceC5144b.a aVar3 = this.f9162a;
                            if (aVar3 != null) {
                                aVar3.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.j);
                                return;
                            }
                            return;
                        case 4:
                        case 5:
                        case 6:
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.b.s, "Template creative types should not be used with AggregatedBanner. Use TemplateBannerView instead.", null, false, 12, null);
                            return;
                        case 7:
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.b.s, "Unknown creative type for timeout error", null, false, 12, null);
                            return;
                    }
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b.a
                public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalError) {
                    Intrinsics.checkNotNullParameter(internalError, "internalError");
                    InterfaceC5144b.a aVar = this.f9162a;
                    if (aVar != null) {
                        aVar.a(internalError);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1549b(C5147b c5147b, long j, InterfaceC5144b.a aVar, Continuation<? super C1549b> continuation) {
                super(2, continuation);
                this.c = c5147b;
                this.d = j;
                this.e = aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C1549b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C1549b(this.c, this.d, this.e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9161a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = a.this;
                    this.f9161a = 1;
                    if (aVar.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl = this.c.getBannerImpl();
                if (bannerImpl != null) {
                    bannerImpl.a(this.d, new C1550a(this.e, this.c));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1", f = "AggregatedBanner.kt", i = {0}, l = {160}, m = "prepareBanner", n = {"this"}, s = {"L$0"})
        public static final class c extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f9164a;
            public /* synthetic */ Object b;
            public int d;

            public c(Continuation<? super c> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return a.this.a(this);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$d */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$2", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9165a;
            public /* synthetic */ boolean b;

            public d(Continuation<? super d> continuation) {
                super(2, continuation);
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                return ((d) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                d dVar = a.this.new d(continuation);
                dVar.b = ((Boolean) obj).booleanValue();
                return dVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return a(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9165a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a.this.f9159a.setValue(Boxing.boxBoolean(this.b));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$e */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$3", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9166a;
            public /* synthetic */ boolean b;
            public final /* synthetic */ C5147b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C5147b c5147b, Continuation<? super e> continuation) {
                super(2, continuation);
                this.c = c5147b;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                return ((e) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                e eVar = new e(this.c, continuation);
                eVar.b = ((Boolean) obj).booleanValue();
                return eVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return a(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9166a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.c.z.setValue(Boxing.boxBoolean(this.b));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$f */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$crType$1", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9167a;
            public final /* synthetic */ C5147b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(C5147b c5147b, Continuation<? super f> continuation) {
                super(2, continuation);
                this.b = c5147b;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> continuation) {
                return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9167a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarC = C5154h.f9201a.c(this.b.k.getAdm());
                this.b.t = jVarC;
                return jVarC;
            }
        }

        public a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar) {
            this.d = aVar;
            MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
            this.f9159a = MutableStateFlow;
            this.b = FlowKt.asStateFlow(MutableStateFlow);
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
        public StateFlow<Boolean> isLoaded() {
            return this.b;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5144b
        public void a(long j, InterfaceC5144b.a aVar) {
            BuildersKt__Builders_commonKt.launch$default(C5147b.this.p, null, null, new C1549b(C5147b.this, j, aVar, null), 3, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(Continuation<? super Unit> continuation) {
            c cVar;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType;
            a aVar;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl2;
            StateFlow<Boolean> stateFlowL;
            Flow flowOnEach;
            StateFlow<Boolean> stateFlowIsLoaded;
            Flow flowOnEach2;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i = cVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cVar.d = i - Integer.MIN_VALUE;
                } else {
                    cVar = new c(continuation);
                }
            }
            Object objWithContext = cVar.b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = cVar.d;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, C5147b.this.s, "Preparing banner", false, 4, null);
                creativeType = C5147b.this.getCreativeType();
                if (creativeType != null) {
                    aVar = this;
                    switch (C1548a.f9160a[creativeType.ordinal()]) {
                        case 1:
                            C5147b.this.o.a(C5147b.this);
                            C5147b.this.v = new N(C5147b.this.j, aVar.d, C5147b.this.l.c(), C5147b.this.m, C5147b.this.p, new L(C5147b.this.k, C5147b.this.p, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.f.a(C5147b.this.j), a.C1535a.f9074a.a(), true, null, 32, null));
                            break;
                        case 2:
                            C5147b.this.w = new z(C5147b.this.j, C5147b.this.k.getAdm(), C5147b.this.m, C5147b.this.f9158n, null, C5147b.this.p, 16, null);
                            break;
                        case 3:
                            Context context = C5147b.this.j;
                            com.moloco.sdk.internal.services.s sVar = C5147b.this.q;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h hVar = C5147b.this.r;
                            com.moloco.sdk.internal.ortb.model.y molocoSdkClickMetaData = C5147b.this.k.getExt().getMolocoSdkClickMetaData();
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a(context, null, sVar, hVar, (molocoSdkClickMetaData != null ? molocoSdkClickMetaData.getBannerClickMetaData() : null) != null, null, 34, null);
                            C5147b.this.x = new F(C5147b.this.j, C5147b.this.f9158n, aVar2, new E(C5147b.this.k.getAdm(), C5147b.this.p, aVar2), C5147b.this.p, null, 32, null);
                            break;
                        case 4:
                        case 5:
                        case 6:
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, C5147b.this.s, "Template creative types should not be used with AggregatedBanner. Use TemplateBannerView instead.", null, false, 12, null);
                            break;
                        case 7:
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, C5147b.this.s, "Unknown creative type for timeout error", null, false, 12, null);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    bannerImpl = C5147b.this.getBannerImpl();
                    if (bannerImpl != null && (stateFlowIsLoaded = bannerImpl.isLoaded()) != null && (flowOnEach2 = FlowKt.onEach(stateFlowIsLoaded, aVar.new d(null))) != null) {
                        FlowKt.launchIn(flowOnEach2, C5147b.this.p);
                    }
                    bannerImpl2 = C5147b.this.getBannerImpl();
                    if (bannerImpl2 != null && (stateFlowL = bannerImpl2.l()) != null && (flowOnEach = FlowKt.onEach(stateFlowL, new e(C5147b.this, null))) != null) {
                        FlowKt.launchIn(flowOnEach, C5147b.this.p);
                    }
                    C5147b c5147b = C5147b.this;
                    c5147b.setAdShowListener(c5147b.getAdShowListener());
                    return Unit.INSTANCE;
                }
                CoroutineContext coroutineContext = com.moloco.sdk.internal.scheduling.b.a().getDefault();
                f fVar = new f(C5147b.this, null);
                cVar.f9164a = this;
                cVar.d = 1;
                objWithContext = BuildersKt.withContext(coroutineContext, fVar, cVar);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (a) cVar.f9164a;
                ResultKt.throwOnFailure(objWithContext);
            }
            creativeType = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) objWithContext;
            switch (C1548a.f9160a[creativeType.ordinal()]) {
            }
            bannerImpl = C5147b.this.getBannerImpl();
            if (bannerImpl != null) {
                FlowKt.launchIn(flowOnEach2, C5147b.this.p);
            }
            bannerImpl2 = C5147b.this.getBannerImpl();
            if (bannerImpl2 != null) {
                FlowKt.launchIn(flowOnEach, C5147b.this.p);
            }
            C5147b c5147b2 = C5147b.this;
            c5147b2.setAdShowListener(c5147b2.getAdShowListener());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$b, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$destroy$1", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C1552b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9168a;

        public C1552b(Continuation<? super C1552b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C1552b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5147b.this.new C1552b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9168a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C5147b.super.destroy();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl = C5147b.this.getBannerImpl();
            if (bannerImpl != null) {
                bannerImpl.destroy();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5147b(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar, C5107e bid, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i options, r externalLinkHandler, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z watermark, com.moloco.sdk.internal.C viewLifecycleOwner, CoroutineScope scope, com.moloco.sdk.internal.services.s clickthroughService, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h buttonTracker) {
        super(context, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        this.j = context;
        this.k = bid;
        this.l = options;
        this.m = externalLinkHandler;
        this.f9158n = watermark;
        this.o = viewLifecycleOwner;
        this.p = scope;
        this.q = clickthroughService;
        this.r = buttonTracker;
        this.s = "AggregatedBanner";
        setTag("MolocoAggregatedBannerView");
        this.t = jVar;
        this.y = new a(customUserEventBuilderService);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.z = MutableStateFlow;
        this.A = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> getBannerImpl() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x> c = this.v;
        if (c != null) {
            return c;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e> c2 = this.w;
        return c2 == null ? this.x : c2;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    public void destroy() {
        BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new C1552b(null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public InterfaceC5144b getAdLoader() {
        return this.y;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.t;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h getAdShowListener() {
        return this.u;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void k() {
        setAdView(getBannerImpl());
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.InterfaceC5143a
    public StateFlow<Boolean> l() {
        return this.A;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void setAdShowListener(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h hVar) {
        this.u = hVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x> c = this.v;
        if (c != null) {
            c.setAdShowListener(hVar);
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e> c2 = this.w;
        if (c2 == null) {
            c2 = this.x;
        }
        if (c2 != null) {
            c2.setAdShowListener(hVar);
        }
    }
}
