package io.bidmachine.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mixpanel.android.mpmetrics.MPDbAdapter;
import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParams;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.BackgroundSource;
import io.bidmachine.rendering.model.Image;
import io.bidmachine.rendering.model.ImageBackgroundSource;
import io.bidmachine.rendering.model.Resource;
import io.bidmachine.rendering.model.ResourceSource;
import io.bidmachine.rendering.model.UrlResourceSource;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.cache.MediaFileMetadata;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: io.bidmachine.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6207b implements InterfaceC6214i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f10791a;
    private final Function0 b;
    private final Lazy c;

    /* JADX INFO: renamed from: io.bidmachine.internal.b$a */
    static final class a extends Lambda implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(C6207b.this.f10791a));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$b, reason: collision with other inner class name */
    static final class C1801b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10793a;
        Object b;
        Object c;
        Object d;
        Object e;
        int f;
        /* synthetic */ Object g;
        int i;

        C1801b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return C6207b.this.a((List) null, 0, (MediaFileCacheManager) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$c */
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f10794a;
        int c;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f10794a = obj;
            this.c |= Integer.MIN_VALUE;
            return C6207b.this.getCacheParams((UnifiedMediationParams) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$d */
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f10795a;
        int c;

        d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f10795a = obj;
            this.c |= Integer.MIN_VALUE;
            return C6207b.this.a((AdParams) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$e */
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10796a;
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        /* synthetic */ Object g;
        int i;

        e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return C6207b.this.a((AdParams) null, (MediaFileCacheManager) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$f */
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10797a;
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        /* synthetic */ Object g;
        int i;

        f(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return C6207b.this.a((AdPhaseParams) null, (MediaFileCacheManager) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$g */
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f10798a;
        int c;

        g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f10798a = obj;
            this.c |= Integer.MIN_VALUE;
            return C6207b.this.a((AdElementParams) null, (MediaFileCacheManager) null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$h */
    static final class h extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10799a;
        final /* synthetic */ MediaFileCacheManager b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(MediaFileCacheManager mediaFileCacheManager, String str, Continuation continuation) {
            super(2, continuation);
            this.b = mediaFileCacheManager;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new h(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10799a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManager = this.b;
            String str = this.c;
            this.f10799a = 1;
            Object mediaFileMetadata = mediaFileCacheManager.getMediaFileMetadata(str, this);
            return mediaFileMetadata == coroutine_suspended ? coroutine_suspended : mediaFileMetadata;
        }
    }

    public C6207b(CoroutineDispatcher ioDispatcher, Function0 function0) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f10791a = ioDispatcher;
        this.b = function0;
        this.c = LazyKt.lazy(new a());
    }

    public /* synthetic */ C6207b(CoroutineDispatcher coroutineDispatcher, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SdkDispatchers.INSTANCE.getDefault().getIo() : coroutineDispatcher, function0);
    }

    private final CoroutineScope a() {
        return (CoroutineScope) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.internal.InterfaceC6214i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getCacheParams(UnifiedMediationParams unifiedMediationParams, Continuation continuation) {
        c cVar;
        AdParams adParams;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.f10794a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Object objectOrNull = unifiedMediationParams.getObjectOrNull(UnifiedMediationParams.KEY_RENDERING_CONFIGURATION);
                if (objectOrNull != null) {
                    if (((objectOrNull instanceof Rendering ? objectOrNull : null) != null ? (Rendering) objectOrNull : null) != null && (adParams = new AdaptiveRenderingParams(unifiedMediationParams).getAdParams()) != null) {
                        cVar.c = 1;
                        objA = a(adParams, cVar);
                        if (objA == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return MapsKt.emptyMap();
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            Map map = (Map) objA;
            if (map != null) {
                return map;
            }
            return MapsKt.emptyMap();
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdParams adParams, Continuation continuation) {
        d dVar;
        List list;
        MediaFileCacheManager mediaFileCacheManager;
        Map mapCreateMapBuilder;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.c = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objA = dVar.f10795a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            Function0 function0 = this.b;
            if (function0 != null && (mediaFileCacheManager = (MediaFileCacheManager) function0.invoke()) != null) {
                dVar.c = 1;
                objA = a(adParams, mediaFileCacheManager, dVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list = null;
                mapCreateMapBuilder = MapsKt.createMapBuilder();
                if (list != null && !list.isEmpty()) {
                    mapCreateMapBuilder.put("adaptive_resources_cache", list);
                }
                return MapsKt.build(mapCreateMapBuilder);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        list = (List) objA;
        mapCreateMapBuilder = MapsKt.createMapBuilder();
        if (list != null) {
            mapCreateMapBuilder.put("adaptive_resources_cache", list);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d7, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d7 -> B:30:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdParams adParams, MediaFileCacheManager mediaFileCacheManager, Continuation continuation) {
        e eVar;
        List listCreateListBuilder;
        C6207b c6207b;
        List list;
        AdParams adParams2;
        MediaFileCacheManager mediaFileCacheManager2;
        List list2;
        List list3;
        List list4;
        Collection arrayList;
        MediaFileCacheManager mediaFileCacheManager3;
        Iterator it;
        List list5;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.i = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objA = eVar.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.i;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            listCreateListBuilder = CollectionsKt.createListBuilder();
            AdPhaseParams placeholderParams = adParams.getPlaceholderParams();
            if (placeholderParams != null) {
                eVar.f10796a = this;
                eVar.b = adParams;
                eVar.c = mediaFileCacheManager;
                eVar.d = listCreateListBuilder;
                eVar.e = listCreateListBuilder;
                eVar.f = listCreateListBuilder;
                eVar.i = 1;
                Object objA2 = a(placeholderParams, mediaFileCacheManager, eVar);
                if (objA2 != coroutine_suspended) {
                    c6207b = this;
                    adParams2 = adParams;
                    mediaFileCacheManager2 = mediaFileCacheManager;
                    list2 = listCreateListBuilder;
                    list3 = list2;
                    objA = objA2;
                    list = list3;
                }
                return coroutine_suspended;
            }
            c6207b = this;
            list = listCreateListBuilder;
            Queue<AdPhaseParams> adPhaseParamsQueue = adParams.getAdPhaseParamsQueue();
            list4 = list;
            arrayList = new ArrayList();
            mediaFileCacheManager3 = mediaFileCacheManager;
            it = adPhaseParamsQueue.iterator();
            list5 = listCreateListBuilder;
            if (it.hasNext()) {
            }
        } else if (i2 == 1) {
            list2 = (List) eVar.f;
            list3 = (List) eVar.e;
            list = (List) eVar.d;
            mediaFileCacheManager2 = (MediaFileCacheManager) eVar.c;
            adParams2 = (AdParams) eVar.b;
            c6207b = (C6207b) eVar.f10796a;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list5 = (List) eVar.f;
            it = (Iterator) eVar.e;
            arrayList = (Collection) eVar.d;
            list4 = (List) eVar.c;
            mediaFileCacheManager3 = (MediaFileCacheManager) eVar.b;
            c6207b = (C6207b) eVar.f10796a;
            ResultKt.throwOnFailure(objA);
            CollectionsKt.addAll(arrayList, (List) objA);
            if (it.hasNext()) {
                AdPhaseParams it2 = (AdPhaseParams) it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                eVar.f10796a = c6207b;
                eVar.b = mediaFileCacheManager3;
                eVar.c = list4;
                eVar.d = arrayList;
                eVar.e = it;
                eVar.f = list5;
                eVar.i = 2;
                objA = c6207b.a(it2, mediaFileCacheManager3, eVar);
            } else {
                list5.addAll((List) arrayList);
                return CollectionsKt.build(list4);
            }
        }
        Boxing.boxBoolean(list2.addAll((Collection) objA));
        listCreateListBuilder = list3;
        mediaFileCacheManager = mediaFileCacheManager2;
        adParams = adParams2;
        Queue<AdPhaseParams> adPhaseParamsQueue2 = adParams.getAdPhaseParamsQueue();
        list4 = list;
        arrayList = new ArrayList();
        mediaFileCacheManager3 = mediaFileCacheManager;
        it = adPhaseParamsQueue2.iterator();
        list5 = listCreateListBuilder;
        if (it.hasNext()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdPhaseParams adPhaseParams, MediaFileCacheManager mediaFileCacheManager, Continuation continuation) {
        f fVar;
        List listCreateListBuilder;
        C6207b c6207b;
        MediaFileCacheManager mediaFileCacheManager2;
        List list;
        Object obj;
        List list2;
        List list3;
        List list4;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.i = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object objA = fVar.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.i;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            listCreateListBuilder = CollectionsKt.createListBuilder();
            List<AdElementParams> adsList = adPhaseParams.getAdsList();
            int sequence = adPhaseParams.getSequence();
            fVar.f10797a = this;
            fVar.b = adPhaseParams;
            fVar.c = mediaFileCacheManager;
            fVar.d = listCreateListBuilder;
            fVar.e = listCreateListBuilder;
            fVar.f = listCreateListBuilder;
            fVar.i = 1;
            Object objA2 = a(adsList, sequence, mediaFileCacheManager, fVar);
            if (objA2 != coroutine_suspended) {
                c6207b = this;
                mediaFileCacheManager2 = mediaFileCacheManager;
                list = listCreateListBuilder;
                obj = objA2;
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) fVar.b;
            list4 = (List) fVar.f10797a;
            ResultKt.throwOnFailure(objA);
            list3.addAll((Collection) objA);
            return CollectionsKt.build(list4);
        }
        List list5 = (List) fVar.f;
        list = (List) fVar.e;
        list2 = (List) fVar.d;
        mediaFileCacheManager2 = (MediaFileCacheManager) fVar.c;
        AdPhaseParams adPhaseParams2 = (AdPhaseParams) fVar.b;
        c6207b = (C6207b) fVar.f10797a;
        ResultKt.throwOnFailure(objA);
        listCreateListBuilder = list5;
        adPhaseParams = adPhaseParams2;
        obj = objA;
        listCreateListBuilder.addAll((Collection) obj);
        List<AdElementParams> controlsList = adPhaseParams.getControlsList();
        int sequence2 = adPhaseParams.getSequence();
        fVar.f10797a = list2;
        fVar.b = list;
        fVar.c = null;
        fVar.d = null;
        fVar.e = null;
        fVar.f = null;
        fVar.i = 2;
        objA = c6207b.a(controlsList, sequence2, mediaFileCacheManager2, fVar);
        if (objA != coroutine_suspended) {
            list3 = list;
            list4 = list2;
            list3.addAll((Collection) objA);
            return CollectionsKt.build(list4);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa A[LOOP:0: B:22:0x00a4->B:24:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008a -> B:21:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, int i, MediaFileCacheManager mediaFileCacheManager, Continuation continuation) {
        C1801b c1801b;
        C6207b c6207b;
        Collection arrayList;
        C6207b c6207b2;
        Iterator it;
        int i2;
        C1801b c1801b2;
        MediaFileCacheManager mediaFileCacheManager2;
        if (continuation instanceof C1801b) {
            c1801b = (C1801b) continuation;
            int i3 = c1801b.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1801b.i = i3 - Integer.MIN_VALUE;
                c6207b = this;
            } else {
                c6207b = this;
                c1801b = c6207b.new C1801b(continuation);
            }
        }
        Object obj = c1801b.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c1801b.i;
        int i5 = 1;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            c6207b2 = c6207b;
            it = list.iterator();
            i2 = i;
            c1801b2 = c1801b;
            mediaFileCacheManager2 = mediaFileCacheManager;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = c1801b.f;
            AdElementParams adElementParams = (AdElementParams) c1801b.e;
            Iterator it2 = (Iterator) c1801b.d;
            Collection collection = (Collection) c1801b.c;
            MediaFileCacheManager mediaFileCacheManager3 = (MediaFileCacheManager) c1801b.b;
            c6207b2 = (C6207b) c1801b.f10793a;
            ResultKt.throwOnFailure(obj);
            C1801b c1801b3 = c1801b;
            mediaFileCacheManager2 = mediaFileCacheManager3;
            Collection collection2 = collection;
            Iterator it3 = it2;
            AdElementParams adElementParams2 = adElementParams;
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it4 = iterable.iterator();
            while (it4.hasNext()) {
                MediaFileMetadata mediaFileMetadata = (MediaFileMetadata) it4.next();
                Pair pair = TuplesKt.to("view", adElementParams2.getName());
                Pair pair2 = TuplesKt.to(TypedValues.CycleType.S_WAVE_PHASE, Boxing.boxInt(i6));
                int i7 = i5;
                Pair pair3 = TuplesKt.to(ContentDisposition.Parameters.Size, Boxing.boxLong(mediaFileMetadata.getSizeBytes()));
                Iterator it5 = it4;
                Pair pair4 = TuplesKt.to("mime", mediaFileMetadata.getMimeType());
                Pair pair5 = TuplesKt.to("asset_usage_frequency", Boxing.boxLong(mediaFileMetadata.getUsageFrequency()));
                Pair pair6 = TuplesKt.to(MPDbAdapter.KEY_CREATED_AT, Boxing.boxLong(mediaFileMetadata.getCreatedAt().getTime()));
                Pair pair7 = TuplesKt.to("last_used_at", Boxing.boxLong(mediaFileMetadata.getLastUsedTime().getTime()));
                Pair pair8 = TuplesKt.to("ping", Boxing.boxLong(Duration.m16402getInWholeMillisecondsimpl(mediaFileMetadata.m14746getPingTimeUwyO8pc())));
                Pair pair9 = TuplesKt.to("download_time", Boxing.boxLong(Duration.m16402getInWholeMillisecondsimpl(mediaFileMetadata.m14745getDownloadTimeUwyO8pc())));
                Pair[] pairArr = new Pair[7];
                pairArr[0] = pair3;
                pairArr[i7] = pair4;
                pairArr[2] = pair5;
                pairArr[3] = pair6;
                pairArr[4] = pair7;
                pairArr[5] = pair8;
                pairArr[6] = pair9;
                Pair pair10 = TuplesKt.to("cache", MapsKt.mapOf(pairArr));
                Pair[] pairArr2 = new Pair[3];
                pairArr2[0] = pair;
                pairArr2[i7] = pair2;
                pairArr2[2] = pair10;
                arrayList2.add(MapsKt.mapOf(pairArr2));
                it4 = it5;
                i5 = i7;
            }
            CollectionsKt.addAll(collection2, arrayList2);
            i2 = i6;
            c1801b2 = c1801b3;
            it = it3;
            arrayList = collection2;
            if (it.hasNext()) {
                AdElementParams adElementParams3 = (AdElementParams) it.next();
                c1801b2.f10793a = c6207b2;
                c1801b2.b = mediaFileCacheManager2;
                c1801b2.c = arrayList;
                c1801b2.d = it;
                c1801b2.e = adElementParams3;
                c1801b2.f = i2;
                c1801b2.i = i5;
                Object objA = c6207b2.a(adElementParams3, mediaFileCacheManager2, c1801b2);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                C1801b c1801b4 = c1801b2;
                i6 = i2;
                obj = objA;
                collection2 = arrayList;
                it3 = it;
                adElementParams2 = adElementParams3;
                c1801b3 = c1801b4;
                Iterable iterable2 = (Iterable) obj;
                ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                Iterator it42 = iterable2.iterator();
                while (it42.hasNext()) {
                }
                CollectionsKt.addAll(collection2, arrayList22);
                i2 = i6;
                c1801b2 = c1801b3;
                it = it3;
                arrayList = collection2;
                if (it.hasNext()) {
                    return (List) arrayList;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdElementParams adElementParams, MediaFileCacheManager mediaFileCacheManager, Continuation continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.c = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object objAwaitAll = gVar.f10798a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitAll);
            Set setA = a(adElementParams);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setA, 10));
            Iterator it = setA.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(a(), null, null, new h(mediaFileCacheManager, (String) it.next(), null), 3, null));
            }
            gVar.c = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, gVar);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitAll);
        }
        return CollectionsKt.filterNotNull((Iterable) objAwaitAll);
    }

    private final Set a(AdElementParams adElementParams) {
        BackgroundSource source;
        Image image;
        Resource resource;
        ResourceSource source2;
        ResourceSource source3;
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Resource resource2 = adElementParams.getResource();
        if (resource2 != null && (source3 = resource2.getSource()) != null) {
            UrlResourceSource urlResourceSource = (source3 instanceof UrlResourceSource ? source3 : null) != null ? (UrlResourceSource) source3 : null;
            if (urlResourceSource != null) {
                setCreateSetBuilder.addAll(urlResourceSource.getUrls());
            }
        }
        String source4 = adElementParams.getSource();
        if (source4 != null) {
            if (!UtilsKt.isHttpUrl(source4)) {
                source4 = null;
            }
            if (source4 != null) {
                setCreateSetBuilder.add(source4);
            }
        }
        String str = adElementParams.getCom.facebook.react.views.textinput.ReactTextInputShadowNode.PROP_PLACEHOLDER java.lang.String();
        if (str != null) {
            if (!UtilsKt.isHttpUrl(str)) {
                str = null;
            }
            if (str != null) {
                setCreateSetBuilder.add(str);
            }
        }
        Background background = adElementParams.getAppearanceParams().getCom.facebook.react.modules.appstate.AppStateModule.APP_STATE_BACKGROUND java.lang.String();
        if (background != null && (source = background.getSource()) != null) {
            ImageBackgroundSource imageBackgroundSource = (source instanceof ImageBackgroundSource ? source : null) != null ? (ImageBackgroundSource) source : null;
            if (imageBackgroundSource != null && (image = imageBackgroundSource.getImage()) != null && (resource = image.getResource()) != null && (source2 = resource.getSource()) != null) {
                UrlResourceSource urlResourceSource2 = (source2 instanceof UrlResourceSource ? source2 : null) != null ? (UrlResourceSource) source2 : null;
                if (urlResourceSource2 != null) {
                    setCreateSetBuilder.addAll(urlResourceSource2.getUrls());
                }
            }
        }
        return SetsKt.build(setCreateSetBuilder);
    }
}
