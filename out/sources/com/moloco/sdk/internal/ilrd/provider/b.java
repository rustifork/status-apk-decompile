package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import com.moloco.sdk.IlrdRequest;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.ilrd.g;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class b implements c {
    public static final a h = new a(null);
    public static final int i = 8;
    public static final String j = "IronsourceIlrd";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8705a;
    public final CoroutineScope b;
    public final com.moloco.sdk.internal.ilrd.model.a c;
    public final Lazy d;
    public final Lazy e;
    public final MutableStateFlow<g> f;
    public final MutableSharedFlow<c.a.C1503a> g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.b$b, reason: collision with other inner class name */
    public static final class C1506b implements LevelPlayImpressionDataListener {

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.b$b$a */
        @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.provider.IronsourceIlrd$createCallback$1$onImpressionSuccess$1", f = "IronsourceIlrd.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8707a;
            public final /* synthetic */ b b;
            public final /* synthetic */ c.a.C1503a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, c.a.C1503a c1503a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = bVar;
                this.c = c1503a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f8707a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow mutableSharedFlow = this.b.g;
                    c.a.C1503a c1503a = this.c;
                    this.f8707a = 1;
                    if (mutableSharedFlow.emit(c1503a, this) == coroutine_suspended) {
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

        public C1506b() {
        }

        public void onImpressionSuccess(LevelPlayImpressionData impressionData) {
            Intrinsics.checkNotNullParameter(impressionData, "impressionData");
            if (CoroutineScopeKt.isActive(b.this.b)) {
                BuildersKt__Builders_commonKt.launch$default(b.this.b, null, null, new a(b.this, b.this.a(impressionData), null), 3, null);
            }
        }
    }

    public b(Context context, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f8705a = context;
        this.b = scope;
        this.c = com.moloco.sdk.internal.ilrd.model.a.b;
        this.d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.internal.ilrd.provider.b$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.d(this.f$0);
            }
        });
        this.e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.internal.ilrd.provider.b$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.c(this.f$0);
            }
        });
        this.f = StateFlowKt.MutableStateFlow(g.c.b);
        this.g = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static final SharedFlow c(b bVar) {
        return FlowKt.asSharedFlow(bVar.g);
    }

    public static final StateFlow d(b bVar) {
        return FlowKt.asStateFlow(bVar.f);
    }

    private final Object e() {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class.forName("com.unity3d.mediation.LevelPlay");
            Class.forName("com.unity3d.mediation.impression.LevelPlayImpressionData");
            LevelPlay.addImpressionDataListener(d());
            objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (thM15027exceptionOrNullimpl == null) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m15024constructorimpl(Unit.INSTANCE);
        }
        Result.Companion companion4 = Result.INSTANCE;
        return Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    public StateFlow<g> getState() {
        return (StateFlow) this.d.getValue();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    public synchronized Object b() {
        Object objE;
        objE = e();
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objE);
        if (thM15027exceptionOrNullimpl != null) {
            this.f.setValue(new g.a(thM15027exceptionOrNullimpl.toString()));
        }
        if (Result.m15031isSuccessimpl(objE)) {
            this.f.setValue(g.b.b);
        }
        return objE;
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    public SharedFlow<c.a.C1503a> c() {
        return (SharedFlow) this.e.getValue();
    }

    public final C1506b d() {
        return new C1506b();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    public com.moloco.sdk.internal.ilrd.model.a a() {
        return this.c;
    }

    public final c.a.C1503a a(LevelPlayImpressionData levelPlayImpressionData) {
        IlrdRequest.LevelPlayImpression.Builder builderNewBuilder = IlrdRequest.LevelPlayImpression.newBuilder();
        try {
            Result.Companion companion = Result.INSTANCE;
            String auctionId = levelPlayImpressionData.getAuctionId();
            Result.m15024constructorimpl(auctionId != null ? builderNewBuilder.setAuctionId(auctionId) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            String adFormat = levelPlayImpressionData.getAdFormat();
            Result.m15024constructorimpl(adFormat != null ? builderNewBuilder.setAdFormat(adFormat) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            String adNetwork = levelPlayImpressionData.getAdNetwork();
            Result.m15024constructorimpl(adNetwork != null ? builderNewBuilder.setNetworkName(adNetwork) : null);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.INSTANCE;
            String instanceName = levelPlayImpressionData.getInstanceName();
            Result.m15024constructorimpl(instanceName != null ? builderNewBuilder.setInstanceName(instanceName) : null);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            Result.Companion companion9 = Result.INSTANCE;
            String instanceId = levelPlayImpressionData.getInstanceId();
            Result.m15024constructorimpl(instanceId != null ? builderNewBuilder.setInstanceId(instanceId) : null);
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th5));
        }
        try {
            Result.Companion companion11 = Result.INSTANCE;
            String country = levelPlayImpressionData.getCountry();
            Result.m15024constructorimpl(country != null ? builderNewBuilder.setCountryCode(country) : null);
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            Result.Companion companion13 = Result.INSTANCE;
            String placement = levelPlayImpressionData.getPlacement();
            Result.m15024constructorimpl(placement != null ? builderNewBuilder.setPlacement(placement) : null);
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th7));
        }
        try {
            Result.Companion companion15 = Result.INSTANCE;
            Double revenue = levelPlayImpressionData.getRevenue();
            Result.m15024constructorimpl(revenue != null ? builderNewBuilder.setRevenue(revenue.doubleValue()) : null);
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th8));
        }
        try {
            Result.Companion companion17 = Result.INSTANCE;
            String precision = levelPlayImpressionData.getPrecision();
            Result.m15024constructorimpl(precision != null ? builderNewBuilder.setPrecision(precision) : null);
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th9));
        }
        try {
            Result.Companion companion19 = Result.INSTANCE;
            String ab = levelPlayImpressionData.getAb();
            Result.m15024constructorimpl(ab != null ? builderNewBuilder.setAb(ab) : null);
        } catch (Throwable th10) {
            Result.Companion companion20 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th10));
        }
        try {
            Result.Companion companion21 = Result.INSTANCE;
            String segmentName = levelPlayImpressionData.getSegmentName();
            Result.m15024constructorimpl(segmentName != null ? builderNewBuilder.setSegmentName(segmentName) : null);
        } catch (Throwable th11) {
            Result.Companion companion22 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th11));
        }
        try {
            Result.Companion companion23 = Result.INSTANCE;
            String encryptedCPM = levelPlayImpressionData.getEncryptedCPM();
            Result.m15024constructorimpl(encryptedCPM != null ? builderNewBuilder.setEncryptedCpm(encryptedCPM) : null);
        } catch (Throwable th12) {
            Result.Companion companion24 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th12));
        }
        try {
            Result.Companion companion25 = Result.INSTANCE;
            String creativeId = levelPlayImpressionData.getCreativeId();
            Result.m15024constructorimpl(creativeId != null ? builderNewBuilder.setCreativeId(creativeId) : null);
        } catch (Throwable th13) {
            Result.Companion companion26 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th13));
        }
        IlrdRequest.LevelPlayImpression levelPlayImpressionBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(levelPlayImpressionBuild, "build(...)");
        return new c.a.C1503a(levelPlayImpressionBuild);
    }
}
