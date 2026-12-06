package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4530hi {
    public static Rh d;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(C4530hi.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0)), Reflection.property1(new PropertyReference1Impl(C4530hi.class, "impressionDepth", "getImpressionDepth()Lorg/json/JSONObject;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4530hi f6473a = new C4530hi();
    public static final List c = CollectionsKt.listOf((Object[]) new String[]{"ban", "int", "rew", "nat"});
    public static final C4344b2 e = new C4344b2(new JSONObject(), new Function0() { // from class: com.inmobi.media.hi$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4530hi.a();
        }
    }, true, true);
    public static final C4344b2 f = new C4344b2(new JSONObject(), new Function0() { // from class: com.inmobi.media.hi$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4530hi.g();
        }
    }, true, true);
    public static volatile JSONObject g = new JSONObject();
    public static final Object h = new Object();
    public static final Mutex i = MutexKt.Mutex$default(false, 1, null);
    public static final AtomicBoolean j = new AtomicBoolean(false);

    public static final void a(C4530hi c4530hi) {
        c4530hi.getClass();
        synchronized (h) {
            JSONArray jSONArrayOptJSONArray = g.optJSONArray("a_s_dep");
            JSONObject jSONObject = new JSONObject();
            if (jSONArrayOptJSONArray != null) {
                jSONObject.put("a_s_dep", jSONArrayOptJSONArray);
            }
            g = jSONObject;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final JSONObject b(C4530hi c4530hi) throws JSONException {
        c4530hi.getClass();
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = f6473a.c().keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            if (StringsKt.startsWith$default(next, "obj_", false, 2, (Object) null) || StringsKt.startsWith$default(next, "auto_", false, 2, (Object) null) || StringsKt.startsWith$default(next, "dir_", false, 2, (Object) null)) {
                jSONObject.put(next, f6473a.c().opt(next));
            }
        }
        return jSONObject;
    }

    public static final Object c(C4530hi c4530hi, Map map, SignalsConfig.PublisherConfig publisherConfig, C4444ei c4444ei) throws JSONException {
        c4530hi.getClass();
        if (!publisherConfig.getObj().getEnabled()) {
            Kc.a((byte) 1, "PubSignals", "Object signals are disabled by InMobi");
            return Unit.INSTANCE;
        }
        int count = publisherConfig.getObj().getCount();
        Triple tripleB = AbstractC4557ii.b(map, publisherConfig);
        String str = (String) tripleB.component1();
        JSONObject jSONObject = (JSONObject) tripleB.component2();
        String str2 = (String) tripleB.component3();
        if (jSONObject == null) {
            return Unit.INSTANCE;
        }
        c4530hi.b(str2, "o_i_dep");
        c(str2, "o_s_dep");
        Object objA = c4530hi.a(AbstractC4557ii.a(c4530hi.c(), str, jSONObject, count), c4444ei);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static SignalsConfig.PublisherConfig d() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getPublisher();
    }

    public static final JSONObject g() {
        f6473a.getClass();
        Context context = AbstractC4674mk.f6581a;
        JSONObject jSONObject = null;
        if (context != null) {
            if (d == null) {
                d = new Rh(context, "pub_signals_store");
            }
            Rh rh = d;
            if (rh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                rh = null;
            }
            String strA = rh.a("imp_depth");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final LinkedHashMap e() {
        JSONObject jSONObjectC = c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeysAnd = d().getObj().getAllowedKeysAnd();
        Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeys = d().getAuto().getAllowedKeys();
        List<String> list = c;
        SignalsConfig.PublisherConfig publisherConfigD = d();
        for (String str : list) {
            AbstractC4557ii.a(AbstractC4557ii.a(AbstractC4557ii.a(linkedHashMap, jSONObjectC, "obj_", str, AbstractC4557ii.c(allowedKeysAnd)), jSONObjectC, "auto_", str, AbstractC4557ii.c(allowedKeys)), jSONObjectC, "dir_", str, publisherConfigD.getDirect().getAllowedKeys());
        }
        return linkedHashMap;
    }

    public final JSONObject f() {
        JSONObject jSONObjectC = c();
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = jSONObjectC.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            if (!StringsKt.startsWith$default(next, "obj_", false, 2, (Object) null) && !StringsKt.startsWith$default(next, "auto_", false, 2, (Object) null) && !StringsKt.startsWith$default(next, "dir_", false, 2, (Object) null)) {
                jSONObject.put(next, jSONObjectC.opt(next));
            }
        }
        for (String str : c) {
            f6473a.getClass();
            if (d().getObj().getEnabled()) {
                Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeysAnd = d().getObj().getAllowedKeysAnd();
                ArrayList arrayList = new ArrayList(allowedKeysAnd.size());
                Iterator<Map.Entry<String, SignalsConfig.PublisherConfig.KeyData>> it = allowedKeysAnd.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue().getName());
                }
                AbstractC4557ii.a(jSONObject, jSONObjectC, str, "obj_", CollectionsKt.toSet(arrayList));
            }
            f6473a.getClass();
            if (d().getAuto().getEnabled()) {
                Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeys = d().getAuto().getAllowedKeys();
                ArrayList arrayList2 = new ArrayList(allowedKeys.size());
                Iterator<Map.Entry<String, SignalsConfig.PublisherConfig.KeyData>> it2 = allowedKeys.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().getValue().getName());
                }
                AbstractC4557ii.a(jSONObject, jSONObjectC, str, "auto_", CollectionsKt.toSet(arrayList2));
            }
            f6473a.getClass();
            if (d().getDirect().getEnabled()) {
                AbstractC4557ii.a(jSONObject, jSONObjectC, str, "dir_", d().getDirect().getAllowedKeys().keySet());
            }
        }
        Boolean boolValueOf = Boolean.valueOf(d().getObj().getDepth().getEnabled());
        C4344b2 c4344b2 = f;
        KProperty[] kPropertyArr = b;
        for (Triple triple : CollectionsKt.listOf((Object[]) new Triple[]{new Triple(boolValueOf, "o_i_dep", (JSONObject) c4344b2.getValue(this, kPropertyArr[1])), new Triple(Boolean.valueOf(d().getDirect().getDepth().getEnabled()), "d_i_dep", (JSONObject) c4344b2.getValue(this, kPropertyArr[1])), new Triple(Boolean.valueOf(d().getAuto().getDepth().getEnabled()), "a_i_dep", (JSONObject) c4344b2.getValue(this, kPropertyArr[1])), new Triple(Boolean.valueOf(d().getObj().getDepth().getSessionEnabled()), "o_s_dep", g), new Triple(Boolean.valueOf(d().getDirect().getDepth().getSessionEnabled()), "d_s_dep", g), new Triple(Boolean.valueOf(d().getAuto().getDepth().getSessionEnabled()), "a_s_dep", g)})) {
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            String str2 = (String) triple.component2();
            JSONObject jSONObject2 = (JSONObject) triple.component3();
            if (zBooleanValue) {
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str2);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = AbstractC4557ii.a();
                }
                jSONObject.put(str2, jSONArrayOptJSONArray);
            }
        }
        String str3 = "Publisher signals JSON: " + jSONObject;
        return jSONObject;
    }

    public static final Object a(C4530hi c4530hi, Map map, SignalsConfig.PublisherConfig publisherConfig, C4444ei c4444ei) throws JSONException {
        c4530hi.getClass();
        if (!publisherConfig.getAuto().getEnabled()) {
            return Unit.INSTANCE;
        }
        int count = publisherConfig.getAuto().getCount();
        Triple tripleA = AbstractC4557ii.a(map, publisherConfig);
        String str = (String) tripleA.component1();
        JSONObject jSONObject = (JSONObject) tripleA.component2();
        String str2 = (String) tripleA.component3();
        if (jSONObject == null) {
            return Unit.INSTANCE;
        }
        c4530hi.b(str2, "a_i_dep");
        c(str2, "a_s_dep");
        Object objA = c4530hi.a(AbstractC4557ii.a(c4530hi.c(), str, jSONObject, count), c4444ei);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static final void c(C4530hi c4530hi) {
        c4530hi.getClass();
        try {
            synchronized (h) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("d_s_dep", AbstractC4557ii.a());
                jSONObject.put("o_s_dep", AbstractC4557ii.a());
                jSONObject.put("a_s_dep", AbstractC4557ii.a());
                g = jSONObject;
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e2) {
            Lazy lazy = Ba.f5784a;
            U9.a(e2);
        }
    }

    public static final JSONObject a() {
        C4530hi c4530hi = f6473a;
        c4530hi.getClass();
        Context context = AbstractC4674mk.f6581a;
        JSONObject jSONObject = null;
        if (context != null) {
            c4530hi.getClass();
            if (d == null) {
                d = new Rh(context, "pub_signals_store");
            }
            Rh rh = d;
            if (rh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                rh = null;
            }
            String strA = rh.a("saved_signals");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static void a(Map signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        try {
            SignalsConfig.PublisherConfig publisherConfigD = d();
            Map map = AbstractC4557ii.f6493a;
            Intrinsics.checkNotNullParameter(publisherConfigD, "<this>");
            if (!publisherConfigD.getEnableMCO() && !publisherConfigD.getEnableAB()) {
                Kc.a((byte) 1, "PubSignals", "Publisher signals are disabled from InMobi");
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.f, null, null, new C4444ei(signals, publisherConfigD, null), 3, null);
        } catch (Exception e2) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e2));
            Kc.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to an Internal Error.");
        }
    }

    public final JSONObject c() {
        return (JSONObject) e.getValue(this, b[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(String adFormat, String key) {
        int i2;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(key, "key");
        int iHashCode = adFormat.hashCode();
        if (iHashCode != 97295) {
            if (iHashCode != 104431) {
                if (iHashCode != 108833) {
                    i2 = (iHashCode == 112804 && adFormat.equals("rew")) ? 2 : -1;
                } else if (adFormat.equals("nat")) {
                    i2 = 3;
                }
            } else if (adFormat.equals("int")) {
                i2 = 1;
            }
        } else if (adFormat.equals("ban")) {
            i2 = 0;
        }
        if (i2 == -1) {
            return;
        }
        synchronized (h) {
            JSONObject jSONObject = new JSONObject(g.toString());
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = AbstractC4557ii.a();
            }
            jSONArrayOptJSONArray.put(i2, jSONArrayOptJSONArray.optInt(i2, 0) + 1);
            jSONObject.put(key, jSONArrayOptJSONArray);
            g = jSONObject;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final Object b(C4530hi c4530hi, Map map, SignalsConfig.PublisherConfig publisherConfig, C4444ei c4444ei) throws JSONException {
        c4530hi.getClass();
        if (!publisherConfig.getDirect().getEnabled()) {
            Kc.a((byte) 1, "PubSignals", "Direct signals are disabled by InMobi");
            return Unit.INSTANCE;
        }
        int count = publisherConfig.getDirect().getCount();
        Triple tripleC = AbstractC4557ii.c(map, publisherConfig);
        String str = (String) tripleC.component1();
        JSONObject jSONObject = (JSONObject) tripleC.component2();
        String str2 = (String) tripleC.component3();
        if (jSONObject == null) {
            return Unit.INSTANCE;
        }
        c4530hi.b(str2, "d_i_dep");
        c(str2, "d_s_dep");
        Object objA = c4530hi.a(AbstractC4557ii.a(c4530hi.c(), str, jSONObject, count), c4444ei);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static void b() {
        final String str = "a_i_dep";
        Rh rh = null;
        try {
            Rh rh2 = d;
            if (rh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                rh2 = null;
            }
            String strA = rh2.a("imp_depth");
            if (strA != null) {
                JSONObject jSONObject = new JSONObject(strA);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                Iterator it = SequencesKt.toList(SequencesKt.filterNot(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.inmobi.media.hi$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C4530hi.a(str, (String) obj));
                    }
                })).iterator();
                while (it.hasNext()) {
                    jSONObject.remove((String) it.next());
                }
                Rh rh3 = d;
                if (rh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                    rh3 = null;
                }
                String value = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(value, "toString(...)");
                rh3.getClass();
                Intrinsics.checkNotNullParameter("imp_depth", "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Db db = rh3.f6142a;
                ConcurrentHashMap concurrentHashMap = Db.b;
                db.a("imp_depth", value, false);
            }
        } catch (Exception unused) {
            Rh rh4 = d;
            if (rh4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
            } else {
                rh = rh4;
            }
            rh.getClass();
            Intrinsics.checkNotNullParameter("imp_depth", "key");
            rh.f6142a.a("imp_depth");
        }
    }

    public static final boolean a(String str, String str2) {
        return Intrinsics.areEqual(str2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JSONObject jSONObject, ContinuationImpl continuationImpl) {
        C4473fi c4473fi;
        JSONObject jSONObject2;
        Mutex mutex;
        if (continuationImpl instanceof C4473fi) {
            c4473fi = (C4473fi) continuationImpl;
            int i2 = c4473fi.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4473fi.e = i2 - Integer.MIN_VALUE;
            } else {
                c4473fi = new C4473fi(this, continuationImpl);
            }
        }
        Object obj = c4473fi.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4473fi.e;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = AbstractC4674mk.f6581a;
                if (context != null) {
                    f6473a.getClass();
                    if (d == null) {
                        d = new Rh(context, "pub_signals_store");
                    }
                    Mutex mutex2 = i;
                    c4473fi.f6435a = jSONObject;
                    c4473fi.b = mutex2;
                    c4473fi.e = 1;
                    if (mutex2.lock(null, c4473fi) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jSONObject2 = jSONObject;
                    mutex = mutex2;
                }
                return Unit.INSTANCE;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c4473fi.b;
            jSONObject2 = c4473fi.f6435a;
            ResultKt.throwOnFailure(obj);
            Rh rh = d;
            if (rh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                rh = null;
            }
            String value = jSONObject2.toString();
            Intrinsics.checkNotNullExpressionValue(value, "toString(...)");
            rh.getClass();
            Intrinsics.checkNotNullParameter("saved_signals", "key");
            Intrinsics.checkNotNullParameter(value, "value");
            rh.f6142a.a("saved_signals", value, true);
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            C4344b2 c4344b2 = e;
            c4344b2.c = c4344b2.f6347a.invoke();
            Kc.a((byte) 2, "PubSignals", "Publisher Signals saved successfully.");
            String str = "Signals saved: " + jSONObject2;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String adFormat, String key) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(key, "key");
        C4344b2 c4344b2 = f;
        c4344b2.c = c4344b2.f6347a.invoke();
        JSONObject jSONObject = (JSONObject) c4344b2.getValue(this, b[1]);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = AbstractC4557ii.a();
        }
        int iHashCode = adFormat.hashCode();
        if (iHashCode != 97295) {
            if (iHashCode != 104431) {
                if (iHashCode != 108833) {
                    i2 = (iHashCode == 112804 && adFormat.equals("rew")) ? 2 : -1;
                } else if (adFormat.equals("nat")) {
                    i2 = 3;
                }
            } else if (adFormat.equals("int")) {
                i2 = 1;
            }
        } else if (adFormat.equals("ban")) {
            i2 = 0;
        }
        if (i2 != -1) {
            jSONArrayOptJSONArray.put(i2, jSONArrayOptJSONArray.optInt(i2, 0) + 1);
            a(jSONObject, key, jSONArrayOptJSONArray);
        }
    }

    public static void a(JSONObject jSONObject, String key, JSONArray value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        jSONObject.put(key, value);
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            f6473a.getClass();
            if (d == null) {
                d = new Rh(context, "pub_signals_store");
            }
            String str = "Saving impression depth array: " + jSONObject;
            Rh rh = d;
            if (rh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                rh = null;
            }
            String value2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(value2, "toString(...)");
            rh.getClass();
            Intrinsics.checkNotNullParameter("imp_depth", "key");
            Intrinsics.checkNotNullParameter(value2, "value");
            Db db = rh.f6142a;
            ConcurrentHashMap concurrentHashMap = Db.b;
            db.a("imp_depth", value2, false);
            C4344b2 c4344b2 = f;
            c4344b2.c = c4344b2.f6347a.invoke();
        }
    }
}
