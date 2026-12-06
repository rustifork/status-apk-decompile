package io.bidmachine;

import io.bidmachine.internal.C6207b;
import io.bidmachine.internal.InterfaceC6214i;
import io.bidmachine.models.AdObject;
import io.bidmachine.models.AdObjectParams;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.taskmanager.SuspendCancellableTask;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import io.bidmachine.utils.log.UtilsLoggerInstance;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 #2\u00020\u0001:\u0003$#%B]\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsCollector;", "", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "ioDispatcher", "", "Lio/bidmachine/TrackEventType;", "adResponseCacheEnabledEvents", "adaptiveResourcesCacheEnabledEvents", "Lio/bidmachine/internal/i;", "Lio/bidmachine/AdResponse;", "adResponseCacheParamsAdapter", "Lio/bidmachine/unified/UnifiedMediationParams;", "adaptiveResourcesCacheParamsAdapter", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Ljava/util/List;Ljava/util/List;Lio/bidmachine/internal/i;Lio/bidmachine/internal/i;)V", "trackEventType", "adResponse", "Lio/bidmachine/AdResponseCacheParamsCollector$Callback;", com.sun.jna.Callback.METHOD_NAME, "", "collect", "(Lio/bidmachine/TrackEventType;Lio/bidmachine/AdResponse;Lio/bidmachine/AdResponseCacheParamsCollector$Callback;)V", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/util/List;", "Lio/bidmachine/internal/i;", "Lio/bidmachine/util/taskmanager/TaskManager;", "taskManager$delegate", "Lkotlin/Lazy;", "getTaskManager", "()Lio/bidmachine/util/taskmanager/TaskManager;", "taskManager", "Lio/bidmachine/utils/log/UtilsLoggerInstance;", "logger", "Lio/bidmachine/utils/log/UtilsLoggerInstance;", "Companion", "Callback", "a", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdResponseCacheParamsCollector {
    public static final List<TrackEventType> DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS;
    public static final List<TrackEventType> DEFAULT_AD_RESPONSE_CACHE_EVENTS;
    private static final String TAG = "AdResponseCacheParamsCollector";
    private final List<TrackEventType> adResponseCacheEnabledEvents;
    private final InterfaceC6214i adResponseCacheParamsAdapter;
    private final List<TrackEventType> adaptiveResourcesCacheEnabledEvents;
    private final InterfaceC6214i adaptiveResourcesCacheParamsAdapter;
    private final CoroutineDispatcher ioDispatcher;
    private final UtilsLoggerInstance logger;
    private final CoroutineDispatcher mainDispatcher;

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    private final Lazy taskManager;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsCollector$Callback;", "", "onCollected", "", "cacheParams", "", "", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Callback {
        void onCollected(Map<String, ? extends Object> cacheParams);
    }

    private final class a extends SuspendCancellableTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TrackEventType f9931a;
        private final AdResponse b;
        private final Callback c;
        final /* synthetic */ AdResponseCacheParamsCollector d;

        /* JADX INFO: renamed from: io.bidmachine.AdResponseCacheParamsCollector$a$a, reason: collision with other inner class name */
        static final class C1734a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f9932a;
            Object b;
            Object c;
            Object d;
            Object e;
            /* synthetic */ Object f;
            int h;

            C1734a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f = obj;
                this.h |= Integer.MIN_VALUE;
                return a.this.runTask(null, this);
            }
        }

        static final class b extends Lambda implements Function0 {
            final /* synthetic */ Map b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Map map) {
                super(0);
                this.b = map;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return a.this.f9931a.getActionValue() + ". Collected cache params: " + UtilsKt.toJsonObject(this.b);
            }
        }

        static final class c extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9934a;
            final /* synthetic */ Map c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Map map, Continuation continuation) {
                super(2, continuation);
                this.c = map;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return a.this.new c(this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9934a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a.this.c.onCollected(this.c);
                return Unit.INSTANCE;
            }
        }

        public a(AdResponseCacheParamsCollector adResponseCacheParamsCollector, TrackEventType trackEventType, AdResponse adResponse, Callback callback) {
            Intrinsics.checkNotNullParameter(trackEventType, "trackEventType");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.d = adResponseCacheParamsCollector;
            this.f9931a = trackEventType;
            this.b = adResponse;
            this.c = callback;
        }

        /* JADX WARN: Code restructure failed: missing block: B:58:0x0121, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r10) == r0) goto L59;
         */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00f2 A[PHI: r4 r6
          0x00f2: PHI (r4v12 io.bidmachine.AdResponseCacheParamsCollector$a) = (r4v6 io.bidmachine.AdResponseCacheParamsCollector$a), (r4v13 io.bidmachine.AdResponseCacheParamsCollector$a) binds: [B:38:0x00b5, B:56:0x00f1] A[DONT_GENERATE, DONT_INLINE]
          0x00f2: PHI (r6v11 java.util.Map) = (r6v7 java.util.Map), (r6v13 java.util.Map) binds: [B:38:0x00b5, B:56:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // io.bidmachine.util.taskmanager.SuspendCancellableTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object runTask(CoroutineContext coroutineContext, Continuation continuation) {
            C1734a c1734a;
            AdResponseCacheParamsCollector adResponseCacheParamsCollector;
            Map mapCreateMapBuilder;
            a aVar;
            Map map;
            Map map2;
            AdResponse adResponse;
            Map map3;
            a aVar2;
            Map map4;
            Map map5;
            AdObject adObject;
            AdObjectParams params;
            UnifiedMediationParams mediationParams;
            if (continuation instanceof C1734a) {
                c1734a = (C1734a) continuation;
                int i = c1734a.h;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c1734a.h = i - Integer.MIN_VALUE;
                } else {
                    c1734a = new C1734a(continuation);
                }
            }
            Object cacheParams = c1734a.f;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c1734a.h;
            if (i2 == 0) {
                ResultKt.throwOnFailure(cacheParams);
                adResponseCacheParamsCollector = this.d;
                mapCreateMapBuilder = MapsKt.createMapBuilder();
                if (!adResponseCacheParamsCollector.adResponseCacheEnabledEvents.contains(this.f9931a)) {
                    aVar2 = this;
                    map2 = mapCreateMapBuilder;
                    if (adResponseCacheParamsCollector.adaptiveResourcesCacheEnabledEvents.contains(aVar2.f9931a)) {
                    }
                    return coroutine_suspended;
                }
                try {
                    adResponse = this.b;
                } catch (Throwable unused) {
                    aVar = this;
                    map = mapCreateMapBuilder;
                    map2 = map;
                }
                if (adResponse != null) {
                    InterfaceC6214i interfaceC6214i = adResponseCacheParamsCollector.adResponseCacheParamsAdapter;
                    c1734a.f9932a = this;
                    c1734a.b = adResponseCacheParamsCollector;
                    c1734a.c = mapCreateMapBuilder;
                    c1734a.d = mapCreateMapBuilder;
                    c1734a.e = mapCreateMapBuilder;
                    c1734a.h = 1;
                    cacheParams = interfaceC6214i.getCacheParams(adResponse, c1734a);
                    if (cacheParams != coroutine_suspended) {
                        aVar = this;
                        map = mapCreateMapBuilder;
                        map2 = map;
                    }
                    return coroutine_suspended;
                }
                aVar = this;
                map = mapCreateMapBuilder;
                map2 = map;
                map3 = null;
                UtilsKt.putAllIfNotEmpty(mapCreateMapBuilder, map3);
                Unit unit = Unit.INSTANCE;
                mapCreateMapBuilder = map;
                aVar2 = aVar;
                if (adResponseCacheParamsCollector.adaptiveResourcesCacheEnabledEvents.contains(aVar2.f9931a)) {
                    try {
                        AdResponse adResponse2 = aVar2.b;
                        if (adResponse2 == null || (adObject = adResponse2.getAdObject()) == null || (params = adObject.getParams()) == null || (mediationParams = params.getMediationParams()) == null) {
                            map5 = null;
                            map4 = map2;
                            UtilsKt.putAllIfNotEmpty(mapCreateMapBuilder, map5);
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            InterfaceC6214i interfaceC6214i2 = adResponseCacheParamsCollector.adaptiveResourcesCacheParamsAdapter;
                            c1734a.f9932a = aVar2;
                            c1734a.b = map2;
                            c1734a.c = mapCreateMapBuilder;
                            c1734a.d = null;
                            c1734a.e = null;
                            c1734a.h = 2;
                            cacheParams = interfaceC6214i2.getCacheParams(mediationParams, c1734a);
                            if (cacheParams != coroutine_suspended) {
                                map4 = map2;
                                map5 = (Map) cacheParams;
                                UtilsKt.putAllIfNotEmpty(mapCreateMapBuilder, map5);
                                Unit unit22 = Unit.INSTANCE;
                            }
                        }
                    } catch (Throwable unused2) {
                        map4 = map2;
                    }
                    map2 = map4;
                    Map mapBuild = MapsKt.build(map2);
                    aVar2.d.logger.d(AdResponseCacheParamsCollector.TAG, aVar2.new b(mapBuild));
                    CoroutineDispatcher coroutineDispatcher = aVar2.d.mainDispatcher;
                    c cVar = aVar2.new c(mapBuild, null);
                    c1734a.f9932a = null;
                    c1734a.b = null;
                    c1734a.c = null;
                    c1734a.d = null;
                    c1734a.e = null;
                    c1734a.h = 3;
                } else {
                    Map mapBuild2 = MapsKt.build(map2);
                    aVar2.d.logger.d(AdResponseCacheParamsCollector.TAG, aVar2.new b(mapBuild2));
                    CoroutineDispatcher coroutineDispatcher2 = aVar2.d.mainDispatcher;
                    c cVar2 = aVar2.new c(mapBuild2, null);
                    c1734a.f9932a = null;
                    c1734a.b = null;
                    c1734a.c = null;
                    c1734a.d = null;
                    c1734a.e = null;
                    c1734a.h = 3;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                mapCreateMapBuilder = (Map) c1734a.e;
                map = (Map) c1734a.d;
                map2 = (Map) c1734a.c;
                adResponseCacheParamsCollector = (AdResponseCacheParamsCollector) c1734a.b;
                aVar = (a) c1734a.f9932a;
                try {
                    ResultKt.throwOnFailure(cacheParams);
                } catch (Throwable unused3) {
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(cacheParams);
                    return Unit.INSTANCE;
                }
                mapCreateMapBuilder = (Map) c1734a.c;
                map4 = (Map) c1734a.b;
                aVar2 = (a) c1734a.f9932a;
                try {
                    ResultKt.throwOnFailure(cacheParams);
                    map5 = (Map) cacheParams;
                    UtilsKt.putAllIfNotEmpty(mapCreateMapBuilder, map5);
                    Unit unit222 = Unit.INSTANCE;
                } catch (Throwable unused4) {
                }
                map2 = map4;
                Map mapBuild22 = MapsKt.build(map2);
                aVar2.d.logger.d(AdResponseCacheParamsCollector.TAG, aVar2.new b(mapBuild22));
                CoroutineDispatcher coroutineDispatcher22 = aVar2.d.mainDispatcher;
                c cVar22 = aVar2.new c(mapBuild22, null);
                c1734a.f9932a = null;
                c1734a.b = null;
                c1734a.c = null;
                c1734a.d = null;
                c1734a.e = null;
                c1734a.h = 3;
            }
            map3 = (Map) cacheParams;
            UtilsKt.putAllIfNotEmpty(mapCreateMapBuilder, map3);
            Unit unit3 = Unit.INSTANCE;
            mapCreateMapBuilder = map;
            aVar2 = aVar;
            if (adResponseCacheParamsCollector.adaptiveResourcesCacheEnabledEvents.contains(aVar2.f9931a)) {
            }
            return coroutine_suspended;
        }
    }

    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineTaskManager invoke() {
            return new CoroutineTaskManager(AdResponseCacheParamsCollector.this.ioDispatcher);
        }
    }

    static {
        TrackEventType trackEventType = TrackEventType.AuctionRequest;
        TrackEventType trackEventType2 = TrackEventType.AuctionRequestExpired;
        TrackEventType trackEventType3 = TrackEventType.Click;
        TrackEventType trackEventType4 = TrackEventType.Close;
        TrackEventType trackEventType5 = TrackEventType.Destroy;
        TrackEventType trackEventType6 = TrackEventType.Expired;
        TrackEventType trackEventType7 = TrackEventType.FillAd;
        TrackEventType trackEventType8 = TrackEventType.Show;
        DEFAULT_AD_RESPONSE_CACHE_EVENTS = CollectionsKt.listOf((Object[]) new TrackEventType[]{trackEventType, trackEventType2, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, TrackEventType.ImpressionOpportunity, trackEventType8});
        DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS = CollectionsKt.listOf((Object[]) new TrackEventType[]{trackEventType, trackEventType2, TrackEventType.BrokenCreativeDetector, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, TrackEventType.Load, trackEventType8});
    }

    public AdResponseCacheParamsCollector() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final TaskManager getTaskManager() {
        return (TaskManager) this.taskManager.getValue();
    }

    public final void collect(TrackEventType trackEventType, AdResponse adResponse, Callback callback) throws Throwable {
        Intrinsics.checkNotNullParameter(trackEventType, "trackEventType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getTaskManager().execute(new a(this, trackEventType, adResponse, callback));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher) {
        this(mainDispatcher, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher) {
        this(mainDispatcher, ioDispatcher, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher, List<? extends TrackEventType> adResponseCacheEnabledEvents) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher, List<? extends TrackEventType> adResponseCacheEnabledEvents, List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, adaptiveResourcesCacheEnabledEvents, null, null, 48, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher, List<? extends TrackEventType> adResponseCacheEnabledEvents, List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents, InterfaceC6214i adResponseCacheParamsAdapter) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, adaptiveResourcesCacheEnabledEvents, adResponseCacheParamsAdapter, null, 32, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adResponseCacheParamsAdapter, "adResponseCacheParamsAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdResponseCacheParamsCollector(CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher, List<? extends TrackEventType> adResponseCacheEnabledEvents, List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents, InterfaceC6214i adResponseCacheParamsAdapter, InterfaceC6214i adaptiveResourcesCacheParamsAdapter) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adResponseCacheParamsAdapter, "adResponseCacheParamsAdapter");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheParamsAdapter, "adaptiveResourcesCacheParamsAdapter");
        this.mainDispatcher = mainDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.adResponseCacheEnabledEvents = adResponseCacheEnabledEvents;
        this.adaptiveResourcesCacheEnabledEvents = adaptiveResourcesCacheEnabledEvents;
        this.adResponseCacheParamsAdapter = adResponseCacheParamsAdapter;
        this.adaptiveResourcesCacheParamsAdapter = adaptiveResourcesCacheParamsAdapter;
        this.taskManager = LazyKt.lazy(new b());
        this.logger = new UtilsLoggerInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AdResponseCacheParamsCollector(CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, List list, List list2, InterfaceC6214i interfaceC6214i, InterfaceC6214i interfaceC6214i2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        coroutineDispatcher = (i & 1) != 0 ? SdkDispatchers.INSTANCE.getDefault().getMain() : coroutineDispatcher;
        coroutineDispatcher2 = (i & 2) != 0 ? SdkDispatchers.INSTANCE.getDefault().getIo() : coroutineDispatcher2;
        list = (i & 4) != 0 ? DEFAULT_AD_RESPONSE_CACHE_EVENTS : list;
        list2 = (i & 8) != 0 ? DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS : list2;
        if ((i & 16) != 0) {
            C6199c c6199cA = C6199c.a();
            Intrinsics.checkNotNullExpressionValue(c6199cA, "get()");
            interfaceC6214i = new AdResponseCacheParamsAdapter(c6199cA);
        }
        this(coroutineDispatcher, coroutineDispatcher2, list, list2, interfaceC6214i, (i & 32) != 0 ? new C6207b(null, Rendering.getMediaFileCacheManagerProvider(), 1, 0 == true ? 1 : 0) : interfaceC6214i2);
    }
}
