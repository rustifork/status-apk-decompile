package com.moloco.sdk.internal.services.init;

import com.facebook.login.LoginLogger;
import com.facebook.react.bridge.BaseJavaModule;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.init.j;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.MediationInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes14.dex */
public final class l implements k {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.init.d f9024a;
    public final g b;
    public final CoroutineScope c;
    public Init.SDKInitResponse d;

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0, 0, 0, 1}, l = {MBSupportMuteAdType.REWARD_VIDEO, 107}, m = "fetchInitResponse", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9025a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return l.this.a(null, null, null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitServiceImpl$fetchInitResponse$3", f = "InitService.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9026a;
        public final /* synthetic */ String c;
        public final /* synthetic */ MediationInfo d;
        public final /* synthetic */ MetricsRecorder e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = str;
            this.d = mediationInfo;
            this.e = metricsRecorder;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new b(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9026a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Async fetching init response", null, false, 12, null);
                l lVar = l.this;
                String str = this.c;
                MediationInfo mediationInfo = this.d;
                MetricsRecorder metricsRecorder = this.e;
                this.f9026a = 1;
                if (lVar.a(str, mediationInfo, metricsRecorder, true, (Continuation<? super x<Init.SDKInitResponse, j>>) this) == coroutine_suspended) {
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

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 4, 4, 4, 4, 4, 4}, l = {135, 144, 146, 183, 196}, m = "fetchServerInitResponse$moloco_sdk_release", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "result", "asyncFetch", "attempt", "metricsRecorder", "it", "cacheKey", "$this$fetchServerInitResponse_u24lambda_u244_u24lambda_u242_u24lambda_u241", "asyncFetch", "attempt", "metricsRecorder", "it", "asyncFetch", "attempt", "result", "this", "appKey", "mediationInfo", "metricsRecorder", "result", "asyncFetch"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9027a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public boolean g;
        public int h;
        public int i;
        public int j;
        public /* synthetic */ Object k;
        public int m;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return l.this.a((String) null, (MediationInfo) null, (MetricsRecorder) null, false, (Continuation<? super x<Init.SDKInitResponse, j>>) this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0}, l = {68}, m = "performInit", n = {"metricsRecorder", "performInitEvent"}, s = {"L$0", "L$1"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9028a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return l.this.a(null, null, this);
        }
    }

    public l(com.moloco.sdk.internal.services.init.d initApi, g initCache, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(initApi, "initApi");
        Intrinsics.checkNotNullParameter(initCache, "initCache");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9024a = initApi;
        this.b = initCache;
        this.c = scope;
    }

    @Override // com.moloco.sdk.internal.services.init.k
    public Init.SDKInitResponse a() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.init.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(String str, MediationInfo mediationInfo, Continuation<? super x<Init.SDKInitResponse, j>> continuation) {
        d dVar;
        MetricsRecorder metricsRecorder;
        TimerEvent timerEvent;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.e = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MetricsRecorder metricsRecorderCreate = MetricsRecorder.INSTANCE.create(mediationInfo.getName());
            TimerEvent timerEventStartTimerEvent = metricsRecorderCreate.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.c.c());
            dVar.f9028a = metricsRecorderCreate;
            dVar.b = timerEventStartTimerEvent;
            dVar.e = 1;
            Object objA = a(str, mediationInfo, metricsRecorderCreate, dVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            metricsRecorder = metricsRecorderCreate;
            obj = objA;
            timerEvent = timerEventStartTimerEvent;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            timerEvent = (TimerEvent) dVar.b;
            metricsRecorder = (MetricsRecorder) dVar.f9028a;
            ResultKt.throwOnFailure(obj);
        }
        com.moloco.sdk.internal.services.init.c cVar = (com.moloco.sdk.internal.services.init.c) obj;
        x<Init.SDKInitResponse, j> xVarD = cVar.d();
        if (xVarD instanceof x.a) {
            CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.d.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.d;
            metricsRecorder.recordCountEvent(countEvent.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("state", cVar.c()));
            metricsRecorder.recordTimerEvent(timerEvent.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("state", cVar.c()));
        } else if (xVarD instanceof x.b) {
            CountEvent countEvent2 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.d.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.d;
            metricsRecorder.recordCountEvent(countEvent2.withTag(dVar3.c(), "success").withTag("state", cVar.c()));
            metricsRecorder.recordTimerEvent(timerEvent.withTag(dVar3.c(), "success").withTag("state", cVar.c()));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return cVar.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, Continuation<? super com.moloco.sdk.internal.services.init.c> continuation) {
        a aVar;
        l lVar;
        String str2;
        MetricsRecorder metricsRecorder2;
        MediationInfo mediationInfo2;
        l lVar2;
        x xVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.g = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object objA = aVar2.e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.g;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            Init.SDKInitResponse sDKInitResponse = this.d;
            if (sDKInitResponse != null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Returning current session init response", null, false, 12, null);
                return new com.moloco.sdk.internal.services.init.c(new x.b(sDKInitResponse), "in_memory");
            }
            g gVar = this.b;
            com.moloco.sdk.internal.services.init.a aVar3 = new com.moloco.sdk.internal.services.init.a(str);
            aVar2.f9025a = this;
            aVar2.b = str;
            aVar2.c = mediationInfo;
            aVar2.d = metricsRecorder;
            aVar2.g = 1;
            objA = gVar.a(aVar3, metricsRecorder, aVar2);
            if (objA != coroutine_suspended) {
                lVar = this;
                str2 = str;
                metricsRecorder2 = metricsRecorder;
                mediationInfo2 = mediationInfo;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar2 = (l) aVar2.f9025a;
            ResultKt.throwOnFailure(objA);
            xVar = (x) objA;
            if (!(xVar instanceof x.b)) {
                lVar2.d = (Init.SDKInitResponse) ((x.b) xVar).a();
            } else if (xVar instanceof x.a) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Fetching init response failed", null, false, 12, null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return new com.moloco.sdk.internal.services.init.c(xVar, "network");
        }
        MetricsRecorder metricsRecorder3 = (MetricsRecorder) aVar2.d;
        MediationInfo mediationInfo3 = (MediationInfo) aVar2.c;
        String str3 = (String) aVar2.b;
        l lVar3 = (l) aVar2.f9025a;
        ResultKt.throwOnFailure(objA);
        metricsRecorder2 = metricsRecorder3;
        mediationInfo2 = mediationInfo3;
        str2 = str3;
        lVar = lVar3;
        Init.SDKInitResponse sDKInitResponse2 = (Init.SDKInitResponse) objA;
        if (sDKInitResponse2 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Returning cached init response", null, false, 12, null);
            lVar.d = sDKInitResponse2;
            BuildersKt__Builders_commonKt.launch$default(lVar.c, null, null, lVar.new b(str2, mediationInfo2, metricsRecorder2, null), 3, null);
            return new com.moloco.sdk.internal.services.init.c(new x.b(sDKInitResponse2), "cache");
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "No cached response, fetching from server", null, false, 12, null);
        aVar2.f9025a = lVar;
        aVar2.b = null;
        aVar2.c = null;
        aVar2.d = null;
        aVar2.g = 2;
        objA = lVar.a(str2, mediationInfo2, metricsRecorder2, false, (Continuation<? super x<Init.SDKInitResponse, j>>) aVar2);
        if (objA != coroutine_suspended) {
            lVar2 = lVar;
            xVar = (x) objA;
            if (!(xVar instanceof x.b)) {
            }
            return new com.moloco.sdk.internal.services.init.c(xVar, "network");
        }
        return coroutine_suspended;
    }

    @Override // com.moloco.sdk.internal.services.init.k
    public Object a(Continuation<? super Unit> continuation) {
        this.d = null;
        Object objA = this.b.a(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x02f4, code lost:
    
        if (r0.b(r2, r14, r1) == r3) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0368  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0346 -> B:79:0x034e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, boolean z, Continuation<? super x<Init.SDKInitResponse, j>> continuation) {
        c cVar;
        l lVar;
        boolean z2;
        Ref.ObjectRef objectRef;
        c cVar2;
        l lVar2;
        int i;
        int i2;
        String str2;
        MediationInfo mediationInfo2;
        MetricsRecorder metricsRecorder2;
        String str3;
        Ref.ObjectRef objectRef2;
        T t;
        Init.SDKInitResponse sDKInitResponse;
        boolean z3;
        int i3;
        MetricsRecorder metricsRecorder3;
        Init.SDKInitResponse sDKInitResponse2;
        com.moloco.sdk.internal.services.init.a aVar;
        g gVar;
        boolean z4;
        int i4;
        c cVar3;
        Ref.ObjectRef objectRef3;
        MetricsRecorder metricsRecorder4;
        int i5;
        String str4;
        MediationInfo mediationInfo3;
        l lVar3;
        boolean z5;
        int i6;
        T t2;
        T t3;
        x xVar;
        x xVar2;
        Object objValueOf;
        x xVar3;
        x xVar4;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i7 = cVar.m;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                cVar.m = i7 - Integer.MIN_VALUE;
                lVar = this;
            } else {
                lVar = this;
                cVar = lVar.new c(continuation);
            }
        }
        Object obj = cVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = cVar.m;
        String str5 = BaseJavaModule.METHOD_TYPE_ASYNC;
        String str6 = "result";
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            z2 = z;
            objectRef = new Ref.ObjectRef();
            cVar2 = cVar;
            lVar2 = lVar;
            i = 0;
            i2 = 3;
            str2 = str;
            mediationInfo2 = mediationInfo;
            metricsRecorder2 = metricsRecorder;
            if (i < i2) {
            }
        } else {
            if (i8 == 1) {
                i4 = cVar.j;
                i6 = cVar.i;
                int i9 = cVar.h;
                boolean z6 = cVar.g;
                objectRef = (Ref.ObjectRef) cVar.f;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) cVar.e;
                metricsRecorder4 = (MetricsRecorder) cVar.d;
                MediationInfo mediationInfo4 = (MediationInfo) cVar.c;
                str4 = (String) cVar.b;
                l lVar4 = (l) cVar.f9027a;
                ResultKt.throwOnFailure(obj);
                i5 = i9;
                z5 = z6;
                lVar3 = lVar4;
                mediationInfo3 = mediationInfo4;
                objectRef3 = objectRef4;
                t2 = obj;
                objectRef.element = t2;
                t3 = objectRef3.element;
                if (t3 != 0) {
                }
                if (xVar instanceof x.b) {
                }
                return coroutine_suspended;
            }
            if (i8 == 2) {
                i4 = cVar.h;
                z4 = cVar.g;
                gVar = (g) cVar.d;
                aVar = (com.moloco.sdk.internal.services.init.a) cVar.c;
                sDKInitResponse2 = (Init.SDKInitResponse) cVar.b;
                MetricsRecorder metricsRecorder5 = (MetricsRecorder) cVar.f9027a;
                ResultKt.throwOnFailure(obj);
                cVar3 = cVar;
                metricsRecorder3 = metricsRecorder5;
                MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Updating cache to new init response", null, false, 12, null);
                cVar3.f9027a = metricsRecorder3;
                cVar3.b = sDKInitResponse2;
                cVar3.c = null;
                cVar3.d = null;
                cVar3.g = z4;
                cVar3.h = i4;
                cVar3.m = 3;
                if (gVar.a(aVar, metricsRecorder3, sDKInitResponse2, cVar3) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i8 == 3) {
                i3 = cVar.h;
                z3 = cVar.g;
                sDKInitResponse = (Init.SDKInitResponse) cVar.b;
                metricsRecorder3 = (MetricsRecorder) cVar.f9027a;
                ResultKt.throwOnFailure(obj);
                metricsRecorder3.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.e.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f.c(), String.valueOf(i3)).withTag(str5, String.valueOf(z3)));
                return new x.b(sDKInitResponse);
            }
            if (i8 == 4) {
                objectRef2 = (Ref.ObjectRef) cVar.f9027a;
                ResultKt.throwOnFailure(obj);
                str3 = "result";
                t = objectRef2.element;
                if (t == 0) {
                }
            } else {
                if (i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i10 = cVar.i;
                int i11 = cVar.h;
                boolean z7 = cVar.g;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) cVar.e;
                MetricsRecorder metricsRecorder6 = (MetricsRecorder) cVar.d;
                MediationInfo mediationInfo5 = (MediationInfo) cVar.c;
                String str7 = (String) cVar.b;
                lVar3 = (l) cVar.f9027a;
                ResultKt.throwOnFailure(obj);
                cVar2 = cVar;
                mediationInfo2 = mediationInfo5;
                metricsRecorder4 = metricsRecorder6;
                z2 = z7;
                String str8 = BaseJavaModule.METHOD_TYPE_ASYNC;
                str4 = str7;
                str3 = "result";
                i2 = i11;
                objectRef = objectRef5;
                int i12 = i10 + 1;
                str5 = str8;
                str2 = str4;
                metricsRecorder2 = metricsRecorder4;
                str6 = str3;
                lVar2 = lVar3;
                i = i12;
                if (i < i2) {
                    com.moloco.sdk.internal.services.init.d dVar = lVar2.f9024a;
                    cVar2.f9027a = lVar2;
                    cVar2.b = str2;
                    cVar2.c = mediationInfo2;
                    cVar2.d = metricsRecorder2;
                    cVar2.e = objectRef;
                    cVar2.f = objectRef;
                    cVar2.g = z2;
                    cVar2.h = i2;
                    cVar2.i = i;
                    cVar2.j = i;
                    cVar2.m = 1;
                    Object objA = dVar.a(str2, mediationInfo2, metricsRecorder2, cVar2);
                    if (objA != coroutine_suspended) {
                        metricsRecorder4 = metricsRecorder2;
                        i4 = i;
                        objectRef3 = objectRef;
                        lVar3 = lVar2;
                        str4 = str2;
                        t2 = objA;
                        i5 = i2;
                        mediationInfo3 = mediationInfo2;
                        cVar = cVar2;
                        z5 = z2;
                        i6 = i4;
                        objectRef.element = t2;
                        t3 = objectRef3.element;
                        if (t3 != 0) {
                            Intrinsics.throwUninitializedPropertyAccessException(str6);
                            xVar = null;
                        } else {
                            xVar = (x) t3;
                        }
                        if (xVar instanceof x.b) {
                            T t4 = objectRef3.element;
                            if (t4 == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException(str6);
                                xVar3 = null;
                            } else {
                                xVar3 = (x) t4;
                            }
                            Intrinsics.checkNotNull(xVar3, "null cannot be cast to non-null type com.moloco.sdk.internal.Result.Success<com.moloco.sdk.Init.SDKInitResponse, com.moloco.sdk.internal.services.init.InitFailure>");
                            Init.SDKInitResponse sDKInitResponse3 = (Init.SDKInitResponse) ((x.b) xVar3).a();
                            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                            MolocoLogger.info$default(molocoLogger, m.f9029a, "Init, successful in attempt(#" + i4 + ')', null, false, 12, null);
                            com.moloco.sdk.internal.services.init.a aVar2 = new com.moloco.sdk.internal.services.init.a(str4);
                            g gVar2 = lVar3.b;
                            MolocoLogger.info$default(molocoLogger, m.f9029a, "Clearing cache for old init response", null, false, 12, null);
                            cVar.f9027a = metricsRecorder4;
                            cVar.b = sDKInitResponse3;
                            cVar.c = aVar2;
                            cVar.d = gVar2;
                            cVar.e = null;
                            cVar.f = null;
                            cVar.g = z5;
                            cVar.h = i4;
                            cVar.m = 2;
                            if (gVar2.b(aVar2, metricsRecorder4, cVar) != coroutine_suspended) {
                                aVar = aVar2;
                                z4 = z5;
                                gVar = gVar2;
                                sDKInitResponse2 = sDKInitResponse3;
                                cVar3 = cVar;
                                metricsRecorder3 = metricsRecorder4;
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, m.f9029a, "Updating cache to new init response", null, false, 12, null);
                                cVar3.f9027a = metricsRecorder3;
                                cVar3.b = sDKInitResponse2;
                                cVar3.c = null;
                                cVar3.d = null;
                                cVar3.g = z4;
                                cVar3.h = i4;
                                cVar3.m = 3;
                                if (gVar.a(aVar, metricsRecorder3, sDKInitResponse2, cVar3) != coroutine_suspended) {
                                    i3 = i4;
                                    z3 = z4;
                                    sDKInitResponse = sDKInitResponse2;
                                    metricsRecorder3.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.e.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f.c(), String.valueOf(i3)).withTag(str5, String.valueOf(z3)));
                                    return new x.b(sDKInitResponse);
                                }
                            }
                        } else if (xVar instanceof x.a) {
                            T t5 = objectRef3.element;
                            if (t5 == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException(str6);
                                xVar2 = null;
                            } else {
                                xVar2 = (x) t5;
                            }
                            Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.moloco.sdk.internal.Result.Failure<com.moloco.sdk.Init.SDKInitResponse, com.moloco.sdk.internal.services.init.InitFailure>");
                            x.a aVar3 = (x.a) xVar2;
                            j jVar = (j) aVar3.a();
                            if (jVar instanceof j.a) {
                                objValueOf = ((j.a) jVar).a();
                            } else {
                                if (!(jVar instanceof j.b)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                objValueOf = String.valueOf(((j.b) jVar).a());
                            }
                            str3 = str6;
                            metricsRecorder4.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.e.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f.c(), String.valueOf(i4)).withTag(com.moloco.sdk.internal.client_metrics_data.d.b.c(), String.valueOf(objValueOf)).withTag(str5, String.valueOf(z5)));
                            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                            MolocoLogger.info$default(molocoLogger2, m.f9029a, "Init attempt(#" + i4 + ") failed with error: " + objValueOf, null, false, 12, null);
                            if (!m.a((x.a<Init.SDKInitResponse, j>) aVar3)) {
                                if (aVar3.a() instanceof j.b) {
                                    MolocoLogger.error$default(molocoLogger2, m.f9029a, "Init response is non-retryable server failure: " + ((j.b) aVar3.a()).a() + ", clearing cache", null, false, 12, null);
                                    g gVar3 = lVar3.b;
                                    com.moloco.sdk.internal.services.init.a aVar4 = new com.moloco.sdk.internal.services.init.a(str4);
                                    cVar.f9027a = objectRef3;
                                    cVar.b = null;
                                    cVar.c = null;
                                    cVar.d = null;
                                    cVar.e = null;
                                    cVar.f = null;
                                    cVar.m = 4;
                                } else {
                                    MolocoLogger.error$default(molocoLogger2, m.f9029a, "Init response is non-retryable server or client failure: " + aVar3.a(), null, false, 12, null);
                                }
                                objectRef2 = objectRef3;
                                t = objectRef2.element;
                                if (t == 0) {
                                    return (x) t;
                                }
                                Intrinsics.throwUninitializedPropertyAccessException(str3);
                                return null;
                            }
                            cVar.f9027a = lVar3;
                            cVar.b = str4;
                            cVar.c = mediationInfo3;
                            cVar.d = metricsRecorder4;
                            cVar.e = objectRef3;
                            cVar.f = null;
                            cVar.g = z5;
                            cVar.h = i5;
                            cVar.i = i6;
                            cVar.m = 5;
                            str8 = str5;
                            if (DelayKt.delay(1000L, cVar) != coroutine_suspended) {
                                i10 = i6;
                                z2 = z5;
                                cVar2 = cVar;
                                mediationInfo2 = mediationInfo3;
                                objectRef = objectRef3;
                                i2 = i5;
                                int i122 = i10 + 1;
                                str5 = str8;
                                str2 = str4;
                                metricsRecorder2 = metricsRecorder4;
                                str6 = str3;
                                lVar2 = lVar3;
                                i = i122;
                                if (i < i2) {
                                    String str9 = str6;
                                    MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
                                    StringBuilder sb = new StringBuilder("Moloco SDK Init failed after all retries: ");
                                    T t6 = objectRef.element;
                                    if (t6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str9);
                                        xVar4 = null;
                                    } else {
                                        xVar4 = (x) t6;
                                    }
                                    MolocoLogger.info$default(molocoLogger3, m.f9029a, sb.append(xVar4).toString(), null, false, 12, null);
                                    T t7 = objectRef.element;
                                    if (t7 != 0) {
                                        return (x) t7;
                                    }
                                    Intrinsics.throwUninitializedPropertyAccessException(str9);
                                    return null;
                                }
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return coroutine_suspended;
                }
            }
        }
    }
}
