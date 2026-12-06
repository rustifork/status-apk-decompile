package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Ml {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ml f6036a = new Ml();
    public static final Vl b = new Vl();
    public static final CoroutineScope c = AbstractC4664ma.d;
    public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Ml$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ml.a();
        }
    });
    public static final Gl e = new Gl();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final MutableStateFlow g = StateFlowKt.MutableStateFlow(Boolean.TRUE);

    public static void b(Context context, List list, List list2, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            InterfaceC4955wl interfaceC4955wl = (InterfaceC4955wl) pair.component1();
            Pair pair2 = TuplesKt.to(interfaceC4955wl.a(), new Pair(interfaceC4955wl, (SignalsConfig.SynapseCollectorConfig) pair.component2()));
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        ArrayList<Bl> arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof Bl) {
                arrayList.add(obj);
            }
        }
        for (Bl bl : arrayList) {
            try {
                String collectorId = bl.f5791a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(collectorId, "collectorId");
                Vl.a(context).a(Vl.c(collectorId), j, false);
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception e3) {
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                String str = "Failed to write lastRunAt for '" + bl.f5791a + "': " + e3.getMessage();
            }
            try {
                String collectorId2 = bl.f5791a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(collectorId2, "collectorId");
                Vl.a(context).a(Vl.b(collectorId2), 0, false);
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                String str2 = "Failed to reset failureCount for '" + bl.f5791a + "': " + e5.getMessage();
            }
            Pair pair3 = (Pair) linkedHashMap.get(bl.f5791a);
            if (pair3 != null) {
                a(context, bl.f5791a, (InterfaceC4955wl) pair3.component1(), (SignalsConfig.SynapseCollectorConfig) pair3.component2());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, SignalsConfig signalsConfig, ContinuationImpl continuationImpl) {
        Hl hl;
        char c2;
        Object objSupervisorScope;
        List list;
        List list2;
        long j;
        Context context2;
        JSONObject jSONObject;
        List list3;
        Object objInvoke;
        long j2;
        List list4;
        Context context3;
        Ul ul;
        Context context4 = context;
        if (continuationImpl instanceof Hl) {
            hl = (Hl) continuationImpl;
            int i = hl.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl.i = i - Integer.MIN_VALUE;
            } else {
                hl = new Hl(this, continuationImpl);
            }
        }
        Object obj = hl.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hl.i;
        if (i2 == 0) {
            c2 = 0;
            ResultKt.throwOnFailure(obj);
            C4928vl c4928vl = new C4928vl();
            Collection collectionValues = ((Al) d.getValue()).f5770a.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayListA = c4928vl.a(context4, signalsConfig, CollectionsKt.toList(collectionValues));
            if (arrayListA.isEmpty()) {
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("errorCode", Boxing.boxShort((short) 2513)));
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("SynapsePushAborted", mapHashMapOf, EnumC4704nm.f6602a);
                return Unit.INSTANCE;
            }
            Kl kl = new Kl(arrayListA, context4, null);
            hl.f5921a = context4;
            hl.b = arrayListA;
            hl.i = 1;
            objSupervisorScope = SupervisorKt.supervisorScope(kl, hl);
            list = arrayListA;
            if (objSupervisorScope != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                long j3 = hl.e;
                jSONObject = hl.d;
                List list5 = hl.c;
                List list6 = hl.b;
                c2 = 0;
                context2 = hl.f5921a;
                ResultKt.throwOnFailure(obj);
                list2 = list5;
                list3 = list6;
                j = j3;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Gl gl = e;
                hl.f5921a = context2;
                hl.b = list3;
                hl.c = list2;
                hl.d = jSONObject;
                hl.e = j;
                hl.f = jElapsedRealtime;
                hl.i = 3;
                objInvoke = gl.invoke(jSONObject, hl);
                if (objInvoke != coroutine_suspended) {
                    j2 = jElapsedRealtime;
                    list4 = list3;
                    obj = objInvoke;
                    context3 = context2;
                    ul = (Ul) obj;
                    if (Intrinsics.areEqual(ul, Tl.f6191a)) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = hl.f;
            j = hl.e;
            jSONObject = hl.d;
            list2 = hl.c;
            List list7 = hl.b;
            context3 = hl.f5921a;
            ResultKt.throwOnFailure(obj);
            c2 = 0;
            list4 = list7;
            ul = (Ul) obj;
            if (Intrinsics.areEqual(ul, Tl.f6191a)) {
                if (!(ul instanceof Sl)) {
                    throw new NoWhenBranchMatchedException();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                Sl sl = (Sl) ul;
                String str = "Synapse payload push failed [" + sl.f6170a + "]. Skipping store update.";
                a(context3, list4, list2, (boolean) c2);
                int i3 = sl.f6170a;
                HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("errorCode", Boxing.boxShort((-32768 > i3 || i3 >= 32768) ? (short) 2515 : (short) i3)), TuplesKt.to("latency", Boxing.boxLong(jElapsedRealtime2)));
                C4589jm c4589jm2 = C4589jm.f6516a;
                C4589jm.b("SynapsePushFailure", mapHashMapOf2, EnumC4704nm.f6602a);
                return Unit.INSTANCE;
            }
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j2;
            b(context3, list4, list2, j);
            a(context3, list4, list2, true);
            Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
            String str2 = "Synapse payload pushed (" + jSONObject.length() + " keys).";
            Pair[] pairArr = new Pair[1];
            pairArr[c2] = TuplesKt.to("latency", Boxing.boxLong(jElapsedRealtime3));
            HashMap mapHashMapOf3 = MapsKt.hashMapOf(pairArr);
            C4589jm c4589jm3 = C4589jm.f6516a;
            C4589jm.b("SynapsePushSuccess", mapHashMapOf3, EnumC4704nm.f6602a);
            Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
            jSONObject.toString();
            return Unit.INSTANCE;
        }
        c2 = 0;
        List list8 = hl.b;
        Context context5 = hl.f5921a;
        ResultKt.throwOnFailure(obj);
        list = list8;
        context4 = context5;
        objSupervisorScope = obj;
        List list9 = (List) objSupervisorScope;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list9) {
            if (obj2 instanceof Cl) {
                arrayList.add(obj2);
            }
        }
        for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
            Cl cl2 = (Cl) it.next();
            Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
            String str3 = "Collector '" + cl2.f5809a + "' failed [" + ((int) cl2.b) + "]: " + cl2.c;
        }
        a(context4, list, list9, jCurrentTimeMillis);
        JSONObject jSONObjectA = Ol.a(list9);
        if (jSONObjectA.length() == 0) {
            Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
            Pair[] pairArr2 = new Pair[1];
            pairArr2[c2] = TuplesKt.to("errorCode", Boxing.boxShort((short) 2514));
            HashMap mapHashMapOf4 = MapsKt.hashMapOf(pairArr2);
            C4589jm c4589jm4 = C4589jm.f6516a;
            C4589jm.b("SynapsePushAborted", mapHashMapOf4, EnumC4704nm.f6602a);
            return Unit.INSTANCE;
        }
        MutableStateFlow mutableStateFlow = g;
        Il il = new Il(null);
        hl.f5921a = context4;
        hl.b = list;
        hl.c = list9;
        hl.d = jSONObjectA;
        hl.e = jCurrentTimeMillis;
        hl.i = 2;
        if (FlowKt.first(mutableStateFlow, il, hl) != coroutine_suspended) {
            list2 = list9;
            j = jCurrentTimeMillis;
            context2 = context4;
            jSONObject = jSONObjectA;
            list3 = list;
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            Gl gl2 = e;
            hl.f5921a = context2;
            hl.b = list3;
            hl.c = list2;
            hl.d = jSONObject;
            hl.e = j;
            hl.f = jElapsedRealtime4;
            hl.i = 3;
            objInvoke = gl2.invoke(jSONObject, hl);
            if (objInvoke != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, InterfaceC4955wl interfaceC4955wl, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig, ContinuationImpl continuationImpl) {
        Fl fl;
        Exception exc;
        long j;
        CancellationException cancellationException;
        Cl cl2;
        El el;
        HashMap mapHashMapOf;
        InterfaceC4955wl interfaceC4955wl2 = interfaceC4955wl;
        if (continuationImpl instanceof Fl) {
            fl = (Fl) continuationImpl;
            int i = fl.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl.e = i - Integer.MIN_VALUE;
            } else {
                fl = new Fl(this, continuationImpl);
            }
        }
        Object objA = fl.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fl.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                fl.f5875a = interfaceC4955wl2;
                fl.b = jElapsedRealtime;
                fl.e = 1;
                objA = interfaceC4955wl2.a(context, synapseCollectorConfig, fl);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jElapsedRealtime;
            } catch (CancellationException e2) {
                cancellationException = e2;
                j = jElapsedRealtime;
                if (!JobKt.isActive(fl.getContext())) {
                }
            } catch (Exception e3) {
                exc = e3;
                j = jElapsedRealtime;
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                String str = "Collector '" + interfaceC4955wl2.a() + "' threw: " + exc.getMessage();
                Lazy lazy = Ba.f5784a;
                Ba.a(new C4570j3(exc));
                cl2 = new Cl(interfaceC4955wl2.a(), (short) 2509, null, exc, 4);
                el = cl2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = fl.b;
            interfaceC4955wl2 = fl.f5875a;
            try {
                ResultKt.throwOnFailure(objA);
            } catch (CancellationException e4) {
                cancellationException = e4;
                if (!JobKt.isActive(fl.getContext())) {
                    Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                    String str2 = "Collector '" + interfaceC4955wl2.a() + "' cancelled: " + cancellationException.getMessage();
                    cl2 = new Cl(interfaceC4955wl2.a(), (short) 2517, null, cancellationException, 4);
                    el = cl2;
                } else {
                    throw cancellationException;
                }
            } catch (Exception e5) {
                exc = e5;
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                String str3 = "Collector '" + interfaceC4955wl2.a() + "' threw: " + exc.getMessage();
                Lazy lazy2 = Ba.f5784a;
                Ba.a(new C4570j3(exc));
                cl2 = new Cl(interfaceC4955wl2.a(), (short) 2509, null, exc, 4);
                el = cl2;
            }
        }
        el = (El) objA;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
        if (el instanceof Bl) {
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("trigger", ((Bl) el).f5791a), TuplesKt.to("latency", Boxing.boxLong(jElapsedRealtime2)));
        } else if (el instanceof Dl) {
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("trigger", ((Dl) el).f5828a), TuplesKt.to("errorCode", Boxing.boxShort((short) 2506)), TuplesKt.to("latency", Boxing.boxLong(jElapsedRealtime2)));
        } else if (el instanceof Cl) {
            Cl cl3 = (Cl) el;
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("trigger", cl3.f5809a), TuplesKt.to("errorCode", Boxing.boxShort(cl3.b)), TuplesKt.to("latency", Boxing.boxLong(jElapsedRealtime2)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("SynapseCollectorCompleted", mapHashMapOf, EnumC4704nm.f6602a);
        return el;
    }

    public static final InterfaceC4955wl a(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC4955wl) it.getFirst();
    }

    public static final boolean a(Set set, InterfaceC4955wl it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it.a());
    }

    public static void a(Context context, String str, InterfaceC4955wl interfaceC4955wl, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig) {
        try {
            String strA = interfaceC4955wl.a(synapseCollectorConfig);
            if (strA != null) {
                Vl.a(context, str, strA);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
            String str2 = "Failed to write fingerprint for '" + str + "': " + e3.getMessage();
        }
    }

    public static final Al a() {
        Al al = new Al();
        al.a(new C4382cb());
        al.a(new H1());
        return al;
    }

    public static void a(Context context, List list, List list2, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof Bl) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Bl) it.next()).f5791a);
        }
        final Set set = CollectionsKt.toSet(arrayList2);
        for (InterfaceC4955wl interfaceC4955wl : SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(list), new Function1() { // from class: com.inmobi.media.Ml$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Ml.a((Pair) obj2);
            }
        }), new Function1() { // from class: com.inmobi.media.Ml$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(Ml.a(set, (InterfaceC4955wl) obj2));
            }
        })) {
            if (z) {
                try {
                    interfaceC4955wl.a(context);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                    String str = "Push callback failed for '" + interfaceC4955wl.a() + "': " + e3.getMessage();
                }
            } else {
                interfaceC4955wl.b(context);
            }
        }
    }

    public static void a(Context context, List list, List list2, long j) {
        Iterator it;
        LinkedHashMap linkedHashMap;
        String str;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            InterfaceC4955wl interfaceC4955wl = (InterfaceC4955wl) pair.component1();
            Pair pair2 = TuplesKt.to(interfaceC4955wl.a(), new Pair(interfaceC4955wl, (SignalsConfig.SynapseCollectorConfig) pair.component2()));
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            El el = (El) it3.next();
            if (el instanceof Dl) {
                try {
                    String collectorId = ((Dl) el).f5828a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(collectorId, "collectorId");
                    Vl.a(context).a(Vl.c(collectorId), j, false);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                    String str2 = "Failed to write lastRunAt for '" + ((Dl) el).f5828a + "': " + e3.getMessage();
                }
                try {
                    String collectorId2 = ((Dl) el).f5828a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(collectorId2, "collectorId");
                    Vl.a(context).a(Vl.b(collectorId2), 0, false);
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception e5) {
                    Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                    String str3 = "Failed to reset failureCount for '" + ((Dl) el).f5828a + "': " + e5.getMessage();
                }
                Dl dl = (Dl) el;
                Pair pair3 = (Pair) linkedHashMap2.get(dl.f5828a);
                if (pair3 != null) {
                    a(context, dl.f5828a, (InterfaceC4955wl) pair3.component1(), (SignalsConfig.SynapseCollectorConfig) pair3.component2());
                }
            } else {
                if (el instanceof Cl) {
                    Cl cl2 = (Cl) el;
                    Pair pair4 = (Pair) linkedHashMap2.get(cl2.f5809a);
                    SignalsConfig.SynapseCollectorConfig synapseCollectorConfig = pair4 != null ? (SignalsConfig.SynapseCollectorConfig) pair4.getSecond() : null;
                    int maxRetries = synapseCollectorConfig != null ? synapseCollectorConfig.getMaxRetries() : 0;
                    boolean disableOnMaxRetries = synapseCollectorConfig != null ? synapseCollectorConfig.getDisableOnMaxRetries() : false;
                    try {
                        try {
                            String collectorId3 = ((Cl) el).f5809a;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(collectorId3, "collectorId");
                            Db dbA = Vl.a(context);
                            String key = Vl.b(collectorId3);
                            boolean z = disableOnMaxRetries;
                            Intrinsics.checkNotNullParameter(key, "key");
                            SharedPreferences sharedPreferences = dbA.f5821a;
                            it = it3;
                            LinkedHashMap linkedHashMap3 = linkedHashMap2;
                            try {
                                int i = ((int) sharedPreferences.getLong(key, 0L)) + 1;
                                String collectorId4 = ((Cl) el).f5809a;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(collectorId4, "collectorId");
                                str = "': ";
                                linkedHashMap = linkedHashMap3;
                                try {
                                    Vl.a(context).a(Vl.b(collectorId4), i, false);
                                    if (maxRetries > 0 && i >= maxRetries && !z) {
                                        String collectorId5 = ((Cl) el).f5809a;
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Intrinsics.checkNotNullParameter(collectorId5, "collectorId");
                                        Vl.a(context).a(Vl.c(collectorId5), j, false);
                                        String collectorId6 = ((Cl) el).f5809a;
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Intrinsics.checkNotNullParameter(collectorId6, "collectorId");
                                        Vl.a(context).a(Vl.b(collectorId6), 0, false);
                                        Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                                        String str4 = "Collector '" + ((Cl) el).f5809a + "' hit max retries — rate-limited.";
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                                    String str5 = "Failed to update failureCount for '" + cl2.f5809a + str + e.getMessage();
                                }
                            } catch (Exception e7) {
                                e = e7;
                                str = "': ";
                                linkedHashMap = linkedHashMap3;
                            }
                        } catch (CancellationException e8) {
                            throw e8;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        it = it3;
                        linkedHashMap = linkedHashMap2;
                        str = "': ";
                    }
                } else {
                    it = it3;
                    linkedHashMap = linkedHashMap2;
                    if (!(el instanceof Bl)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                it3 = it;
                linkedHashMap2 = linkedHashMap;
            }
        }
    }
}
