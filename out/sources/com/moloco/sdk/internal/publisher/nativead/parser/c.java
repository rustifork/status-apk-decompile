package com.moloco.sdk.internal.publisher.nativead.parser;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.util.UriUtil;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.nativead.model.b;
import com.moloco.sdk.internal.publisher.nativead.model.c;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes14.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8867a = "PrepareNativeAssets";

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0}, l = {113}, m = "prepareImageAsset", n = {UriUtil.LOCAL_ASSET_SCHEME}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8868a;
        public /* synthetic */ Object b;
        public int c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return c.b(null, null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0, 0, 0, 1}, l = {37, 58}, m = "prepareNativeAssets-exY8QGI", n = {"loadVast", "optionalAssetsGroup", "timeout", "preparedRequiredAssets"}, s = {"L$0", "L$1", "J$0", "L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f8869a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return c.a((Context) null, (List<? extends b.a>) null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.parser.c$c, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class C1523c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends b.a, ? extends x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8870a;
        public /* synthetic */ Object b;
        public final /* synthetic */ List<b.a> c;
        public final /* synthetic */ Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> d;
        public final /* synthetic */ long e;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.parser.c$c$a */
        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends b.a, ? extends x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f8871a;
            public int b;
            public final /* synthetic */ b.a c;
            public final /* synthetic */ Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> d;
            public final /* synthetic */ long e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b.a aVar, Lazy<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.c = aVar;
                this.d = lazy;
                this.e = j;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends b.a, ? extends x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.c, this.d, this.e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                b.a aVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b.a aVar2 = this.c;
                    Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy = this.d;
                    long j = this.e;
                    this.f8871a = aVar2;
                    this.b = 1;
                    Object objB = c.b(aVar2, lazy, j, this);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar = aVar2;
                    obj = objB;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (b.a) this.f8871a;
                    ResultKt.throwOnFailure(obj);
                }
                return TuplesKt.to(aVar, obj);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1523c(List<? extends b.a> list, Lazy<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy, long j, Continuation<? super C1523c> continuation) {
            super(2, continuation);
            this.c = list;
            this.d = lazy;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends b.a, ? extends x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>> continuation) {
            return ((C1523c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1523c c1523c = new C1523c(this.c, this.d, this.e, continuation);
            c1523c.b = obj;
            return c1523c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8870a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.b;
            List<b.a> list = this.c;
            Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy = this.d;
            long j = this.e;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new a((b.a) it.next(), lazy, j, null), 3, null));
                lazy = lazy;
                j = j;
            }
            this.f8870a = 1;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends b.a, ? extends x.b<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8872a;
        public /* synthetic */ Object b;
        public final /* synthetic */ List<b.a> c;
        public final /* synthetic */ Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> d;
        public final /* synthetic */ long e;

        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends b.a, ? extends x.b<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8873a;
            public final /* synthetic */ b.a b;
            public final /* synthetic */ Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> c;
            public final /* synthetic */ long d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b.a aVar, Lazy<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = lazy;
                this.d = j;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends b.a, x.b<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws com.moloco.sdk.internal.publisher.nativead.parser.b {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f8873a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b.a aVar = this.b;
                    Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy = this.c;
                    long j = this.d;
                    this.f8873a = 1;
                    obj = c.b(aVar, lazy, j, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                x xVar = (x) obj;
                if (xVar instanceof x.b) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, c.f8867a, "Successfully prepared native asset: " + this.b.a(), null, false, 12, null);
                    return TuplesKt.to(this.b, xVar);
                }
                if (!(xVar instanceof x.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, c.f8867a, "Failed to prepare required native asset: " + this.b.a(), null, false, 12, null);
                throw new com.moloco.sdk.internal.publisher.nativead.parser.b(this.b.a(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((x.a) xVar).a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends b.a> list, Lazy<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy, long j, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = list;
            this.d = lazy;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends b.a, x.b<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>>> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.c, this.d, this.e, continuation);
            dVar.b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8872a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.b;
            List<b.a> list = this.c;
            Lazy<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy = this.d;
            long j = this.e;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new a((b.a) it.next(), lazy, j, null), 3, null));
                lazy = lazy;
                j = j;
            }
            this.f8872a = 1;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0, 0, 0, 1}, l = {148, ModuleDescriptor.MODULE_VERSION}, m = "prepareVideoAsset-exY8QGI", n = {UriUtil.LOCAL_ASSET_SCHEME, "loadVast", "timeout", UriUtil.LOCAL_ASSET_SCHEME}, s = {"L$0", "L$1", "J$0", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8874a;
        public Object b;
        public long c;
        public /* synthetic */ Object d;
        public int e;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return c.b((b.a.d) null, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d) null, 0L, this);
        }
    }

    public static final Object b(b.a aVar, Lazy<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d> lazy, long j, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> continuation) {
        if (aVar instanceof b.a.C1519a) {
            return new x.b(new c.a((b.a.C1519a) aVar));
        }
        if (aVar instanceof b.a.C1520b) {
            return a((b.a.C1520b) aVar, null, continuation, 2, null);
        }
        if (aVar instanceof b.a.c) {
            return new x.b(new c.C1522c((b.a.c) aVar));
        }
        if (aVar instanceof b.a.d) {
            return b((b.a.d) aVar, lazy.getValue(), j, continuation);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(final Context context, List<? extends b.a> list, long j, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.internal.publisher.nativead.parser.b>> continuation) {
        b bVar;
        List list2;
        Lazy lazy;
        long j2;
        List list3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objCoroutineScope = bVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCoroutineScope);
                Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.internal.publisher.nativead.parser.c$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return c.a(context);
                    }
                });
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : list) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(((b.a) obj).b());
                    Object arrayList = linkedHashMap.get(boolBoxBoolean);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(boolBoxBoolean, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                List listEmptyList = (List) linkedHashMap.get(Boxing.boxBoolean(true));
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list4 = listEmptyList;
                List listEmptyList2 = (List) linkedHashMap.get(Boxing.boxBoolean(false));
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                list2 = listEmptyList2;
                d dVar = new d(list4, lazy2, j, null);
                bVar.b = lazy2;
                bVar.c = list2;
                bVar.f8869a = j;
                bVar.e = 1;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(dVar, bVar);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lazy = lazy2;
                j2 = j;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) bVar.b;
                    ResultKt.throwOnFailure(objCoroutineScope);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (Pair pair : CollectionsKt.plus((Collection) list3, (Iterable) objCoroutineScope)) {
                        b.a aVar = (b.a) pair.component1();
                        x xVar = (x) pair.component2();
                        if (xVar instanceof x.a) {
                            arrayList2.add(TuplesKt.to(aVar, ((x.a) xVar).a()));
                        } else if (xVar instanceof x.b) {
                            com.moloco.sdk.internal.publisher.nativead.model.c cVar = (com.moloco.sdk.internal.publisher.nativead.model.c) ((x.b) xVar).a();
                            if (cVar instanceof c.a) {
                                Pair pair2 = TuplesKt.to(Boxing.boxInt(cVar.b().a()), cVar);
                                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                            } else if (cVar instanceof c.b) {
                                Pair pair3 = TuplesKt.to(Boxing.boxInt(cVar.b().a()), cVar);
                                linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
                            } else if (cVar instanceof c.C1522c) {
                                Pair pair4 = TuplesKt.to(Boxing.boxInt(cVar.b().a()), cVar);
                                linkedHashMap4.put(pair4.getFirst(), pair4.getSecond());
                            } else {
                                if (!(cVar instanceof c.d)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Pair pair5 = TuplesKt.to(Boxing.boxInt(cVar.b().a()), cVar);
                                linkedHashMap5.put(pair5.getFirst(), pair5.getSecond());
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return new x.b(new com.moloco.sdk.internal.publisher.nativead.model.d(linkedHashMap2, linkedHashMap3, linkedHashMap4, linkedHashMap5, arrayList2));
                }
                long j3 = bVar.f8869a;
                list2 = (List) bVar.c;
                Lazy lazy3 = (Lazy) bVar.b;
                ResultKt.throwOnFailure(objCoroutineScope);
                j2 = j3;
                lazy = lazy3;
            }
            List list5 = (List) objCoroutineScope;
            C1523c c1523c = new C1523c(list2, lazy, j2, null);
            bVar.b = list5;
            bVar.c = null;
            bVar.e = 2;
            Object objCoroutineScope2 = CoroutineScopeKt.coroutineScope(c1523c, bVar);
            if (objCoroutineScope2 != coroutine_suspended) {
                list3 = list5;
                objCoroutineScope = objCoroutineScope2;
                LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                LinkedHashMap linkedHashMap32 = new LinkedHashMap();
                LinkedHashMap linkedHashMap42 = new LinkedHashMap();
                LinkedHashMap linkedHashMap52 = new LinkedHashMap();
                ArrayList arrayList22 = new ArrayList();
                while (r0.hasNext()) {
                }
                return new x.b(new com.moloco.sdk.internal.publisher.nativead.model.d(linkedHashMap22, linkedHashMap32, linkedHashMap42, linkedHashMap52, arrayList22));
            }
            return coroutine_suspended;
        } catch (com.moloco.sdk.internal.publisher.nativead.parser.b e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, f8867a, "Failed to prepare required assets", e2, false, 8, null);
            return new x.a(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(b.a.C1520b c1520b, i iVar, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objA = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            String strE = c1520b.e();
            aVar.f8868a = c1520b;
            aVar.c = 1;
            objA = iVar.a(strE, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1520b = (b.a.C1520b) aVar.f8868a;
            ResultKt.throwOnFailure(objA);
        }
        i.a aVar2 = (i.a) objA;
        if (aVar2 instanceof i.a.b) {
            try {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, f8867a, "Successfully loaded image asset media", null, false, 12, null);
                String absolutePath = ((i.a.b) aVar2).a().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                Uri uri = Uri.parse(absolutePath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                return new x.b(new c.b(c1520b, uri));
            } catch (Exception e2) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, f8867a, "Failed to prepare image asset", e2, false, 8, null);
                return new x.a(f.c);
            }
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, f8867a, "Failed to fetch image asset media", null, false, 12, null);
        return new x.a(f.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r14 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(b.a.d dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar2, long j, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> continuation) {
        e eVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar3;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.e = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        e eVar2 = eVar;
        Object objA = eVar2.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar2.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            String strC = dVar.c();
            eVar2.f8874a = dVar;
            eVar2.b = dVar2;
            eVar2.c = j;
            eVar2.e = 1;
            objA = d.a.a(dVar2, strC, null, true, eVar2, 2, null);
            if (objA != coroutine_suspended) {
                dVar3 = dVar2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (b.a.d) eVar2.f8874a;
            ResultKt.throwOnFailure(objA);
            x xVar = (x) objA;
            if (xVar instanceof x.b) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, f8867a, "Successfully loaded video asset media", null, false, 12, null);
                return new x.b(new c.d(dVar, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar).a()));
            }
            if (xVar instanceof x.a) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, f8867a, "Failed to fetch video asset media: " + ((x.a) xVar).a(), null, false, 12, null);
                return new x.a(f.d);
            }
            throw new NoWhenBranchMatchedException();
        }
        j = eVar2.c;
        dVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d) eVar2.b;
        dVar = (b.a.d) eVar2.f8874a;
        ResultKt.throwOnFailure(objA);
        x xVar2 = (x) objA;
        if (xVar2 instanceof x.b) {
            long duration = DurationKt.toDuration(Duration.m16402getInWholeMillisecondsimpl(j) * 0.9d, DurationUnit.MILLISECONDS);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar2).a();
            eVar2.f8874a = dVar;
            eVar2.b = null;
            eVar2.e = 2;
            objA = dVar3.a(aVar, duration, eVar2);
        } else {
            if (xVar2 instanceof x.a) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, f8867a, "Failed to fetch video asset media: " + ((x.a) xVar2).a(), null, false, 12, null);
                return new x.a(f.e);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d a(Context context) {
        return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.f.a(context);
    }

    public static /* synthetic */ Object a(b.a.C1520b c1520b, i iVar, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = a.g.f9080a.a();
        }
        return b(c1520b, iVar, continuation);
    }
}
