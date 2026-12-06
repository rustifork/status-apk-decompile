package com.inmobi.media;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4557ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f6493a = MapsKt.mapOf(TuplesKt.to("revenue", "getRevenue"), TuplesKt.to("revenue_precision", "getRevenuePrecision"), TuplesKt.to("network_name", "getNetworkName"), TuplesKt.to("dsp_name", "getDspName"), TuplesKt.to("max_ad_unit_id", "getAdUnitId"), TuplesKt.to("network_placement", "getNetworkPlacement"));
    public static final Map b = MapsKt.mapOf(TuplesKt.to("BANNER", "ban"), TuplesKt.to("MREC", "ban"), TuplesKt.to("LEADER", "ban"), TuplesKt.to("INTER", "int"), TuplesKt.to("REWARDED", "rew"), TuplesKt.to("REWARDED_INTER", "rew"), TuplesKt.to("NATIVE", "nat"));

    public static final JSONObject a(JSONObject jSONObject, String prefix, int i) throws JSONException {
        String str;
        String str2;
        int i2 = i;
        String str3 = "<this>";
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (i2 <= 0) {
            String str4 = "No expiry set for " + prefix + " signals";
            return jSONObject;
        }
        int i3 = 4;
        int i4 = 0;
        String[] strArr = {"ban", "int", "rew", "nat"};
        int i5 = 0;
        while (i5 < i3) {
            String str5 = prefix + strArr[i5];
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str5);
            if (jSONArrayOptJSONArray == null) {
                str = str3;
            } else {
                JSONArray jSONArray = new JSONArray();
                String tsKey = b(prefix);
                long jCurrentTimeMillis = System.currentTimeMillis() - (((long) i2) * 1000);
                int length = jSONArrayOptJSONArray.length();
                int i6 = i4;
                while (i6 < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i6);
                    if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has(tsKey)) {
                        str2 = str3;
                    } else {
                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, str3);
                        Intrinsics.checkNotNullParameter(tsKey, "tsKey");
                        str2 = str3;
                        if (jSONObjectOptJSONObject.optLong(tsKey, 0L) >= jCurrentTimeMillis) {
                            jSONArray.put(jSONObjectOptJSONObject);
                        } else {
                            String str6 = "Expired object removed: " + prefix + ", format - " + str5;
                        }
                    }
                    i6++;
                    str3 = str2;
                }
                str = str3;
                jSONObject.put(str5, jSONArray);
            }
            i5++;
            i2 = i;
            str3 = str;
            i3 = 4;
            i4 = 0;
        }
        return jSONObject;
    }

    public static final Pair b(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (StringsKt.startsWith$default(str, "obj_", false, 2, (Object) null) || StringsKt.startsWith$default(str, "auto_", false, 2, (Object) null) || StringsKt.startsWith$default(str, "dir_", false, 2, (Object) null)) {
                linkedHashMap2.put(str, value);
            } else {
                linkedHashMap.put(str, value);
            }
        }
        return new Pair(linkedHashMap, linkedHashMap2);
    }

    public static final LinkedHashMap c(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            SignalsConfig.PublisherConfig.KeyData keyData = (SignalsConfig.PublisherConfig.KeyData) ((Map.Entry) it.next()).getValue();
            linkedHashMap.put(keyData.getName(), keyData.getType());
        }
        return linkedHashMap;
    }

    public static final LinkedHashMap d(Map map, SignalsConfig.PublisherConfig config) {
        Object objA;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(map);
        for (Map.Entry<String, String> entry : config.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Object obj = map.get(key);
            if (obj != null && (objA = a(obj, value)) != null) {
                linkedHashMap2.remove(key);
                linkedHashMap.put(key, objA);
            }
        }
        for (Map.Entry<String, String> entry2 : config.getAdSpecificKeys().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            String str = key2 + "_ban";
            String str2 = key2 + "_int";
            String str3 = key2 + "_rew";
            String str4 = key2 + "_nat";
            Object obj2 = map.get(str);
            Object objA2 = obj2 != null ? a(obj2, value2) : null;
            Object obj3 = map.get(str2);
            Object objA3 = obj3 != null ? a(obj3, value2) : null;
            Object obj4 = map.get(str3);
            Object objA4 = obj4 != null ? a(obj4, value2) : null;
            Object obj5 = map.get(str4);
            Object objA5 = obj5 != null ? a(obj5, value2) : null;
            if (objA2 != null || objA3 != null || objA4 != null || objA5 != null) {
                if (objA2 != null) {
                    linkedHashMap2.remove(str);
                }
                if (objA3 != null) {
                    linkedHashMap2.remove(str2);
                }
                if (objA4 != null) {
                    linkedHashMap2.remove(str3);
                }
                if (objA5 != null) {
                    linkedHashMap2.remove(str4);
                }
                JSONArray jSONArray = new JSONArray();
                if (objA2 == null) {
                    objA2 = a(value2);
                }
                JSONArray jSONArrayPut = jSONArray.put(objA2);
                if (objA3 == null) {
                    objA3 = a(value2);
                }
                JSONArray jSONArrayPut2 = jSONArrayPut.put(objA3);
                if (objA4 == null) {
                    objA4 = a(value2);
                }
                JSONArray jSONArrayPut3 = jSONArrayPut2.put(objA4);
                if (objA5 == null) {
                    objA5 = a(value2);
                }
                linkedHashMap.put(key2, jSONArrayPut3.put(objA5));
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            Kc.a((byte) 1, "PubSignalsUtils", "Publisher Signal, " + ((String) entry3.getKey()) + com.amazon.a.a.o.b.f.b + entry3.getValue() + " Not supported");
        }
        return linkedHashMap;
    }

    public static final Triple c(Map map, SignalsConfig.PublisherConfig config) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map.get("dir_type");
        String str = obj instanceof String ? (String) obj : null;
        Map map2 = b;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map2.get(str);
        if (str2 == null) {
            Kc.a((byte) 1, "PubSignalsUtils", "Missing or invalid dir_type for Publisher signals");
            return new Triple("", null, "");
        }
        Triple tripleA = a(map, config.getDirect().getAllowedKeys(), config.getDirect().getPrecision(), config.getDirect().getStrLen());
        JSONObject jSONObject = (JSONObject) tripleA.component1();
        List list = (List) tripleA.component2();
        List list2 = (List) tripleA.component3();
        jSONObject.put(b("dir_"), System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!Intrinsics.areEqual((String) obj2, "dir_type")) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Kc.a((byte) 1, "PubSignalsUtils", "Publisher signal: " + ((String) it.next()) + " not supported");
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Kc.a((byte) 1, "PubSignalsUtils", "Publisher signal: " + ((String) it2.next()) + " invalid type");
        }
        String str3 = "dir_" + str2;
        linkedHashMap.put(str3, jSONObject);
        return new Triple(str3, jSONObject, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Triple b(Map map, SignalsConfig.PublisherConfig config) {
        Object obj;
        boolean zA;
        String str;
        Object objInvoke;
        Class<?> cls;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (map.containsKey("obj_max") && (obj = map.get("obj_max")) != null) {
            Intrinsics.checkNotNullParameter(obj, "<this>");
            Class<?> cls2 = obj.getClass();
            try {
                ClassLoader classLoader = cls2.getClassLoader();
                if (classLoader == null) {
                    classLoader = ClassLoader.getSystemClassLoader();
                }
                cls = Class.forName("com.applovin.mediation.MaxAd", false, classLoader);
            } catch (Throwable unused) {
            }
            if (!cls.isInstance(obj)) {
                if (!cls.isAssignableFrom(cls2)) {
                    zA = a(cls2);
                }
                if (zA) {
                    Object obj2 = map.get("obj_max");
                    Intrinsics.checkNotNull(obj2);
                    Intrinsics.checkNotNullParameter(obj2, "<this>");
                    try {
                        Object objInvoke2 = obj2.getClass().getMethod("getFormat", new Class[0]).invoke(obj2, new Object[0]);
                        if (objInvoke2 != null) {
                            Object objInvoke3 = objInvoke2.getClass().getMethod("getLabel", new Class[0]).invoke(objInvoke2, new Object[0]);
                            String str2 = objInvoke3 instanceof String ? (String) objInvoke3 : null;
                            Map map2 = b;
                            if (str2 == null) {
                                str2 = "";
                            }
                            str = (String) map2.get(str2);
                        }
                    } catch (Exception unused2) {
                        str = null;
                    }
                    if (str == null) {
                        Kc.a((byte) 1, "PubSignalsUtils", "Missing or invalid format for MaxAd object: " + obj2);
                        return new Triple("", null, "");
                    }
                    Intrinsics.checkNotNullParameter(obj2, "<this>");
                    Intrinsics.checkNotNullParameter(config, "config");
                    JSONObject jSONObject = new JSONObject();
                    Class<?> cls3 = obj2.getClass();
                    for (Map.Entry<String, SignalsConfig.PublisherConfig.KeyData> entry : config.getObj().getAllowedKeysAnd().entrySet()) {
                        String key = entry.getKey();
                        SignalsConfig.PublisherConfig.KeyData value = entry.getValue();
                        String str3 = (String) f6493a.get(key);
                        if (str3 != null) {
                            try {
                                objInvoke = cls3.getMethod(str3, new Class[0]).invoke(obj2, new Object[0]);
                            } catch (Exception unused3) {
                                objInvoke = null;
                            }
                            if (objInvoke != null) {
                                String name = value.getName();
                                Object objA = a(objInvoke, value.getType(), config.getObj().getPrecision(), config.getObj().getStrLen());
                                if (objA == null) {
                                    objA = a(value.getType());
                                }
                                jSONObject.put(name, objA);
                            } else {
                                jSONObject.put(value.getName(), a(value.getType()));
                            }
                        }
                    }
                    jSONObject.put(b("obj_"), System.currentTimeMillis());
                    return new Triple("obj_" + str, jSONObject, str);
                }
            }
            zA = true;
            if (zA) {
            }
        }
        Kc.a((byte) 1, "PubSignalsUtils", "Missing or invalid obj_max for obj signal: " + map);
        return new Triple("", null, "");
    }

    public static final ArrayList a(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static final Triple a(Map map, SignalsConfig.PublisherConfig config) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Object obj = map.get("auto_type");
        String str = obj instanceof String ? (String) obj : null;
        Map map2 = b;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map2.get(str);
        if (str2 == null) {
            String str3 = "Missing or invalid auto_type for auto signal: " + map;
            return new Triple("", null, "");
        }
        JSONObject jSONObject = (JSONObject) a(map, c(config.getAuto().getAllowedKeys()), config.getAuto().getPrecision(), config.getAuto().getStrLen()).component1();
        jSONObject.put(b("auto_"), System.currentTimeMillis());
        return new Triple("auto_" + str2, jSONObject, str2);
    }

    public static final boolean a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter("com.applovin.mediation.MaxAd", "targetFqcn");
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        for (Class<?> cls2 : interfaces) {
            if (Intrinsics.areEqual(cls2.getName(), "com.applovin.mediation.MaxAd")) {
                return true;
            }
            Intrinsics.checkNotNull(cls2);
            if (a(cls2)) {
                return true;
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null) {
            return false;
        }
        return a(superclass);
    }

    public static final Triple a(Map map, Map keys, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        JSONObject jSONObject = new JSONObject();
        Map mutableMap = MapsKt.toMutableMap(map);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : keys.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Object obj = map.get(str);
            if (obj != null) {
                Object objA = a(obj, str2, i, i2);
                if (objA != null) {
                    jSONObject.put(str, objA);
                    mutableMap.remove(str);
                } else {
                    jSONObject.put(str, a(str2));
                    arrayList.add(str);
                }
            }
        }
        return new Triple(jSONObject, CollectionsKt.toList(mutableMap.keySet()), arrayList);
    }

    public static final JSONObject b(JSONObject jSONObject, SignalsConfig.PublisherConfig config) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (jSONObject.toString().length() <= config.getPayloadSize()) {
            return jSONObject;
        }
        Kc.a((byte) 1, "PubSignalsUtils", "Publisher Signal payload size exceeded.");
        Lazy lazy = Ba.f5784a;
        Ba.a(new C4570j3(new IllegalStateException("Publisher signals size exceeds the limit")));
        return null;
    }

    public static final String b(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (Intrinsics.areEqual(prefix, "auto_")) {
            return "auto_sts";
        }
        return Intrinsics.areEqual(prefix, "obj_") ? "obj_ts" : "dir_ts";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object a(Object obj, String type, int i, int i2) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1881759115:
                if (type.equals("stringf") && (obj instanceof String)) {
                    return (String) obj;
                }
                return null;
            case -1325958191:
                if (type.equals("double")) {
                    Number number = obj instanceof Number ? (Number) obj : null;
                    if (number == null) {
                        return null;
                    }
                    double dDoubleValue = number.doubleValue();
                    if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                        int iCoerceIn = RangesKt.coerceIn(i, 0, 15);
                        if (iCoerceIn == 0) {
                            dDoubleValue = dDoubleValue > 0.0d ? Math.floor(dDoubleValue) : Math.ceil(dDoubleValue);
                        } else {
                            dDoubleValue = BigDecimal.valueOf(dDoubleValue).movePointRight(iCoerceIn).setScale(0, RoundingMode.DOWN).movePointLeft(iCoerceIn).doubleValue();
                        }
                    }
                    return Double.valueOf(dDoubleValue);
                }
                return null;
            case -891985903:
                if (type.equals(TypedValues.Custom.S_STRING)) {
                    String value = obj instanceof String ? (String) obj : null;
                    if (value == null) {
                        return null;
                    }
                    Intrinsics.checkNotNullParameter(value, "value");
                    if (value.length() <= i2) {
                        return value;
                    }
                    String strSubstring = value.substring(0, i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return null;
            case 104431:
                if (type.equals("int")) {
                    Number number2 = obj instanceof Number ? (Number) obj : null;
                    if (number2 != null) {
                        return Integer.valueOf(number2.intValue());
                    }
                    return null;
                }
                return null;
            case 3029738:
                if (type.equals("bool") && (obj instanceof Boolean)) {
                    return (Boolean) obj;
                }
                return null;
            case 3327612:
                if (type.equals("long")) {
                    Number number3 = obj instanceof Number ? (Number) obj : null;
                    if (number3 != null) {
                        return Long.valueOf(number3.longValue());
                    }
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    public static final JSONObject a(JSONObject jSONObject, String key, JSONObject newObj, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        jSONArrayOptJSONArray.put(newObj);
        while (true) {
            Intrinsics.checkNotNullParameter(jSONArrayOptJSONArray, "<this>");
            if (jSONArrayOptJSONArray.length() > i) {
                jSONArrayOptJSONArray.remove(0);
            } else {
                jSONObject.put(key, jSONArrayOptJSONArray);
                return jSONObject;
            }
        }
    }

    public static final void a(JSONObject jSONObject, JSONObject cachedJson, String formatKey, String prefix, Set allowedKeys) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(cachedJson, "cachedJson");
        Intrinsics.checkNotNullParameter(formatKey, "formatKey");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(allowedKeys, "allowedKeys");
        JSONArray jSONArrayOptJSONArray = cachedJson.optJSONArray(prefix + formatKey);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        Iterator it = allowedKeys.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            JSONArray jSONArray = new JSONArray();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    Object objOpt = jSONObjectOptJSONObject.opt(str);
                    if (objOpt == null) {
                        objOpt = "-1";
                    }
                    jSONArray.put(objOpt);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            jSONObject.put(str, jSONArrayOptJSONArray2.put(jSONArray));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0113 A[PHI: r18
      0x0113: PHI (r18v10 org.json.JSONArray) = (r18v8 org.json.JSONArray), (r18v11 org.json.JSONArray) binds: [B:37:0x0110, B:30:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map a(Map map, JSONObject cachedJson, String prefix, String format, Map configKeys) {
        JSONArray jSONArray;
        LinkedHashMap linkedHashMap;
        JSONArray jSONArray2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cachedJson, "cachedJson");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(configKeys, "configKeys");
        Map mutableMap = MapsKt.toMutableMap(configKeys);
        mutableMap.put(b(prefix), "long");
        JSONArray jSONArrayOptJSONArray = cachedJson.optJSONArray(prefix + format);
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((IntIterator) it).nextInt());
                if (jSONObjectOptJSONObject != null) {
                    Sequence sequenceAsSequence = CollectionsKt.asSequence(mutableMap.keySet());
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj : sequenceAsSequence) {
                        String str = (String) obj;
                        String str2 = (String) configKeys.get(str);
                        Object objValueOf = "-1";
                        if (str2 != null) {
                            switch (str2.hashCode()) {
                                case -1881759115:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str2.equals("stringf")) {
                                        objValueOf = jSONObjectOptJSONObject.optString(str, "-1");
                                        break;
                                    }
                                    break;
                                case -1325958191:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str2.equals("double")) {
                                        objValueOf = Double.valueOf(jSONObjectOptJSONObject.optDouble(str, Double.parseDouble("-1")));
                                        break;
                                    }
                                    break;
                                case -891985903:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (!str2.equals(TypedValues.Custom.S_STRING)) {
                                    }
                                    break;
                                case 104431:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str2.equals("int")) {
                                        objValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt(str, Integer.parseInt("-1")));
                                        break;
                                    }
                                    break;
                                case 3029738:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str2.equals("bool")) {
                                        objValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean(str, Boolean.parseBoolean("-1")));
                                        break;
                                    }
                                    break;
                                case 3327612:
                                    if (str2.equals("long")) {
                                        objValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong(str, Long.parseLong("-1")));
                                        jSONArray2 = jSONArrayOptJSONArray;
                                    } else {
                                        jSONArray2 = jSONArrayOptJSONArray;
                                    }
                                    break;
                                default:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    break;
                            }
                            linkedHashMap.put(obj, objValueOf);
                            jSONArrayOptJSONArray = jSONArray2;
                        } else {
                            jSONArray2 = jSONArrayOptJSONArray;
                        }
                        Object objOpt = jSONObjectOptJSONObject.opt(str);
                        if (objOpt != null) {
                            objValueOf = objOpt;
                        }
                        linkedHashMap.put(obj, objValueOf);
                        jSONArrayOptJSONArray = jSONArray2;
                    }
                    jSONArray = jSONArrayOptJSONArray;
                } else {
                    jSONArray = jSONArrayOptJSONArray;
                    linkedHashMap = null;
                }
                if (linkedHashMap != null) {
                    arrayList.add(linkedHashMap);
                }
                jSONArrayOptJSONArray = jSONArray;
            }
            if (!arrayList.isEmpty()) {
                map.put(prefix + format, arrayList);
            }
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Object obj, String type) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1881759115:
                if (type.equals("stringf")) {
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                }
                return null;
            case -1325958191:
                if (type.equals("double")) {
                    if (obj instanceof Double) {
                        return (Double) obj;
                    }
                    if (obj instanceof Integer) {
                        return Double.valueOf(((Number) obj).intValue());
                    }
                    if (obj instanceof Float) {
                        return Double.valueOf(((Number) obj).floatValue());
                    }
                    return null;
                }
                return null;
            case -891985903:
                if (type.equals(TypedValues.Custom.S_STRING)) {
                }
                return null;
            case 104431:
                if (type.equals("int") && (obj instanceof Integer)) {
                    return (Integer) obj;
                }
                return null;
            case 3029738:
                if (type.equals("bool") && (obj instanceof Boolean)) {
                    return (Boolean) obj;
                }
                return null;
            case 3327612:
                if (type.equals("long") && (obj instanceof Long)) {
                    return (Long) obj;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object a(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1881759115:
                type.equals("stringf");
                return "-1";
            case -1325958191:
                if (type.equals("double")) {
                    return Double.valueOf(Double.parseDouble("-1"));
                }
                return "-1";
            case -891985903:
                type.equals(TypedValues.Custom.S_STRING);
                return "-1";
            case 104431:
                if (type.equals("int")) {
                    return Integer.valueOf(Integer.parseInt("-1"));
                }
                return "-1";
            case 3029738:
                type.equals("bool");
                return "-1";
            case 3327612:
                if (type.equals("long")) {
                    return Long.valueOf(Long.parseLong("-1"));
                }
                return "-1";
            default:
                return "-1";
        }
    }

    public static final JSONObject a(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            } else if (value instanceof List) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof String) {
                        jSONArray.put(obj);
                    } else if (obj instanceof Integer) {
                        jSONArray.put(((Number) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        jSONArray.put(((Boolean) obj).booleanValue());
                    } else if (obj instanceof Double) {
                        jSONArray.put(((Number) obj).doubleValue());
                    } else if (obj instanceof Map) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(a((Map) obj));
                    }
                }
                jSONObject.put(str, jSONArray);
            } else {
                Unit unit = Unit.INSTANCE;
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final LinkedHashMap a(JSONObject jSONObject, SignalsConfig.PublisherConfig config) {
        Object objValueOf;
        Object objValueOf2;
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : config.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (jSONObject2.has(key)) {
                switch (value.hashCode()) {
                    case -1325958191:
                        if (value.equals("double")) {
                            objValueOf2 = Double.valueOf(jSONObject2.optDouble(key));
                            linkedHashMap.put(key, objValueOf2);
                        }
                        break;
                    case -891985903:
                        if (value.equals(TypedValues.Custom.S_STRING)) {
                            objValueOf2 = jSONObject2.optString(key);
                            linkedHashMap.put(key, objValueOf2);
                        }
                        break;
                    case 104431:
                        if (value.equals("int")) {
                            objValueOf2 = Integer.valueOf(jSONObject2.optInt(key));
                            linkedHashMap.put(key, objValueOf2);
                        }
                        break;
                    case 3029738:
                        if (value.equals("bool")) {
                            objValueOf2 = Boolean.valueOf(jSONObject2.optBoolean(key));
                            linkedHashMap.put(key, objValueOf2);
                        }
                        break;
                    case 3327612:
                        if (value.equals("long")) {
                            objValueOf2 = Long.valueOf(jSONObject2.optLong(key));
                            linkedHashMap.put(key, objValueOf2);
                        }
                        break;
                }
            }
        }
        for (Map.Entry<String, String> entry2 : config.getAdSpecificKeys().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(key2);
            if (jSONArrayOptJSONArray != null) {
                String[] strArr = {"ban", "int", "rew", "nat"};
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String str = key2 + "_" + strArr[i];
                    switch (value2.hashCode()) {
                        case -1325958191:
                            if (value2.equals("double")) {
                                objValueOf = Double.valueOf(jSONArrayOptJSONArray.optDouble(i));
                                linkedHashMap.put(str, objValueOf);
                            }
                            break;
                        case -891985903:
                            if (value2.equals(TypedValues.Custom.S_STRING)) {
                                objValueOf = jSONArrayOptJSONArray.optString(i);
                                linkedHashMap.put(str, objValueOf);
                            }
                            break;
                        case 104431:
                            if (value2.equals("int")) {
                                objValueOf = Integer.valueOf(jSONArrayOptJSONArray.optInt(i));
                                linkedHashMap.put(str, objValueOf);
                            }
                            break;
                        case 3029738:
                            if (value2.equals("bool")) {
                                objValueOf = Boolean.valueOf(jSONArrayOptJSONArray.optBoolean(i));
                                linkedHashMap.put(str, objValueOf);
                            }
                            break;
                        case 3327612:
                            if (value2.equals("long")) {
                                objValueOf = Long.valueOf(jSONArrayOptJSONArray.optLong(i));
                                linkedHashMap.put(str, objValueOf);
                            }
                            break;
                    }
                }
            }
            jSONObject2 = jSONObject;
        }
        return linkedHashMap;
    }

    public static final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(0);
        jSONArray.put(0);
        jSONArray.put(0);
        jSONArray.put(0);
        return jSONArray;
    }
}
