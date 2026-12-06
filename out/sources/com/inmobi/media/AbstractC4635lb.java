package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4635lb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6551a = 0;

    public static JSONObject a(Object obj, Class cls) {
        JSONObject jSONObject;
        try {
            String str = "toJSON : Processing for " + cls.getSimpleName();
            Class superclass = cls.getSuperclass();
            if (superclass == null || Intrinsics.areEqual(Object.class, superclass)) {
                jSONObject = null;
            } else {
                Class superclass2 = cls.getSuperclass();
                String str2 = "toJSON : Processing for parent " + superclass2.getSimpleName();
                Intrinsics.checkNotNull(superclass2);
                jSONObject = a(obj, superclass2);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            Iterator it = ArrayIteratorKt.iterator(cls.getDeclaredFields());
            while (it.hasNext()) {
                Field field = (Field) it.next();
                field.setAccessible(true);
                if (field.get(obj) == null) {
                    String str3 = "toJSON : Ignoring for field as no entry in Object " + field.getName();
                } else {
                    Class<?> type = field.getType();
                    if (!Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(InterfaceC4492g9.class)) {
                        Intrinsics.checkNotNull(type);
                        if (Modifier.isStatic(cls.getModifiers()) || !Intrinsics.areEqual(cls.getEnclosingClass(), type)) {
                            String name = field.getName();
                            Class cls2 = Integer.TYPE;
                            if (Intrinsics.areEqual(cls2, type) || Intrinsics.areEqual(cls2, type) || Intrinsics.areEqual(Integer.class, type)) {
                                Object obj2 = field.get(obj);
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                jSONObject.put(name, ((Integer) obj2).intValue());
                            } else {
                                Class cls3 = Boolean.TYPE;
                                if (Intrinsics.areEqual(cls3, type) || Intrinsics.areEqual(cls3, type) || Intrinsics.areEqual(Boolean.class, type)) {
                                    Object obj3 = field.get(obj);
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                                    jSONObject.put(name, ((Boolean) obj3).booleanValue());
                                } else {
                                    Class cls4 = Double.TYPE;
                                    if (Intrinsics.areEqual(cls4, type) || Intrinsics.areEqual(cls4, type) || Intrinsics.areEqual(Double.class, type)) {
                                        Object obj4 = field.get(obj);
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
                                        jSONObject.put(name, ((Double) obj4).doubleValue());
                                    } else {
                                        Class cls5 = Float.TYPE;
                                        if (Intrinsics.areEqual(cls5, type) || Intrinsics.areEqual(cls5, type) || Intrinsics.areEqual(Float.class, type)) {
                                            Object obj5 = field.get(obj);
                                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Float");
                                            jSONObject.put(name, (Float) obj5);
                                        } else {
                                            Class cls6 = Long.TYPE;
                                            if (Intrinsics.areEqual(cls6, type) || Intrinsics.areEqual(cls6, type) || Intrinsics.areEqual(Long.class, type)) {
                                                Object obj6 = field.get(obj);
                                                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Long");
                                                jSONObject.put(name, ((Long) obj6).longValue());
                                            } else {
                                                Class cls7 = Byte.TYPE;
                                                if (Intrinsics.areEqual(cls7, type) || Intrinsics.areEqual(cls7, type) || Intrinsics.areEqual(Byte.class, type)) {
                                                    Object obj7 = field.get(obj);
                                                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Byte");
                                                    jSONObject.put(name, (Byte) obj7);
                                                } else if (Intrinsics.areEqual(String.class, type) || Intrinsics.areEqual(JSONObject.class, type) || Intrinsics.areEqual(JSONArray.class, type)) {
                                                    jSONObject.put(name, field.get(obj));
                                                } else {
                                                    Class cls8 = Short.TYPE;
                                                    if (Intrinsics.areEqual(cls8, type) || Intrinsics.areEqual(cls8, type) || Intrinsics.areEqual(Short.class, type)) {
                                                        Object obj8 = field.get(obj);
                                                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Short");
                                                        jSONObject.put(name, (Short) obj8);
                                                    } else if (Map.class.isAssignableFrom(type)) {
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        Object obj9 = field.get(obj);
                                                        if (obj9 != null) {
                                                            Map map = (Map) obj9;
                                                            for (Object obj10 : map.keySet()) {
                                                                Object objA = map.get(obj10);
                                                                if (objA != null) {
                                                                    if (!a(objA.getClass())) {
                                                                        objA = a(objA, objA.getClass());
                                                                    }
                                                                    jSONObject2.put(String.valueOf(obj10), objA);
                                                                }
                                                            }
                                                        }
                                                        jSONObject.put(name, jSONObject2);
                                                    } else if (List.class.isAssignableFrom(type)) {
                                                        JSONArray jSONArray = new JSONArray();
                                                        Object obj11 = field.get(obj);
                                                        if (obj11 != null) {
                                                            for (Object obj12 : (List) obj11) {
                                                                if (obj12 != null) {
                                                                    Object objA2 = a(obj12.getClass()) ? obj12 : a(obj12, obj12.getClass());
                                                                    if (objA2 == null) {
                                                                        String str4 = "toJSON : Found null object for JSONArray : " + obj12.getClass();
                                                                    } else {
                                                                        jSONArray.put(objA2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        jSONObject.put(name, jSONArray);
                                                    } else if (type.isArray()) {
                                                        JSONArray jSONArray2 = new JSONArray();
                                                        Object obj13 = field.get(obj);
                                                        if (obj13 != null) {
                                                            int length = Array.getLength(obj13);
                                                            for (int i = 0; i < length; i++) {
                                                                Object obj14 = Array.get(obj13, i);
                                                                if (obj14 != null) {
                                                                    Object objA3 = a(obj14.getClass()) ? obj14 : a(obj14, obj14.getClass());
                                                                    if (objA3 == null) {
                                                                        String str5 = "toJSON : Found null object for Array : " + obj14.getClass();
                                                                    } else {
                                                                        jSONArray2.put(objA3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        jSONObject.put(name, jSONArray2);
                                                    } else {
                                                        Object obj15 = field.get(obj);
                                                        if (obj15 != null) {
                                                            jSONObject.put(name, a(obj15, obj15.getClass()));
                                                        } else {
                                                            String str6 = "toJSON : Ignoring field, as type can't be converted - " + type.getSimpleName();
                                                            Unit unit = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return jSONObject;
        } catch (Exception e) {
            String str7 = "Returning null, Exception caught toJSON : " + e.getMessage();
            return null;
        }
    }

    public static void b(Field field, Object obj, JSONObject jSONObject) throws JSONException {
        double d = jSONObject.getDouble(field.getName());
        try {
            if (field.getType() == Double.TYPE) {
                String str = "primitive with non null value - " + d + ServerSentEventKt.SPACE + field.getName();
                field.setDouble(obj, d);
            } else {
                String str2 = "boxed w/wo null value - " + d + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Double.valueOf(d));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    public static void c(Field field, Object obj, JSONObject jSONObject) {
        float f = (float) jSONObject.getDouble(field.getName());
        try {
            if (field.getType() == Float.TYPE) {
                String str = "primitive with non null value - " + f + ServerSentEventKt.SPACE + field.getName();
                field.setFloat(obj, f);
            } else {
                String str2 = "boxed w/wo null value - " + f + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Float.valueOf(f));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    public static void d(Field field, Object obj, JSONObject jSONObject) throws JSONException {
        int i = jSONObject.getInt(field.getName());
        try {
            if (field.getType() == Integer.TYPE) {
                String str = "primitive with non null value - " + i + ServerSentEventKt.SPACE + field.getName();
                field.setInt(obj, i);
            } else {
                String str2 = "boxed w/wo null value - " + i + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Integer.valueOf(i));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    public static void e(Field field, Object obj, JSONObject jSONObject) throws JSONException {
        long j = jSONObject.getLong(field.getName());
        try {
            if (field.getType() == Long.TYPE) {
                String str = "primitive with non null value - " + j + ServerSentEventKt.SPACE + field.getName();
                field.setLong(obj, j);
            } else {
                String str2 = "boxed w/wo null value - " + j + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Long.valueOf(j));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    public static void f(Field field, Object obj, JSONObject jSONObject) {
        short s = (short) jSONObject.getInt(field.getName());
        try {
            if (field.getType() == Short.TYPE) {
                String str = "primitive with non null value - " + ((int) s) + ServerSentEventKt.SPACE + field.getName();
                field.setShort(obj, s);
            } else {
                String str2 = "boxed w/wo null value - " + ((int) s) + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Short.valueOf(s));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(JSONObject jSONObject, Class cls, Object obj, Object obj2) throws JSONException, IllegalAccessException {
        Constructor<?> constructor;
        Object objNewInstance;
        Object objValueOf;
        int i;
        Object objValueOf2;
        List linkedList;
        int i2;
        String str = "fromJSON : Processing for " + cls.getSimpleName() + "; " + cls + "; " + obj;
        int i3 = 0;
        if (obj2 == null) {
            try {
                Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                Intrinsics.checkNotNull(declaredConstructors);
                if (declaredConstructors.length == 0) {
                    objNewInstance = cls.newInstance();
                } else {
                    int length = declaredConstructors.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            constructor = null;
                            break;
                        }
                        constructor = declaredConstructors[i4];
                        Class<?>[] parameterTypes = constructor.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (parameterTypes.length == 0) {
                            break;
                        }
                        i4++;
                    }
                    if (constructor == null) {
                        constructor = declaredConstructors[0];
                    }
                    constructor.setAccessible(true);
                    int length2 = constructor.getParameterTypes().length;
                    if (length2 == 0) {
                        objNewInstance = constructor.newInstance(new Object[0]);
                    } else {
                        Object[] objArr = new Object[length2];
                        Iterator it = ArrayIteratorKt.iterator(constructor.getParameterTypes());
                        int i5 = 0;
                        while (it.hasNext()) {
                            Class cls2 = (Class) it.next();
                            int i6 = i5 + 1;
                            Intrinsics.checkNotNull(cls2);
                            if (!Intrinsics.areEqual(Integer.TYPE, cls2) && !Intrinsics.areEqual(Long.TYPE, cls2)) {
                                if (Intrinsics.areEqual(Boolean.TYPE, cls2)) {
                                    objValueOf = Boolean.FALSE;
                                } else {
                                    objValueOf = (Intrinsics.areEqual(Double.TYPE, cls2) || Intrinsics.areEqual(Float.TYPE, cls2)) ? Double.valueOf(0.0d) : null;
                                }
                            } else {
                                objValueOf = 0;
                            }
                            objArr[i5] = objValueOf;
                            i5 = i6;
                        }
                        objNewInstance = constructor.newInstance(Arrays.copyOf(objArr, length2));
                    }
                }
            } catch (Exception e) {
                String str2 = "Something went wrong while creating object for : " + cls + ", hence ignoring. Exception : " + e.getMessage();
                return null;
            }
        } else {
            objNewInstance = obj2;
        }
        if (cls.getSuperclass() != null) {
            Class superclass = cls.getSuperclass();
            String str3 = "fromJSON : Processing for parent " + superclass.getSimpleName();
            Intrinsics.checkNotNull(superclass);
            objNewInstance = a(jSONObject, superclass, obj, objNewInstance);
        }
        Iterator it2 = ArrayIteratorKt.iterator(cls.getDeclaredFields());
        while (it2.hasNext()) {
            Field field = (Field) it2.next();
            field.setAccessible(true);
            String name = field.getName();
            String str4 = "Parsing : " + name;
            if (!Intrinsics.areEqual(name, "shadow$_klass_") && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(InterfaceC4492g9.class)) {
                if (jSONObject.has(name) && !jSONObject.isNull(name)) {
                    Class<?> type = field.getType();
                    Class cls3 = Integer.TYPE;
                    if (!Intrinsics.areEqual(cls3, type) && !Intrinsics.areEqual(cls3, type) && !Intrinsics.areEqual(Integer.class, type)) {
                        Class cls4 = Boolean.TYPE;
                        if (!Intrinsics.areEqual(cls4, type) && !Intrinsics.areEqual(cls4, type) && !Intrinsics.areEqual(Boolean.class, type)) {
                            Class cls5 = Double.TYPE;
                            if (!Intrinsics.areEqual(cls5, type) && !Intrinsics.areEqual(cls5, type) && !Intrinsics.areEqual(Double.class, type)) {
                                Class cls6 = Float.TYPE;
                                if (!Intrinsics.areEqual(cls6, type) && !Intrinsics.areEqual(cls6, type) && !Intrinsics.areEqual(Float.class, type)) {
                                    Class cls7 = Long.TYPE;
                                    if (!Intrinsics.areEqual(cls7, type) && !Intrinsics.areEqual(cls7, type) && !Intrinsics.areEqual(Long.class, type)) {
                                        Class cls8 = Byte.TYPE;
                                        if (!Intrinsics.areEqual(cls8, type) && !Intrinsics.areEqual(cls8, type) && !Intrinsics.areEqual(Byte.class, type)) {
                                            if (Intrinsics.areEqual(String.class, type)) {
                                                field.set(objNewInstance, jSONObject.getString(name));
                                            } else {
                                                Class cls9 = Short.TYPE;
                                                if (!Intrinsics.areEqual(cls9, type) && !Intrinsics.areEqual(cls9, type) && !Intrinsics.areEqual(Short.class, type)) {
                                                    if (Intrinsics.areEqual(JSONObject.class, type)) {
                                                        Intrinsics.checkNotNull(field);
                                                        JSONObject jSONObject2 = jSONObject.getJSONObject(field.getName());
                                                        JSONObject jSONObject3 = new JSONObject();
                                                        Intrinsics.checkNotNullParameter(field, "<this>");
                                                        if (jSONObject2 == null) {
                                                            jSONObject2 = jSONObject3;
                                                        }
                                                        field.set(objNewInstance, jSONObject2);
                                                    } else if (Intrinsics.areEqual(JSONArray.class, type)) {
                                                        field.set(objNewInstance, jSONObject.getJSONArray(name));
                                                    } else if (Map.class.isAssignableFrom(type)) {
                                                        JSONObject jSONObject4 = jSONObject.getJSONObject(name);
                                                        String str5 = "fromJSON : Found Map object - " + jSONObject4;
                                                        HashMap map = new HashMap();
                                                        Iterator<String> itKeys = jSONObject4.keys();
                                                        while (itKeys.hasNext()) {
                                                            String next = itKeys.next();
                                                            Intrinsics.checkNotNull(jSONObject4);
                                                            Intrinsics.checkNotNull(next);
                                                            Type genericType = field.getGenericType();
                                                            Intrinsics.checkNotNull(genericType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                                                            Type type2 = ((ParameterizedType) genericType).getActualTypeArguments()[1];
                                                            Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<*>");
                                                            Class cls10 = (Class) type2;
                                                            if (Intrinsics.areEqual(Integer.TYPE, cls10)) {
                                                                objValueOf2 = Integer.valueOf(jSONObject4.getInt(next));
                                                            } else if (Intrinsics.areEqual(Double.TYPE, cls10)) {
                                                                objValueOf2 = Double.valueOf(jSONObject4.getDouble(next));
                                                            } else if (Intrinsics.areEqual(Float.TYPE, cls10)) {
                                                                objValueOf2 = Float.valueOf((float) jSONObject4.getDouble(next));
                                                            } else if (Intrinsics.areEqual(Long.TYPE, cls10)) {
                                                                objValueOf2 = Long.valueOf(jSONObject4.getLong(next));
                                                            } else if (Intrinsics.areEqual(Byte.TYPE, cls10)) {
                                                                objValueOf2 = Byte.valueOf((byte) jSONObject4.getInt(next));
                                                            } else if (Intrinsics.areEqual(Short.TYPE, cls10)) {
                                                                objValueOf2 = Short.valueOf((short) jSONObject4.getInt(next));
                                                            } else {
                                                                objValueOf2 = jSONObject4.get(next);
                                                            }
                                                            Intrinsics.checkNotNull(objValueOf2);
                                                            if (objValueOf2 == null || !a(objValueOf2.getClass())) {
                                                                JSONObject jSONObject5 = jSONObject4.getJSONObject(next);
                                                                Intrinsics.checkNotNullExpressionValue(jSONObject5, "getJSONObject(...)");
                                                                Type genericType2 = field.getGenericType();
                                                                Intrinsics.checkNotNull(genericType2, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                                                                Type type3 = ((ParameterizedType) genericType2).getActualTypeArguments()[1];
                                                                Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type java.lang.Class<*>");
                                                                objValueOf2 = a(jSONObject5, (Class) type3, null, null);
                                                            }
                                                            if (objValueOf2 != null) {
                                                                map.put(next, objValueOf2);
                                                            }
                                                        }
                                                        field.set(objNewInstance, map);
                                                    } else if (List.class.isAssignableFrom(type)) {
                                                        JSONArray jSONArray = jSONObject.getJSONArray(name);
                                                        Intrinsics.checkNotNull(field);
                                                        if (!Intrinsics.areEqual(field.getType(), LinkedList.class) && !Intrinsics.areEqual(field.getType(), LinkedList.class)) {
                                                            linkedList = new ArrayList();
                                                        } else {
                                                            linkedList = new LinkedList();
                                                        }
                                                        int length3 = jSONArray.length();
                                                        int i7 = i3;
                                                        while (i7 < length3) {
                                                            Intrinsics.checkNotNull(jSONArray);
                                                            Type genericType3 = field.getGenericType();
                                                            Intrinsics.checkNotNull(genericType3, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                                                            Type type4 = ((ParameterizedType) genericType3).getActualTypeArguments()[i3];
                                                            Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type java.lang.Class<*>");
                                                            Object objA = a(jSONArray, i7, (Class) type4);
                                                            if (objA != null) {
                                                                i2 = i3;
                                                                if (!a(objA.getClass())) {
                                                                }
                                                                if (objA != null) {
                                                                    String str6 = "fromJSON : Found null object for JSONArray : " + name;
                                                                } else {
                                                                    linkedList.add(objA);
                                                                }
                                                                i7++;
                                                                i3 = i2;
                                                            } else {
                                                                i2 = i3;
                                                            }
                                                            JSONObject jSONObject6 = jSONArray.getJSONObject(i7);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObject6, "getJSONObject(...)");
                                                            Type genericType4 = field.getGenericType();
                                                            Intrinsics.checkNotNull(genericType4, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                                                            Type type5 = ((ParameterizedType) genericType4).getActualTypeArguments()[i2];
                                                            Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type java.lang.Class<*>");
                                                            objA = a(jSONObject6, (Class) type5, null, null);
                                                            if (objA != null) {
                                                            }
                                                            i7++;
                                                            i3 = i2;
                                                        }
                                                        field.set(objNewInstance, linkedList);
                                                    } else {
                                                        i = i3;
                                                        if (type.isArray()) {
                                                            JSONArray jSONArray2 = jSONObject.getJSONArray(name);
                                                            Class<?> componentType = type.getComponentType();
                                                            int length4 = jSONArray2.length();
                                                            Object objNewInstance2 = Array.newInstance(componentType, length4);
                                                            for (int i8 = i; i8 < length4; i8++) {
                                                                Intrinsics.checkNotNull(jSONArray2);
                                                                Intrinsics.checkNotNull(componentType);
                                                                Object objA2 = a(jSONArray2, i8, componentType);
                                                                if (objA2 == null || !a(objA2.getClass())) {
                                                                    JSONObject jSONObject7 = jSONArray2.getJSONObject(i8);
                                                                    Intrinsics.checkNotNullExpressionValue(jSONObject7, "getJSONObject(...)");
                                                                    objA2 = a(jSONObject7, componentType, null, null);
                                                                }
                                                                if (objA2 == null) {
                                                                    String str7 = "fromJSON : Found null object for Array : " + name;
                                                                } else {
                                                                    Array.set(objNewInstance2, i8, objA2);
                                                                }
                                                            }
                                                            field.set(objNewInstance, objNewInstance2);
                                                        } else {
                                                            JSONObject jSONObject8 = jSONObject.getJSONObject(name);
                                                            String str8 = "fromJSON : Found JSONObject - " + objNewInstance;
                                                            Intrinsics.checkNotNull(jSONObject8);
                                                            Intrinsics.checkNotNull(type);
                                                            field.set(objNewInstance, a(jSONObject8, type, objNewInstance, null));
                                                        }
                                                        i3 = i;
                                                    }
                                                } else {
                                                    i = i3;
                                                    Intrinsics.checkNotNull(field);
                                                    f(field, objNewInstance, jSONObject);
                                                    i3 = i;
                                                }
                                            }
                                        } else {
                                            i = i3;
                                            Intrinsics.checkNotNull(field);
                                            a(field, objNewInstance, jSONObject);
                                            i3 = i;
                                        }
                                    } else {
                                        i = i3;
                                        Intrinsics.checkNotNull(field);
                                        e(field, objNewInstance, jSONObject);
                                        i3 = i;
                                    }
                                } else {
                                    i = i3;
                                    Intrinsics.checkNotNull(field);
                                    c(field, objNewInstance, jSONObject);
                                    i3 = i;
                                }
                            } else {
                                i = i3;
                                Intrinsics.checkNotNull(field);
                                b(field, objNewInstance, jSONObject);
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            Intrinsics.checkNotNull(field);
                            a(field, objNewInstance, a(jSONObject, field));
                            i3 = i;
                        }
                    } else {
                        i = i3;
                        Intrinsics.checkNotNull(field);
                        d(field, objNewInstance, jSONObject);
                        i3 = i;
                    }
                } else {
                    i = i3;
                    if (field.isAnnotationPresent(Vf.class)) {
                        throw new JSONException("NonNullable field " + name + " is not present or null in the JSONObject");
                    }
                    i3 = i;
                }
            }
        }
        return objNewInstance;
    }

    public static Boolean a(JSONObject jSONObject, Field field) {
        boolean z;
        String name = field.getName();
        try {
            z = jSONObject.getBoolean(name);
        } catch (JSONException unused) {
            z = jSONObject.getInt(name) != 0 && jSONObject.getInt(name) == 1;
        }
        String str = "setting boolean - " + z + " for field - " + name;
        return Boolean.valueOf(z);
    }

    public static void a(Field field, Object obj, Boolean bool) {
        try {
            if (field.getType() == Boolean.TYPE) {
                field.setBoolean(obj, bool.booleanValue());
            } else {
                field.set(obj, bool);
            }
        } catch (Exception unused) {
            String str = "Not assigning " + field.getName();
        }
    }

    public static void a(Field field, Object obj, JSONObject jSONObject) {
        byte b = (byte) jSONObject.getInt(field.getName());
        try {
            if (field.getType() == Byte.TYPE) {
                String str = "primitive with non null value - " + ((int) b) + ServerSentEventKt.SPACE + field.getName();
                field.setByte(obj, b);
            } else {
                String str2 = "boxed w/wo null value - " + ((int) b) + ServerSentEventKt.SPACE + field.getName();
                field.set(obj, Byte.valueOf(b));
            }
        } catch (Exception e) {
            String str3 = "Exception while assigning - " + field.getName() + " - " + e.getMessage();
        }
    }

    public static boolean a(Class cls) {
        Class cls2 = Integer.TYPE;
        if (Intrinsics.areEqual(cls2, cls) || Intrinsics.areEqual(cls2, cls) || Intrinsics.areEqual(Integer.class, cls)) {
            return true;
        }
        Class cls3 = Boolean.TYPE;
        if (Intrinsics.areEqual(cls3, cls) || Intrinsics.areEqual(cls3, cls) || Intrinsics.areEqual(Boolean.class, cls)) {
            return true;
        }
        Class cls4 = Double.TYPE;
        if (Intrinsics.areEqual(cls4, cls) || Intrinsics.areEqual(cls4, cls) || Intrinsics.areEqual(Double.class, cls)) {
            return true;
        }
        Class cls5 = Float.TYPE;
        if (Intrinsics.areEqual(cls5, cls) || Intrinsics.areEqual(cls5, cls) || Intrinsics.areEqual(Float.class, cls)) {
            return true;
        }
        Class cls6 = Long.TYPE;
        if (Intrinsics.areEqual(cls6, cls) || Intrinsics.areEqual(cls6, cls) || Intrinsics.areEqual(Long.class, cls) || Intrinsics.areEqual(String.class, cls)) {
            return true;
        }
        Class cls7 = Byte.TYPE;
        if (Intrinsics.areEqual(cls7, cls) || Intrinsics.areEqual(cls7, cls) || Intrinsics.areEqual(Byte.class, cls)) {
            return true;
        }
        Class cls8 = Short.TYPE;
        return Intrinsics.areEqual(cls8, cls) || Intrinsics.areEqual(cls8, cls) || Intrinsics.areEqual(Short.class, cls);
    }

    public static Object a(JSONArray jSONArray, int i, Class cls) throws JSONException {
        Object objValueOf;
        if (Intrinsics.areEqual(Integer.TYPE, cls)) {
            objValueOf = Integer.valueOf(jSONArray.getInt(i));
        } else if (Intrinsics.areEqual(Double.TYPE, cls)) {
            objValueOf = Double.valueOf(jSONArray.getDouble(i));
        } else if (Intrinsics.areEqual(Float.TYPE, cls)) {
            objValueOf = Float.valueOf((float) jSONArray.getDouble(i));
        } else if (Intrinsics.areEqual(Long.TYPE, cls)) {
            objValueOf = Long.valueOf(jSONArray.getLong(i));
        } else if (Intrinsics.areEqual(Byte.TYPE, cls)) {
            objValueOf = Byte.valueOf((byte) jSONArray.getInt(i));
        } else if (Intrinsics.areEqual(Short.TYPE, cls)) {
            objValueOf = Short.valueOf((short) jSONArray.getInt(i));
        } else {
            objValueOf = jSONArray.get(i);
        }
        Intrinsics.checkNotNull(objValueOf);
        return objValueOf;
    }
}
