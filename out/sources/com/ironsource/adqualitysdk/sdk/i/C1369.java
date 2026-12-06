package com.ironsource.adqualitysdk.sdk.i;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾚ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1369 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int f4146;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List f4147;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final HashSet f4145 = new HashSet();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final HashSet f4144 = new HashSet();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public int f4143 = 0;

    public C1369(List list, int i) {
        this.f4147 = list;
        this.f4146 = i;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m11389(Object obj) {
        if (obj == null) {
            return true;
        }
        return obj instanceof String ? ((String) obj).isEmpty() : obj instanceof Number ? ((Number) obj).doubleValue() == 0.0d : obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj.getClass().isArray() && Array.getLength(obj) == 0;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11392(Collection collection) {
        StringBuilder sb = new StringBuilder(StringFog.decrypt("YQ==\n", "OuUkCmse3KU=\n"));
        boolean z = true;
        for (Object obj : collection) {
            if (!m11389(obj)) {
                if (!z) {
                    sb.append(StringFog.decrypt("zQ==\n", "4Un2aUMWD4g=\n"));
                }
                sb.append(m11391(obj));
                z = false;
            }
        }
        sb.append(StringFog.decrypt("JQ==\n", "eENxam1RFjA=\n"));
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11393(Map map) {
        StringBuilder sb = new StringBuilder(StringFog.decrypt("NA==\n", "T56PrtWtkUQ=\n"));
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!m11389(entry.getValue())) {
                if (!z) {
                    sb.append(StringFog.decrypt("Eg==\n", "PmgTmrWZ/sA=\n"));
                }
                sb.append(m11390(String.valueOf(entry.getKey()))).append(StringFog.decrypt("Eg==\n", "KOFIUuUj7i8=\n")).append(m11391(entry.getValue()));
                z = false;
            }
        }
        sb.append(StringFog.decrypt("rQ==\n", "0PLuM+9454g=\n"));
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11390(String str) {
        return AbstractC1169.m11281("1g==\n", "9OAevWI0Zmk=\n", new StringBuilder().append(StringFog.decrypt("sg==\n", "kOwC2ZNPA8s=\n")).append(str.replace(StringFog.decrypt("mQ==\n", "xaB6jA+IUcI=\n"), StringFog.decrypt("j0g=\n", "0xSJP8AwkDU=\n")).replace(StringFog.decrypt("rA==\n", "jv5GxYPpdPU=\n"), StringFog.decrypt("940=\n", "q6+bmkn0hZQ=\n")).replace("\n", StringFog.decrypt("xDQ=\n", "mFr26f6NCWo=\n")).replace("\r", StringFog.decrypt("B1A=\n", "WyJ+0DIl/+8=\n")).replace("\t", StringFog.decrypt("a/w=\n", "N4iMUVZkZ9E=\n"))));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11391(Object obj) {
        String strM11390;
        if (obj instanceof WeakReference) {
            obj = ((WeakReference) obj).get();
        } else if (obj instanceof AtomicReference) {
            obj = ((AtomicReference) obj).get();
        }
        if (obj == null) {
            return StringFog.decrypt("27ge4Q==\n", "tc1yjcAhiKI=\n");
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() > 30) {
                if (this.f4144.contains(str)) {
                    return StringFog.decrypt("zMdfBFqq8A==\n", "7vs7cSqU0rM=\n");
                }
                this.f4144.add(str);
            }
            return m11390(str);
        }
        if (!(obj instanceof Number) && !(obj instanceof Boolean)) {
            if (obj instanceof Character) {
                return m11390(String.valueOf(obj));
            }
            int i = 0;
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                ArrayList arrayList = new ArrayList();
                while (i < jSONArray.length()) {
                    Object objOpt = jSONArray.opt(i);
                    if (objOpt != null) {
                        arrayList.add(objOpt);
                    }
                    i++;
                }
                return m11392((Collection) arrayList);
            }
            String str2 = null;
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                Map linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.optString(next, null));
                }
                return m11393(linkedHashMap);
            }
            if (obj instanceof Map) {
                return m11393((Map) obj);
            }
            if (obj instanceof Collection) {
                return m11392((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                ArrayList arrayList2 = new ArrayList();
                while (i < Array.getLength(obj)) {
                    arrayList2.add(Array.get(obj, i));
                    i++;
                }
                return m11392((Collection) arrayList2);
            }
            if (obj instanceof Bundle) {
                Bundle bundle = (Bundle) obj;
                HashMap map = new HashMap();
                for (String str3 : bundle.keySet()) {
                    map.put(str3, bundle.get(str3));
                }
                return AbstractC1169.m11281("ww==\n", "vuj+dgEXwMM=\n", new StringBuilder().append(StringFog.decrypt("3Lz5HZ//RXmFpIQ8hvBSZsK8ilys+ld+xryc\n", "p56mfvOeNgo=\n")).append(m11393((Map) map)));
            }
            if (obj instanceof SharedPreferences) {
                return AbstractC1169.m11281("WQ==\n", "JNkDmVmOEdc=\n", new StringBuilder().append(StringFog.decrypt("+6EHJcY36iiiuXoVwjfrPuTTKiPMM+s+7uA9NYh6uwTk4iwniGw=\n", "gINYRqpWmVs=\n")).append(m11393(((SharedPreferences) obj).getAll())));
            }
            if (AbstractC0964.m11148(obj.getClass(), this.f4147)) {
                if (this.f4143 <= this.f4146 && !this.f4145.contains(obj)) {
                    this.f4145.add(obj);
                    this.f4143++;
                    StringBuilder sb = new StringBuilder(StringFog.decrypt("wAOQ8Wb0JKWZGw==\n", "uyHPkgqVV9Y=\n"));
                    sb.append(m11390(obj.getClass().getSimpleName()));
                    try {
                        String string = obj.toString();
                        if (!TextUtils.isEmpty(string)) {
                            String hexString = Integer.toHexString(obj.hashCode());
                            if (!string.equals(obj.getClass().getName() + StringFog.decrypt("Hw==\n", "Xxfw9Fd47ew=\n") + hexString)) {
                                if (!string.equals(obj.getClass().getSimpleName() + StringFog.decrypt("yg==\n", "ihujVuJ4PTw=\n") + hexString)) {
                                    str2 = string;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        StringBuilder sbAppend = sb.append(StringFog.decrypt("rJHXWKhdElfp3e8O/Q==\n", "gLOILMcOZiU=\n"));
                        if (str2.length() > 30) {
                            if (this.f4144.contains(str2)) {
                                strM11390 = StringFog.decrypt("zMdfBFqq8A==\n", "7vs7cSqU0rM=\n");
                                sbAppend.append(strM11390);
                            } else {
                                this.f4144.add(str2);
                                strM11390 = m11390(str2);
                                sbAppend.append(strM11390);
                            }
                        } else {
                            strM11390 = m11390(str2);
                            sbAppend.append(strM11390);
                        }
                    }
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        for (Class<?> superclass = obj.getClass(); superclass != null && AbstractC0964.m11148(superclass, this.f4147); superclass = superclass.getSuperclass()) {
                            arrayList3.addAll(Arrays.asList(superclass.getDeclaredFields()));
                        }
                        Field[] fieldArr = (Field[]) arrayList3.toArray(new Field[0]);
                        int length = fieldArr.length;
                        while (i < length) {
                            Field field = fieldArr[i];
                            if (Modifier.isStatic(field.getModifiers())) {
                                Class<?> type = field.getType();
                                if (!type.isPrimitive() && type != String.class) {
                                }
                                i++;
                            }
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 instanceof WeakReference) {
                                obj2 = ((WeakReference) obj2).get();
                            } else if (obj2 instanceof AtomicReference) {
                                obj2 = ((AtomicReference) obj2).get();
                            }
                            if (!m11389(obj2)) {
                                sb.append(StringFog.decrypt("KmQ=\n", "BkbWQ+7TWfw=\n")).append(field.getName()).append(StringFog.decrypt("B94=\n", "JeTLwQAooAY=\n")).append(m11391(obj2));
                            }
                            i++;
                        }
                    } catch (Throwable unused2) {
                    }
                    this.f4143--;
                    sb.append(StringFog.decrypt("3Q==\n", "oEkaPlwxeMg=\n"));
                    return sb.toString();
                }
                return m11390(obj.getClass().getSimpleName() + StringFog.decrypt("/Q==\n", "vW+ahIC3YHE=\n") + Integer.toHexString(obj.hashCode()));
            }
            return m11390(obj.getClass().getSimpleName() + StringFog.decrypt("Ug==\n", "EiPhjPtaWik=\n") + Integer.toHexString(obj.hashCode()));
        }
        return String.valueOf(obj);
    }
}
