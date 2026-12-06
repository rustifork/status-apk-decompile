package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.common_adapter_internal.ScreenData;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.u;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.A;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.AbstractC5197b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.B;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C5196a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.z;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;

/* JADX INFO: loaded from: classes14.dex */
public final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d {
    public static final c i = new c(null);
    public static final long j = 5000;
    public static final int k = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.i f9450a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i c;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l d;
    public final u e;
    public final HttpClient f;
    public final q g;
    public final String h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> f9451a;
        public final List<String> b;
        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> impressions, List<String> errorUrls, List<? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> creativesPerWrapper) {
            Intrinsics.checkNotNullParameter(impressions, "impressions");
            Intrinsics.checkNotNullParameter(errorUrls, "errorUrls");
            Intrinsics.checkNotNullParameter(creativesPerWrapper, "creativesPerWrapper");
            this.f9451a = impressions;
            this.b = errorUrls;
            this.c = creativesPerWrapper;
        }

        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> a() {
            return this.f9451a;
        }

        public final List<String> b() {
            return this.b;
        }

        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> c() {
            return this.c;
        }

        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> d() {
            return this.c;
        }

        public final List<String> e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f9451a, aVar.f9451a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c);
        }

        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> f() {
            return this.f9451a;
        }

        public int hashCode() {
            return (((this.f9451a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "AggregatedWrapperChainAdData(impressions=" + this.f9451a + ", errorUrls=" + this.b + ", creativesPerWrapper=" + this.c + ')';
        }

        public final a a(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> impressions, List<String> errorUrls, List<? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> creativesPerWrapper) {
            Intrinsics.checkNotNullParameter(impressions, "impressions");
            Intrinsics.checkNotNullParameter(errorUrls, "errorUrls");
            Intrinsics.checkNotNullParameter(creativesPerWrapper, "creativesPerWrapper");
            return new a(impressions, errorUrls, creativesPerWrapper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a a(a aVar, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = aVar.f9451a;
            }
            if ((i & 2) != 0) {
                list2 = aVar.b;
            }
            if ((i & 4) != 0) {
                list3 = aVar.c;
            }
            return aVar.a(list, list2, list3);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> f9452a;
        public final A b;
        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l>> c;
        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e>> d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> linearTrackingList, A a2, List<? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l>> iconsPerWrapper, List<? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e>> companionsPerWrapper) {
            Intrinsics.checkNotNullParameter(linearTrackingList, "linearTrackingList");
            Intrinsics.checkNotNullParameter(iconsPerWrapper, "iconsPerWrapper");
            Intrinsics.checkNotNullParameter(companionsPerWrapper, "companionsPerWrapper");
            this.f9452a = linearTrackingList;
            this.b = a2;
            this.c = iconsPerWrapper;
            this.d = companionsPerWrapper;
        }

        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e>> a() {
            return this.d;
        }

        public final List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l>> b() {
            return this.c;
        }

        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> c() {
            return this.f9452a;
        }

        public final A d() {
            return this.b;
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }

        public final boolean a(String str) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return Intrinsics.areEqual(lowerCase, "video/mp4") || Intrinsics.areEqual(lowerCase, "video/3gpp") || Intrinsics.areEqual(lowerCase, "video/webm");
        }

        public final List<String> a(Map<v, ? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u>> map, v vVar) {
            List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> list = map.get(vVar);
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u) it.next()).f());
                }
                return arrayList;
            }
            return CollectionsKt.emptyList();
        }

        public final List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g> a(Map<v, ? extends List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u>> map) {
            List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> list = map.get(v.f9558n);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u uVar : list) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g gVar = uVar.e() == null ? null : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g(uVar.f(), uVar.e());
                    if (gVar != null) {
                        arrayList.add(gVar);
                    }
                }
                return arrayList;
            }
            return CollectionsKt.emptyList();
        }

        public final List<String> a(A a2) {
            List<z> listB;
            if (a2 != null && (listB = a2.b()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    arrayList.add(((z) it.next()).b());
                }
                return arrayList;
            }
            return CollectionsKt.emptyList();
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g gVar) {
            String strG = gVar.g();
            return !(strG == null || StringsKt.isBlank(strG));
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e eVar) {
            String strC = eVar.c();
            return !(strC == null || StringsKt.isBlank(strC));
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q qVar) {
            String strA = qVar.a();
            return !(strA == null || StringsKt.isBlank(strA));
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l lVar) {
            String strA = lVar.a();
            return !(strA == null || StringsKt.isBlank(strA));
        }

        public final <T> Set<T> a(Set<? extends T> set, T t) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (set != null) {
                CollectionsKt.addAll(linkedHashSet, set);
            }
            if (t != null) {
                linkedHashSet.add(t);
            }
            return linkedHashSet;
        }

        public final <T> List<T> a(List<? extends T> list, List<? extends T> list2) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                CollectionsKt.addAll(arrayList, list);
            }
            if (list2 != null) {
                CollectionsKt.addAll(arrayList, list2);
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> List<T> a(List<? extends T> list, T t) {
            List<T> listA;
            return (t == null || (listA = e.i.a((List) list, (List) CollectionsKt.listOf(t))) == null) ? list == 0 ? CollectionsKt.emptyList() : list : listA;
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h a(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> list, A a2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                v vVarD = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u) obj).d();
                Object arrayList = linkedHashMap.get(vVarD);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(vVarD, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h(a(a2), a(linkedHashMap, v.f9557a), a(linkedHashMap, v.b), a(linkedHashMap, v.c), a(linkedHashMap, v.d), a(linkedHashMap, v.e), a(linkedHashMap, v.f), a(linkedHashMap, v.g), a(linkedHashMap, v.h), a(linkedHashMap, v.i), a(linkedHashMap, v.k), a(linkedHashMap, v.j), a(linkedHashMap, v.m), a(linkedHashMap, v.l), a(linkedHashMap));
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9453a;
        public final Set<String> b;
        public final boolean c;
        public final a d;

        public d(int i, Set<String> usedVastAdTagUrls, boolean z, a aggregatedWrapperChainData) {
            Intrinsics.checkNotNullParameter(usedVastAdTagUrls, "usedVastAdTagUrls");
            Intrinsics.checkNotNullParameter(aggregatedWrapperChainData, "aggregatedWrapperChainData");
            this.f9453a = i;
            this.b = usedVastAdTagUrls;
            this.c = z;
            this.d = aggregatedWrapperChainData;
        }

        public final int a() {
            return this.f9453a;
        }

        public final Set<String> b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final a d() {
            return this.d;
        }

        public final a e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f9453a == dVar.f9453a && Intrinsics.areEqual(this.b, dVar.b) && this.c == dVar.c && Intrinsics.areEqual(this.d, dVar.d);
        }

        public final boolean f() {
            return this.c;
        }

        public final Set<String> g() {
            return this.b;
        }

        public final int h() {
            return this.f9453a;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.f9453a) * 31) + this.b.hashCode()) * 31) + Boolean.hashCode(this.c)) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "WrapperChainParams(wrapperDepth=" + this.f9453a + ", usedVastAdTagUrls=" + this.b + ", followAdditionalWrappers=" + this.c + ", aggregatedWrapperChainData=" + this.d + ')';
        }

        public final d a(int i, Set<String> usedVastAdTagUrls, boolean z, a aggregatedWrapperChainData) {
            Intrinsics.checkNotNullParameter(usedVastAdTagUrls, "usedVastAdTagUrls");
            Intrinsics.checkNotNullParameter(aggregatedWrapperChainData, "aggregatedWrapperChainData");
            return new d(i, usedVastAdTagUrls, z, aggregatedWrapperChainData);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d a(d dVar, int i, Set set, boolean z, a aVar, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = dVar.f9453a;
            }
            if ((i2 & 2) != 0) {
                set = dVar.b;
            }
            if ((i2 & 4) != 0) {
                z = dVar.c;
            }
            if ((i2 & 8) != 0) {
                aVar = dVar.d;
            }
            return dVar.a(i, set, z, aVar);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$e, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0, 0}, l = {161, 172}, m = "invoke", n = {"this", "mtid", "isStreamingEnabled"}, s = {"L$0", "L$1", "Z$0"})
    public static final class C1606e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9454a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public int f;

        public C1606e(Continuation<? super C1606e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return e.this.a((String) null, (String) null, false, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$invoke$renderAdResult$1", f = "VastAdLoader.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9455a;
        public final /* synthetic */ w c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(w wVar, boolean z, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = wVar;
            this.d = z;
            this.e = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new f(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9455a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            e eVar = e.this;
            w wVar = this.c;
            double dB = eVar.b();
            ScreenData screenDataInvoke = e.this.g.invoke();
            boolean z = this.d;
            String str = this.e;
            this.f9455a = 1;
            Object objA = eVar.a(wVar, (d) null, dB, screenDataInvoke, z, str, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0, 1, 1, 2, 2}, l = {814, 365, 376}, m = "loadAndParseWrapperVastDocument", n = {"this", "vastErrorUrls", "this", "vastErrorUrls", "this", "vastErrorUrls"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9456a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.a((B) null, (List<String>) null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {427}, m = "tryLoadInLineRenderAd", n = {"this", "inline", "aggregatedWrapperChainData", "screenData", "mtid", "aggregatedErrorUrls", "preparedWrapperDataForInline$delegate", "renderLinearNullable", "renderCompanion", "renderLinearError", "creative", "targetLinearFileSizeInMegabytes", "isStreamingEnabled"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "D$0", "Z$0"})
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9457a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object g;
        public Object h;
        public Object i;
        public Object j;
        public Object k;
        public Object l;
        public double m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f9458n;
        public /* synthetic */ Object o;
        public int q;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e.this.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o) null, (a) null, 0.0d, (ScreenData) null, false, (String) null, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) this);
        }
    }

    public static final class i implements Flow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Flow f9459a;
        public final /* synthetic */ e b;
        public final /* synthetic */ d c;
        public final /* synthetic */ double d;
        public final /* synthetic */ ScreenData e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ String g;
        public final /* synthetic */ Ref.ObjectRef h;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FlowCollector f9460a;
            public final /* synthetic */ e b;
            public final /* synthetic */ d c;
            public final /* synthetic */ double d;
            public final /* synthetic */ ScreenData e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ String g;
            public final /* synthetic */ Ref.ObjectRef h;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$i$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$tryLoadVastRenderAd$$inlined$mapNotNull$1$2", f = "VastAdLoader.kt", i = {0, 0, 1, 1}, l = {54, 65, 86}, m = "emit", n = {"this", "$this$mapNotNull_u24lambda_u246", "this", "$this$mapNotNull_u24lambda_u246"}, s = {"L$0", "L$1", "L$0", "L$1"})
            public static final class C1607a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f9461a;
                public int b;
                public Object c;
                public Object e;

                public C1607a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f9461a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector, e eVar, d dVar, double d, ScreenData screenData, boolean z, String str, Ref.ObjectRef objectRef) {
                this.f9460a = flowCollector;
                this.b = eVar;
                this.c = dVar;
                this.d = d;
                this.e = screenData;
                this.f = z;
                this.g = str;
                this.h = objectRef;
            }

            /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
            
                if (r3.emit(r1, r11) == r2) goto L45;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C1607a c1607a;
                FlowCollector flowCollector;
                a<T> aVar;
                x xVar;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar2;
                if (continuation instanceof C1607a) {
                    c1607a = (C1607a) continuation;
                    int i = c1607a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c1607a.b = i - Integer.MIN_VALUE;
                    } else {
                        c1607a = new C1607a(continuation);
                    }
                }
                C1607a c1607a2 = c1607a;
                Object obj2 = c1607a2.f9461a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c1607a2.b;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    FlowCollector flowCollector2 = this.f9460a;
                    AbstractC5197b abstractC5197bA = ((C5196a) obj).a();
                    if (abstractC5197bA instanceof AbstractC5197b.C1610b) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.b.h, "Found Wrapper child element, trying load wrapper render Ad", null, false, 12, null);
                        e eVar = this.b;
                        B bA = ((AbstractC5197b.C1610b) abstractC5197bA).a();
                        d dVar = this.c;
                        double d = this.d;
                        ScreenData screenData = this.e;
                        boolean z = this.f;
                        String str = this.g;
                        c1607a2.c = this;
                        c1607a2.e = flowCollector2;
                        c1607a2.b = 1;
                        Object objA = eVar.a(bA, dVar, d, screenData, z, str, c1607a2);
                        if (objA != coroutine_suspended) {
                            flowCollector = flowCollector2;
                            obj2 = objA;
                            aVar = this;
                            xVar = (x) obj2;
                        }
                    } else {
                        if (!(abstractC5197bA instanceof AbstractC5197b.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.b.h, "Found InLine child element, trying load render Ad", null, false, 12, null);
                        e eVar2 = this.b;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVarA = ((AbstractC5197b.a) abstractC5197bA).a();
                        d dVar2 = this.c;
                        a aVarE = dVar2 != null ? dVar2.e() : null;
                        double d2 = this.d;
                        ScreenData screenData2 = this.e;
                        boolean z2 = this.f;
                        String str2 = this.g;
                        c1607a2.c = this;
                        c1607a2.e = flowCollector2;
                        c1607a2.b = 2;
                        Object objA2 = eVar2.a(oVarA, aVarE, d2, screenData2, z2, str2, c1607a2);
                        if (objA2 != coroutine_suspended) {
                            flowCollector = flowCollector2;
                            obj2 = objA2;
                            aVar = this;
                            xVar = (x) obj2;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    flowCollector = (FlowCollector) c1607a2.e;
                    aVar = (a) c1607a2.c;
                    ResultKt.throwOnFailure(obj2);
                    xVar = (x) obj2;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                        return Unit.INSTANCE;
                    }
                    flowCollector = (FlowCollector) c1607a2.e;
                    aVar = (a) c1607a2.c;
                    ResultKt.throwOnFailure(obj2);
                    xVar = (x) obj2;
                }
                if (xVar instanceof x.a) {
                    x.a aVar3 = (x.a) xVar;
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, aVar.b.h, "Failed to load the ad with error: " + aVar3.a(), null, false, 12, null);
                    aVar.h.element = (T) aVar3.a();
                    aVar2 = null;
                } else {
                    if (!(xVar instanceof x.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((x.b) xVar).a();
                }
                if (aVar2 != null) {
                    c1607a2.c = null;
                    c1607a2.e = null;
                    c1607a2.b = 3;
                }
                return Unit.INSTANCE;
            }
        }

        public i(Flow flow, e eVar, d dVar, double d, ScreenData screenData, boolean z, String str, Ref.ObjectRef objectRef) {
            this.f9459a = flow;
            this.b = eVar;
            this.c = dVar;
            this.d = d;
            this.e = screenData;
            this.f = z;
            this.g = str;
            this.h = objectRef;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public Object collect(FlowCollector<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a> flowCollector, Continuation continuation) {
            Object objCollect = this.f9459a.collect(new a(flowCollector, this.b, this.c, this.d, this.e, this.f, this.g, this.h), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((C5196a) t).c(), ((C5196a) t2).c());
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0}, l = {289}, m = "tryLoadVastRenderAd", n = {"this", "adLoadError"}, s = {"L$0", "L$1"})
    public static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9462a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.a((w) null, (d) null, 0.0d, (ScreenData) null, false, (String) null, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {DilithiumEngine.DilithiumPolyT1PackedBytes, 337}, m = "tryLoadWrapperRenderAd", n = {"this", "wrapper", "wrapperChainParams", "screenData", "mtid", "aggregatedErrorUrls", "targetLinearFileSizeInMegabytes", "isStreamingEnabled", "currentWrapperDepth"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "D$0", "Z$0", "I$0"})
    public static final class l extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9463a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public double g;
        public boolean h;
        public int i;
        public /* synthetic */ Object j;
        public int l;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return e.this.a((B) null, (d) null, 0.0d, (ScreenData) null, false, (String) null, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) this);
        }
    }

    public static final class m implements Flow<Pair<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q, ? extends File>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Flow f9464a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ e c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Ref.ObjectRef e;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FlowCollector f9465a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ e c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Ref.ObjectRef e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$m$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$tryPrepareInLineRenderLinear$$inlined$mapNotNull$1$2", f = "VastAdLoader.kt", i = {0, 0, 0, 1, 1, 1}, l = {53, 71, EACTags.HISTORICAL_BYTES}, m = "emit", n = {"this", "$this$mapNotNull_u24lambda_u246", "vastMediaFile", "this", "$this$mapNotNull_u24lambda_u246", "vastMediaFile"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
            public static final class C1608a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f9466a;
                public int b;
                public Object c;
                public Object e;
                public Object f;

                public C1608a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f9466a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector, boolean z, e eVar, String str, Ref.ObjectRef objectRef) {
                this.f9465a = flowCollector;
                this.b = z;
                this.c = eVar;
                this.d = str;
                this.e = objectRef;
            }

            /* JADX WARN: Code restructure failed: missing block: B:48:0x0103, code lost:
            
                if (r2.emit(r9, r0) == r1) goto L49;
             */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C1608a c1608a;
                FlowCollector flowCollector;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q qVar;
                a<T> aVar;
                a<T> aVar2;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar;
                Pair pair;
                i.a aVar3;
                if (continuation instanceof C1608a) {
                    c1608a = (C1608a) continuation;
                    int i = c1608a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c1608a.b = i - Integer.MIN_VALUE;
                    } else {
                        c1608a = new C1608a(continuation);
                    }
                }
                Object objA = c1608a.f9466a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c1608a.b;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objA);
                    flowCollector = this.f9465a;
                    qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj;
                    if (this.b) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar = this.c.c;
                        String strG = qVar.g();
                        String str = this.d;
                        c1608a.c = this;
                        c1608a.e = flowCollector;
                        c1608a.f = qVar;
                        c1608a.b = 1;
                        objA = iVar.a(strG, str, c1608a);
                        if (objA != coroutine_suspended) {
                            aVar2 = this;
                            cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) objA;
                            if (!(cVar instanceof c.a)) {
                            }
                            if (pair != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar2 = this.c.c;
                        String strG2 = qVar.g();
                        c1608a.c = this;
                        c1608a.e = flowCollector;
                        c1608a.f = qVar;
                        c1608a.b = 2;
                        objA = iVar2.a(strG2, c1608a);
                        if (objA != coroutine_suspended) {
                            aVar = this;
                            aVar3 = (i.a) objA;
                            if (aVar3 instanceof i.a.b) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) c1608a.f;
                    flowCollector = (FlowCollector) c1608a.e;
                    aVar2 = (a) c1608a.c;
                    ResultKt.throwOnFailure(objA);
                    cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) objA;
                    if (!(cVar instanceof c.a)) {
                        pair = TuplesKt.to(qVar, ((c.a) cVar).b());
                    } else if (cVar instanceof c.C1561c) {
                        pair = TuplesKt.to(qVar, ((c.C1561c) cVar).c());
                    } else {
                        if (!(cVar instanceof c.b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar2.e.element = (T) com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.h.a(((c.b) cVar).b());
                        pair = null;
                    }
                    if (pair != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objA);
                    return Unit.INSTANCE;
                }
                qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) c1608a.f;
                flowCollector = (FlowCollector) c1608a.e;
                aVar = (a) c1608a.c;
                ResultKt.throwOnFailure(objA);
                aVar3 = (i.a) objA;
                if (aVar3 instanceof i.a.b) {
                    if (!(aVar3 instanceof i.a.AbstractC1558a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar.e.element = (T) com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.h.a((i.a.AbstractC1558a) aVar3);
                    pair = null;
                    if (pair != null) {
                    }
                    return Unit.INSTANCE;
                }
                pair = TuplesKt.to(qVar, ((i.a.b) aVar3).a());
                if (pair != null) {
                    c1608a.c = null;
                    c1608a.e = null;
                    c1608a.f = null;
                    c1608a.b = 3;
                }
                return Unit.INSTANCE;
            }
        }

        public m(Flow flow, boolean z, e eVar, String str, Ref.ObjectRef objectRef) {
            this.f9464a = flow;
            this.b = z;
            this.c = eVar;
            this.d = str;
            this.e = objectRef;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public Object collect(FlowCollector<? super Pair<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q, ? extends File>> flowCollector, Continuation continuation) {
            Object objCollect = this.f9464a.collect(new a(flowCollector, this.b, this.c, this.d, this.e), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0, 0, 0, 0}, l = {574}, m = "tryPrepareInLineRenderLinear", n = {"this", "linear", "wrapperLinearTrackingList", "wrapperVideoClicks", "vastError"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9467a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int h;

        public n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= Integer.MIN_VALUE;
            return e.this.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p) null, (List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u>) null, (A) null, (List<String>) null, 0.0d, (Long) null, (ScreenData) null, false, (String) null, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl", f = "VastAdLoader.kt", i = {0, 0}, l = {100}, m = "waitForAdLoadToStart-8Mi8wO0", n = {"this", "ad"}, s = {"L$0", "L$1"})
    public static final class o extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9468a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) null, 0L, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$waitForAdLoadToStart$streamStatus$1", f = "VastAdLoader.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9469a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a c;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$waitForAdLoadToStart$streamStatus$1$1", f = "VastAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9470a;
            public /* synthetic */ Object b;
            public final /* synthetic */ e c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.c = eVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar, Continuation<? super Boolean> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.c, continuation);
                aVar.b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9470a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) this.b;
                if (cVar instanceof c.C1561c) {
                    c.C1561c c1561c = (c.C1561c) cVar;
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, this.c.h, "Stream status: " + c1561c.d().c() + '/' + c1561c.d().d() + " bytes downloaded", null, false, 12, null);
                }
                return Boxing.boxBoolean((cVar instanceof c.a) || (cVar instanceof c.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.c = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new p(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9469a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Flow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> flowB = e.this.c.b(this.c.j().l());
            a aVar = new a(e.this, null);
            this.f9469a = 1;
            Object objFirstOrNull = FlowKt.firstOrNull(flowB, aVar, this);
            return objFirstOrNull == coroutine_suspended ? coroutine_suspended : objFirstOrNull;
        }
    }

    public e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.i parseVast, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l mediaConfig, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i mediaCacheRepository, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l vastTracker, u connectivityService, HttpClient httpClient, q screenService) {
        Intrinsics.checkNotNullParameter(parseVast, "parseVast");
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        Intrinsics.checkNotNullParameter(mediaCacheRepository, "mediaCacheRepository");
        Intrinsics.checkNotNullParameter(vastTracker, "vastTracker");
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(screenService, "screenService");
        this.f9450a = parseVast;
        this.b = mediaConfig;
        this.c = mediaCacheRepository;
        this.d = vastTracker;
        this.e = connectivityService;
        this.f = httpClient;
        this.g = screenService;
        this.h = "VastAdLoaderImpl";
    }

    public final double a(long j2, int i2) {
        return (j2 * ((long) 8)) / ((double) (i2 * 1000));
    }

    public final double b() {
        return !this.e.b() ? 10.0d : 2.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, long j2, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        o oVar;
        e eVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.e = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        }
        Object objM16548withTimeoutOrNullKLykuaI = oVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.h, "Waiting for " + ((Object) Duration.m16431toStringimpl(j2)) + " to load the vast media file: " + this.c, null, false, 12, null);
            p pVar = new p(aVar, null);
            oVar.f9468a = this;
            oVar.b = aVar;
            oVar.e = 1;
            objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(j2, pVar, oVar);
            if (objM16548withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) oVar.b;
            eVar = (e) oVar.f9468a;
            ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) objM16548withTimeoutOrNullKLykuaI;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, eVar.h, "Either timeout occurred or media file streaming had terminal status", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, eVar.h, "Stream status: " + cVar + " on timeout", null, false, 12, null);
        if (cVar == null) {
            File fileJ = aVar.j().j();
            if (fileJ.exists() && fileJ.length() != 0) {
                MolocoLogger.info$default(molocoLogger, eVar.h, "Local vast media resource exists and has some content. Checking for bitrate information", null, false, 12, null);
                if (aVar.j().k() != null) {
                    MolocoLogger.info$default(molocoLogger, eVar.h, "Checking for playability of VAST ad with bitrate: " + aVar.j().k(), null, false, 12, null);
                    double dA = eVar.a(fileJ.length(), aVar.j().k().intValue());
                    MolocoLogger.info$default(molocoLogger, eVar.h, "VAST ad has playable duration: " + dA + " seconds", null, false, 12, null);
                    if (dA < eVar.b.g()) {
                        MolocoLogger.error$default(molocoLogger, eVar.h, "VAST does not have enough playable duration, so failing ", null, false, 12, null);
                        return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.y);
                    }
                } else {
                    MolocoLogger.info$default(molocoLogger, eVar.h, "VAST ad playable duration cannot be determined due to no bitrate information", null, false, 12, null);
                    return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.z);
                }
            } else {
                MolocoLogger.error$default(molocoLogger, eVar.h, fileJ.getAbsolutePath() + " does not exist or is empty", null, false, 12, null);
                MolocoLogger.error$default(molocoLogger, eVar.h, "Failed to start streaming media file, reporting timeout error", null, false, 12, null);
                return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.x);
            }
        } else {
            if (cVar instanceof c.a) {
                MolocoLogger.info$default(molocoLogger, eVar.h, "Streamed entire file successfully", null, false, 12, null);
                return new x.b(aVar);
            }
            if (cVar instanceof c.b) {
                MolocoLogger.info$default(molocoLogger, eVar.h, "Failed to stream file", null, false, 12, null);
                return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.h.a(((c.b) cVar).b()));
            }
        }
        MolocoLogger.info$default(molocoLogger, eVar.h, "Media file partially exists and ready for streaming", null, false, 12, null);
        return new x.b(aVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.c.a(url);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00be, code lost:
    
        if (r1 == r3) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(String str, String str2, boolean z, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        C1606e c1606e;
        String str3;
        boolean z2;
        e eVar;
        if (continuation instanceof C1606e) {
            c1606e = (C1606e) continuation;
            int i2 = c1606e.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1606e.f = i2 - Integer.MIN_VALUE;
            } else {
                c1606e = new C1606e(continuation);
            }
        }
        Object objA = c1606e.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c1606e.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.i iVar = this.f9450a;
            c1606e.f9454a = this;
            c1606e.b = str2;
            c1606e.c = z;
            c1606e.f = 1;
            objA = iVar.a(str, c1606e);
            if (objA != coroutine_suspended) {
                str3 = str2;
                z2 = z;
                eVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            x xVar = (x) objA;
            if (xVar instanceof x.a) {
                return new x.a(((x.a) xVar).a());
            }
            if (xVar instanceof x.b) {
                return new x.b(((x.b) xVar).a());
            }
            throw new NoWhenBranchMatchedException();
        }
        boolean z3 = c1606e.c;
        String str4 = (String) c1606e.b;
        eVar = (e) c1606e.f9454a;
        ResultKt.throwOnFailure(objA);
        z2 = z3;
        str3 = str4;
        x xVar2 = (x) objA;
        if (xVar2 instanceof x.a) {
            x.a aVar = (x.a) xVar2;
            MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar.h, "Failed to parse vast XML: " + aVar.a(), null, false, 12, null);
            return new x.a(aVar.a());
        }
        if (xVar2 instanceof x.b) {
            w wVar = (w) ((x.b) xVar2).a();
            CoroutineContext coroutineContext = com.moloco.sdk.internal.scheduling.b.a().getDefault();
            f fVar = eVar.new f(wVar, z2, str3, null);
            c1606e.f9454a = null;
            c1606e.b = null;
            c1606e.f = 2;
            objA = BuildersKt.withContext(coroutineContext, fVar, c1606e);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ void a(e eVar, List list, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            xVar = null;
        }
        eVar.a((List<String>) list, xVar);
    }

    public final void a(List<String> list, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar) {
        l.a.a(this.d, list, xVar, null, null, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(w wVar, d dVar, double d2, ScreenData screenData, boolean z, String str, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        k kVar;
        e eVar;
        Ref.ObjectRef objectRef;
        a aVarE;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.e = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        }
        k kVar2 = kVar;
        Object objFirstOrNull = kVar2.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar2.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objFirstOrNull);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.h, "Loading vast ad with wrapperChainParams: " + dVar, null, false, 12, null);
            List<String> listA = i.a((dVar == null || (aVarE = dVar.e()) == null) ? null : aVarE.e(), wVar.b());
            if (wVar.a().isEmpty()) {
                a(listA, dVar != null ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.f : null);
                return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.d);
            }
            d dVarA = dVar != null ? d.a(dVar, 0, null, false, a.a(dVar.e(), null, listA, null, 5, null), 7, null) : null;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.F;
            List<C5196a> listA2 = wVar.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA2) {
                C5196a c5196a = (C5196a) obj;
                if (c5196a.c() == null || new IntRange(0, 1).contains(c5196a.c().intValue())) {
                    arrayList.add(obj);
                }
            }
            i iVar = new i(FlowKt.cancellable(FlowKt.asFlow(CollectionsKt.sortedWith(arrayList, new j()))), this, dVarA, d2, screenData, z, str, objectRef2);
            kVar2.f9462a = this;
            kVar2.b = objectRef2;
            kVar2.e = 1;
            objFirstOrNull = FlowKt.firstOrNull(iVar, kVar2);
            if (objFirstOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = this;
            objectRef = objectRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) kVar2.b;
            eVar = (e) kVar2.f9462a;
            ResultKt.throwOnFailure(objFirstOrNull);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) objFirstOrNull;
        if (aVar == null) {
            x.a aVar2 = new x.a(objectRef.element);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar.h, "Failed to load linear: " + objectRef.element, null, false, 12, null);
            return aVar2;
        }
        return new x.b(aVar);
    }

    public static /* synthetic */ Object a(e eVar, w wVar, d dVar, double d2, ScreenData screenData, boolean z, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            dVar = null;
        }
        return eVar.a(wVar, dVar, d2, screenData, z, str, (Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(B b2, d dVar, double d2, ScreenData screenData, boolean z, String str, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        l lVar;
        List<String> listA;
        d dVar2;
        e eVar;
        B b3;
        int i2;
        ScreenData screenData2;
        boolean z2;
        String str2;
        double d3;
        Set<String> setG;
        a aVarE;
        a aVarE2;
        a aVarE3;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i3 = lVar.l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lVar.l = i3 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        }
        l lVar2 = lVar;
        Object obj = lVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = lVar2.l;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, this.h, "Loading wrapper vast ad: " + b2.f(), null, false, 12, null);
            int iH = dVar != null ? dVar.h() + 1 : 0;
            listA = i.a((List) ((dVar == null || (aVarE = dVar.e()) == null) ? null : aVarE.e()), (List) b2.c());
            if (iH <= 4 && ((dVar == null || (setG = dVar.g()) == null || !setG.contains(b2.f())) && (dVar == null || dVar.f()))) {
                lVar2.f9463a = this;
                lVar2.b = b2;
                lVar2.c = dVar;
                lVar2.d = screenData;
                lVar2.e = str;
                lVar2.f = listA;
                lVar2.g = d2;
                lVar2.h = z;
                lVar2.i = iH;
                lVar2.l = 1;
                Object objA = a(b2, listA, lVar2);
                if (objA != coroutine_suspended) {
                    dVar2 = dVar;
                    eVar = this;
                    b3 = b2;
                    i2 = iH;
                    obj = objA;
                    screenData2 = screenData;
                    z2 = z;
                    str2 = str;
                    d3 = d2;
                }
            }
            a(listA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.e);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k kVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.e;
            MolocoLogger.error$default(molocoLogger, this.h, "Failed to load wrapper vast ad: " + kVar, null, false, 12, null);
            return new x.a(kVar);
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        i2 = lVar2.i;
        boolean z3 = lVar2.h;
        double d4 = lVar2.g;
        listA = (List) lVar2.f;
        str2 = (String) lVar2.e;
        ScreenData screenData3 = (ScreenData) lVar2.d;
        dVar2 = (d) lVar2.c;
        b3 = (B) lVar2.b;
        e eVar2 = (e) lVar2.f9463a;
        ResultKt.throwOnFailure(obj);
        z2 = z3;
        eVar = eVar2;
        screenData2 = screenData3;
        d3 = d4;
        x xVar = (x) obj;
        if (xVar instanceof x.a) {
            x.a aVar = (x.a) xVar;
            MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar.h, "Failed to load wrapper vast ad: " + aVar.a(), null, false, 12, null);
            return new x.a(aVar.a());
        }
        if (xVar instanceof x.b) {
            w wVar = (w) ((x.b) xVar).a();
            c cVar = i;
            e eVar3 = eVar;
            List listA2 = cVar.a((List) ((dVar2 == null || (aVarE3 = dVar2.e()) == null) ? null : aVarE3.f()), (List) b3.e());
            List listA3 = cVar.a((List) ((dVar2 == null || (aVarE2 = dVar2.e()) == null) ? null : aVarE2.d()), CollectionsKt.listOf(b3.b()));
            Set setA = cVar.a(dVar2 != null ? dVar2.g() : null, b3.f());
            Boolean boolD = b3.d();
            d dVar3 = new d(i2, setA, boolD != null ? boolD.booleanValue() : true, new a(listA2, listA, listA3));
            lVar2.f9463a = null;
            lVar2.b = null;
            lVar2.c = null;
            lVar2.d = null;
            lVar2.e = null;
            lVar2.f = null;
            lVar2.l = 2;
            Object objA2 = eVar3.a(wVar, dVar3, d3, screenData2, z2, str2, lVar2);
            return objA2 == coroutine_suspended ? coroutine_suspended : objA2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e] */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(B b2, List<String> list, Continuation<? super x<w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        g gVar;
        Object obj;
        ?? r2;
        ?? r22;
        ?? r5;
        ?? r23;
        HttpStatement httpStatement;
        Object obj2;
        e eVar;
        ?? r3;
        ?? r24;
        w wVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.e = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object objExecute = gVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r52 = gVar.e;
        try {
            if (r52 == 0) {
                ResultKt.throwOnFailure(objExecute);
                try {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, this.h, "Fetching wrapper vast tag url: " + b2.f(), null, false, 12, null);
                    HttpClient httpClient = this.f;
                    String strF = b2.f();
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, strF);
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(httpRequestBuilder, 5000L);
                    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                    httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    gVar.f9456a = this;
                    obj = list;
                } catch (HttpRequestTimeoutException e) {
                    e = e;
                    obj = list;
                } catch (Exception e2) {
                    e = e2;
                    obj = list;
                }
                try {
                    gVar.b = obj;
                    gVar.e = 1;
                    objExecute = httpStatement.execute(gVar);
                    if (objExecute != coroutine_suspended) {
                        obj2 = obj;
                        eVar = this;
                    }
                    return coroutine_suspended;
                } catch (HttpRequestTimeoutException e3) {
                    e = e3;
                    r22 = this;
                    Object obj3 = obj;
                    r5 = r22;
                    r23 = obj3;
                    r5.a(r23, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.d);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, r5.h, "Fetching wrapper vast tag url timed out", e, false, 8, null);
                    return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.f);
                } catch (Exception e4) {
                    e = e4;
                    r2 = this;
                    Object obj4 = obj;
                    r5 = r2;
                    r23 = obj4;
                    r5.a(r23, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.c);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, r5.h, "Fetching wrapper vast tag url fetch error", e, false, 8, null);
                    return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.g);
                }
            }
            if (r52 != 1) {
                if (r52 != 2) {
                    if (r52 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list2 = (List) gVar.b;
                    e eVar2 = (e) gVar.f9456a;
                    ResultKt.throwOnFailure(objExecute);
                    r24 = list2;
                    r3 = eVar2;
                    x.b bVar = !(objExecute instanceof x.b) ? (x.b) objExecute : null;
                    wVar = bVar != null ? (w) bVar.a() : null;
                    if (wVar != null) {
                        r3.a(r24, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.b);
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, r3.h, "Failed to create VAST object from XML", null, false, 12, null);
                        return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.b);
                    }
                    return new x.b(wVar);
                }
                List list3 = (List) gVar.b;
                e eVar3 = (e) gVar.f9456a;
                ResultKt.throwOnFailure(objExecute);
                r23 = list3;
                r5 = eVar3;
                try {
                    String str = (String) objExecute;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.i iVar = r5.f9450a;
                    gVar.f9456a = r5;
                    gVar.b = r23;
                    gVar.e = 3;
                    objExecute = iVar.a(str, gVar);
                    if (objExecute != coroutine_suspended) {
                        r3 = r5;
                        r24 = r23;
                        if (!(objExecute instanceof x.b)) {
                        }
                        if (bVar != null) {
                        }
                        if (wVar != null) {
                        }
                    }
                    return coroutine_suspended;
                } catch (HttpRequestTimeoutException e5) {
                    e = e5;
                    r5.a(r23, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.d);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, r5.h, "Fetching wrapper vast tag url timed out", e, false, 8, null);
                    return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.f);
                } catch (Exception e6) {
                    e = e6;
                    r5.a(r23, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.c);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, r5.h, "Fetching wrapper vast tag url fetch error", e, false, 8, null);
                    return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.g);
                }
            }
            List list4 = (List) gVar.b;
            e eVar4 = (e) gVar.f9456a;
            ResultKt.throwOnFailure(objExecute);
            obj2 = list4;
            eVar = eVar4;
            gVar.f9456a = eVar;
            gVar.b = obj2;
            gVar.e = 2;
            objExecute = HttpResponseKt.bodyAsText$default((HttpResponse) objExecute, null, gVar, 1, null);
            r23 = obj2;
            r5 = eVar;
            if (objExecute != coroutine_suspended) {
                String str2 = (String) objExecute;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.i iVar2 = r5.f9450a;
                gVar.f9456a = r5;
                gVar.b = r23;
                gVar.e = 3;
                objExecute = iVar2.a(str2, gVar);
                if (objExecute != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (HttpRequestTimeoutException e7) {
            e = e7;
            obj = "Fetching wrapper vast tag url: ";
            r22 = r52;
        } catch (Exception e8) {
            e = e8;
            obj = "Fetching wrapper vast tag url: ";
            r2 = r52;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0189 -> B:39:0x0196). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar, final a aVar, double d2, ScreenData screenData, boolean z, String str, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        h hVar;
        String str2;
        List<String> list;
        h hVar2;
        Lazy lazy;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k kVar;
        Iterator<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g> it;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c cVarA;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVar;
        double d3;
        ScreenData screenData2;
        boolean z2;
        a aVar2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g next;
        final e eVar = this;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.q = i2 - Integer.MIN_VALUE;
            } else {
                hVar = eVar.new h(continuation);
            }
        }
        Object obj = hVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.q;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = hVar.f9458n;
            double d4 = hVar.m;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g) hVar.l;
            Iterator<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g> it2 = (Iterator) hVar.k;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k kVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k) hVar.j;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c) hVar.i;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) hVar.h;
            Lazy lazy2 = (Lazy) hVar.g;
            List<String> list2 = (List) hVar.f;
            String str3 = (String) hVar.e;
            ScreenData screenData3 = (ScreenData) hVar.d;
            a aVar3 = (a) hVar.c;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o) hVar.b;
            e eVar2 = (e) hVar.f9457a;
            ResultKt.throwOnFailure(obj);
            boolean z4 = z3;
            h hVar3 = hVar;
            String str4 = str3;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar4 = oVar3;
            Object obj2 = coroutine_suspended;
            Object obj3 = obj;
            aVar2 = aVar3;
            x xVar = (x) obj3;
            if (!(xVar instanceof x.a)) {
                e eVar3 = eVar2;
                x.a aVar4 = (x.a) xVar;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar2.h, "Failed to prepare RenderLinear: " + aVar4.a(), null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k kVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k) aVar4.a();
                oVar2 = oVar4;
                next = gVar;
                screenData2 = screenData3;
                d3 = d4;
                it = it2;
                list = list2;
                str2 = str4;
                hVar2 = hVar3;
                lazy = lazy2;
                fVar = fVar2;
                cVarA = cVar;
                kVar = kVar3;
                eVar = eVar3;
            } else {
                e eVar4 = eVar2;
                if (xVar instanceof x.b) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) ((x.b) xVar).a();
                    oVar2 = oVar4;
                    next = gVar;
                    screenData2 = screenData3;
                    d3 = d4;
                    cVarA = cVar;
                    list = list2;
                    str2 = str4;
                    kVar = kVar2;
                    lazy = lazy2;
                    fVar = fVar3;
                    it = it2;
                    eVar = eVar4;
                    hVar2 = hVar3;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar5 = oVar2;
            if (cVarA == null && (next.h() instanceof h.a)) {
                cVarA = eVar.a(((h.a) next.h()).a(), screenData2);
            }
            oVar2 = oVar5;
            coroutine_suspended = obj2;
            z2 = z4;
            while (it.hasNext()) {
                Object obj4 = coroutine_suspended;
                next = it.next();
                if (fVar != null && cVarA != null) {
                    break;
                }
                z4 = z2;
                if (i.a(next)) {
                    z2 = z4;
                    coroutine_suspended = obj4;
                } else if (fVar == null && (next.h() instanceof h.b)) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p pVarA = ((h.b) next.h()).a();
                    List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> listC = a((Lazy<b>) lazy).c();
                    A aD = a((Lazy<b>) lazy).d();
                    Long lB = ((h.b) next.h()).a().b();
                    hVar2.f9457a = eVar;
                    hVar2.b = oVar2;
                    hVar2.c = aVar2;
                    hVar2.d = screenData2;
                    hVar2.e = str2;
                    hVar2.f = list;
                    hVar2.g = lazy;
                    hVar2.h = fVar;
                    hVar2.i = cVarA;
                    hVar2.j = kVar;
                    hVar2.k = it;
                    hVar2.l = next;
                    hVar2.m = d3;
                    hVar2.f9458n = z4;
                    e eVar5 = eVar;
                    hVar2.q = 1;
                    ScreenData screenData4 = screenData2;
                    double d5 = d3;
                    str4 = str2;
                    hVar3 = hVar2;
                    Object objA = eVar5.a(pVarA, listC, aD, list, d5, lB, screenData4, z4, str4, hVar3);
                    screenData3 = screenData4;
                    obj2 = obj4;
                    if (objA == obj2) {
                        return obj2;
                    }
                    oVar4 = oVar2;
                    eVar2 = eVar5;
                    gVar = next;
                    obj3 = objA;
                    it2 = it;
                    kVar2 = kVar;
                    cVar = cVarA;
                    fVar2 = fVar;
                    lazy2 = lazy;
                    list2 = list;
                    d4 = d5;
                    x xVar2 = (x) obj3;
                    if (!(xVar2 instanceof x.a)) {
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar52 = oVar2;
                    if (cVarA == null) {
                    }
                    oVar2 = oVar52;
                    coroutine_suspended = obj2;
                    z2 = z4;
                    while (it.hasNext()) {
                    }
                } else {
                    obj2 = obj4;
                    eVar = eVar;
                    screenData2 = screenData2;
                    d3 = d3;
                    str2 = str2;
                    hVar2 = hVar2;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o oVar522 = oVar2;
                    if (cVarA == null) {
                        cVarA = eVar.a(((h.a) next.h()).a(), screenData2);
                    }
                    oVar2 = oVar522;
                    coroutine_suspended = obj2;
                    z2 = z4;
                    while (it.hasNext()) {
                    }
                }
            }
            final e eVar6 = eVar;
            final ScreenData screenData5 = screenData2;
            if (fVar != null) {
                eVar6.a(list, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.h);
                MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar6.h, "Failed to load linear: " + kVar, null, false, 12, null);
                return new x.a(kVar);
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, eVar6.h, "RenderAd loaded successfully.", null, false, 12, null);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVarA = fVar.i() == null ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f.a(fVar, null, null, null, null, null, null, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(CollectionsKt.asReversed(a((Lazy<b>) lazy).b())), new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return e.a(this.f$0, (List) obj5);
                }
            })), 63, null) : fVar;
            if (cVarA == null) {
                cVarA = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(CollectionsKt.asReversed(a((Lazy<b>) lazy).a())), new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return e.a(this.f$0, screenData5, (List) obj5);
                    }
                }));
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c cVar2 = cVarA;
            List listA = i.a((List) (aVar2 != null ? aVar2.f() : null), (List) oVar2.g());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            Iterator it3 = listA.iterator();
            while (it3.hasNext()) {
                arrayList.add(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n) it3.next()).b());
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, eVar6.h, "Returning RenderAd", null, false, 12, null);
            return new x.b(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a(fVarA, cVar2, arrayList, list, null, 16, null));
        }
        ResultKt.throwOnFailure(obj);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, eVar.h, "Trying to load RenderAd", null, false, 12, null);
        List<String> listA2 = i.a((List) (aVar != null ? aVar.e() : null), (List) oVar.f());
        if (oVar.d().isEmpty()) {
            eVar.a(listA2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.g);
            MolocoLogger.error$default(molocoLogger, eVar.h, "No creatives in InLine", null, false, 12, null);
            return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.h);
        }
        str2 = str;
        list = listA2;
        hVar2 = hVar;
        lazy = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return e.a(this.f$0, aVar);
            }
        });
        kVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.i;
        it = oVar.d().iterator();
        cVarA = null;
        fVar = null;
        d3 = d2;
        screenData2 = screenData;
        z2 = z;
        aVar2 = aVar;
        oVar2 = oVar;
        while (it.hasNext()) {
        }
        final e eVar62 = eVar;
        final ScreenData screenData52 = screenData2;
        if (fVar != null) {
        }
    }

    public static final b a(Lazy<b> lazy) {
        return lazy.getValue();
    }

    public static final b a(e eVar, a aVar) {
        return eVar.a(aVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e a(e eVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return eVar.a((List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l>) it);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c a(e eVar, ScreenData screenData, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return eVar.a((List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e>) it, screenData);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p pVar, List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> list, A a2, List<String> list2, double d2, Long l2, ScreenData screenData, boolean z, String str, Continuation<? super x<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k>> continuation) {
        n nVar;
        Ref.ObjectRef objectRef;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p pVar2;
        A a3;
        List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> list3;
        e eVar;
        z zVarA;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i2 = nVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.h = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        }
        n nVar2 = nVar;
        Object obj = nVar2.f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar2.h;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.h, "Preparing InLine RenderLinear with target linear size: " + d2, null, false, 12, null);
            List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q> listD = pVar.d();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listD) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj2;
                c cVar = i;
                if (!cVar.a(qVar) && qVar.k() && cVar.a(qVar.i())) {
                    arrayList.add(obj2);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.g.a(d2, l2, Boxing.boxInt(screenData.getWidthPx()), Boxing.boxInt(screenData.getHeightPx())));
            if (listSortedWith.isEmpty()) {
                a(list2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.i);
                return new x.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.j);
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.E;
            m mVar = new m(FlowKt.cancellable(FlowKt.asFlow(listSortedWith)), z, this, str, objectRef2);
            nVar2.f9467a = this;
            nVar2.b = pVar;
            nVar2.c = list;
            nVar2.d = a2;
            nVar2.e = objectRef2;
            nVar2.h = 1;
            Object objFirstOrNull = FlowKt.firstOrNull(mVar, nVar2);
            if (objFirstOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objFirstOrNull;
            objectRef = objectRef2;
            pVar2 = pVar;
            a3 = a2;
            list3 = list;
            eVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) nVar2.e;
            a3 = (A) nVar2.d;
            list3 = (List) nVar2.c;
            pVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p) nVar2.b;
            eVar = (e) nVar2.f9467a;
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        if (pair == null) {
            x.a aVar = new x.a(objectRef.element);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar.h, "Failed to load media file: " + objectRef.element, null, false, 12, null);
            return aVar;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q qVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) pair.component1();
        File file = (File) pair.component2();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, eVar.h, "Found a RenderLinear MediaFile: " + file.getAbsolutePath() + " for url: " + qVar2.g(), null, false, 12, null);
        A aG = pVar2.g();
        String strB = (aG == null || (zVarA = aG.a()) == null) ? null : zVarA.b();
        c cVar2 = i;
        List listA = cVar2.a((List) pVar2.f(), (List) list3);
        A aG2 = pVar2.g();
        z zVarA2 = aG2 != null ? aG2.a() : null;
        A aG3 = pVar2.g();
        List listA2 = cVar2.a((List) (aG3 != null ? aG3.b() : null), (List) (a3 != null ? a3.b() : null));
        A aG4 = pVar2.g();
        A a4 = new A(zVarA2, listA2, cVar2.a((List) (aG4 != null ? aG4.c() : null), (List) (a3 != null ? a3.c() : null)));
        MolocoLogger.info$default(molocoLogger, eVar.h, "Returning RenderLinear for url: " + qVar2.g() + ", with bitrate: " + qVar2.b() + ' ', null, false, 12, null);
        return new x.b(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f(pVar2.e(), file, qVar2.b(), qVar2.g(), strB, cVar2.a((List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u>) listA, a4), eVar.a(pVar2.c())));
    }

    public final b a(a aVar) {
        List<List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g>> listD;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (aVar != null && (listD = aVar.d()) != null) {
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g> arrayList8 = new ArrayList();
                for (Object obj : list) {
                    if (!i.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g) obj)) {
                        arrayList8.add(obj);
                    }
                }
                for (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g gVar : arrayList8) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVarH = gVar.h();
                    if (hVarH instanceof h.b) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p pVarA = ((h.b) gVar.h()).a();
                        CollectionsKt.addAll(arrayList, pVarA.f());
                        A aG = pVarA.g();
                        if (aG != null) {
                            CollectionsKt.addAll(arrayList2, aG.b());
                            CollectionsKt.addAll(arrayList3, aG.c());
                        }
                        CollectionsKt.addAll(arrayList6, pVarA.c());
                    } else if (hVarH instanceof h.a) {
                        CollectionsKt.addAll(arrayList7, ((h.a) gVar.h()).a());
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                arrayList4.add(arrayList6);
                arrayList5.add(arrayList7);
            }
        }
        return new b(arrayList, new A(null, arrayList2, arrayList3), arrayList4, arrayList5);
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c a(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e> list, ScreenData screenData) {
        List<String> listEmptyList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e) obj;
            if (!i.a(eVar) && !eVar.h().isEmpty()) {
                arrayList.add(obj);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e eVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.g.a(Integer.valueOf(screenData.getWidthPx()), Integer.valueOf(screenData.getHeightPx()))));
        if (eVar2 == null) {
            return null;
        }
        y yVar = (y) CollectionsKt.first(CollectionsKt.sortedWith(eVar2.h(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.g.b()));
        Integer numI = eVar2.i();
        int iIntValue = numI != null ? numI.intValue() : 0;
        Integer numF = eVar2.f();
        int iIntValue2 = numF != null ? numF.intValue() : 0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f fVarD = eVar2.d();
        String strA = fVarD != null ? fVarD.a() : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f fVarD2 = eVar2.d();
        if (fVarD2 == null || (listEmptyList = fVarD2.b()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> list2 = listEmptyList;
        List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u> listE = eVar2.e();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u) it.next()).f());
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c(yVar, iIntValue, iIntValue2, strA, list2, arrayList2);
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e a(List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l> list) {
        List<String> listEmptyList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!i.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l) obj)) {
                arrayList.add(obj);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l lVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.g.a()));
        if (lVar == null) {
            return null;
        }
        y yVarG = lVar.g();
        Integer numI = lVar.i();
        int iIntValue = numI != null ? numI.intValue() : 0;
        Integer numD = lVar.d();
        int iIntValue2 = numD != null ? numD.intValue() : 0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.m mVarB = lVar.b();
        String strA = mVarB != null ? mVarB.a() : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.m mVarB2 = lVar.b();
        if (mVarB2 == null || (listEmptyList = mVarB2.b()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e(yVarG, iIntValue, iIntValue2, strA, listEmptyList, lVar.h(), lVar.c(), lVar.e());
    }
}
