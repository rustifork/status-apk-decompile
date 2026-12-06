package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᙆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0964 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f2663 = StringFog.decrypt("q9sxZG24qtuW0AJ8Ybet\n", "+b5XCAjb3rI=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final ConcurrentHashMap f2662 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Method m11147(Object obj, String str, List list) {
        Method methodM11145;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 != null) {
                arrayList.add(obj2.getClass());
            } else {
                arrayList.add(Object.class);
            }
        }
        C0972 c0972 = new C0972(obj, str, arrayList);
        ConcurrentHashMap concurrentHashMap = f2662;
        Method method = (Method) concurrentHashMap.get(c0972);
        if (method != null) {
            if (m11149(method.getParameterTypes(), list)) {
                return method;
            }
            AbstractC0927.m11093(f2663, StringFog.decrypt("d0ZhfC73F/pGQHp9O/cT/lFcdnd8uhXrWlt3Mw==\n", "MjQTE1zXcJ8=\n") + c0972, null, null);
        }
        if (obj instanceof Class) {
            methodM11145 = m11145((Class) obj, str, list, true);
            if (methodM11145 == null) {
                methodM11145 = m11145(Class.class.getClass(), str, list, false);
            }
        } else {
            methodM11145 = m11145(obj.getClass(), str, list, false);
        }
        if (methodM11145 != null) {
            concurrentHashMap.put(c0972, methodM11145);
        }
        return methodM11145;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Method m11145(Class cls, String str, List list, boolean z) {
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == list.size() && Modifier.isStatic(method.getModifiers()) == z && m11149(method.getParameterTypes(), list)) {
                return method;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11149(Class[] clsArr, List list) {
        int i = 0;
        while (true) {
            boolean zIsAssignableFrom = true;
            if (i >= clsArr.length) {
                return true;
            }
            Object obj = list.get(i);
            if (obj == null && !Object.class.isAssignableFrom(clsArr[i])) {
                break;
            }
            if (obj != null) {
                Class cls = clsArr[i];
                Class<?> cls2 = obj.getClass();
                if (!cls.isAssignableFrom(Byte.TYPE) || !cls2.isAssignableFrom(Byte.class)) {
                    Class<?> cls3 = Short.TYPE;
                    if ((!cls.isAssignableFrom(cls3) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls3) || !cls2.isAssignableFrom(Byte.class))) {
                        Class<?> cls4 = Integer.TYPE;
                        if ((!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Byte.class)))) {
                            Class<?> cls5 = Long.TYPE;
                            if ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Byte.class))))) {
                                Class<?> cls6 = Float.TYPE;
                                if ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Float.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Byte.class)))))) {
                                    Class<?> cls7 = Double.TYPE;
                                    if ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Double.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Float.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Short.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Byte.class)) && (!cls.isAssignableFrom(Boolean.TYPE) || !cls2.isAssignableFrom(Boolean.class)))))))) {
                                        zIsAssignableFrom = cls.isAssignableFrom(cls2);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!zIsAssignableFrom) {
                    break;
                }
            }
            i++;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.reflect.Method] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Method m11146(Object obj, String str, ArrayList arrayList) {
        try {
            Class<?>[] clsArr = new Class[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                clsArr[i] = (Class) arrayList.get(i);
            }
            if (obj instanceof Class) {
                try {
                    obj = ((Class) obj).getMethod(str, clsArr);
                    return obj;
                } catch (NoSuchMethodException unused) {
                    return Class.class.getMethod(str, clsArr);
                }
            }
            return obj.getClass().getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            AbstractC0927.m11093(f2663, AbstractC0701.m10990("ApEfHA==\n", "TP4/OxWHiuo=\n", new StringBuilder(), str).append(StringFog.decrypt("djiTdZ+UgFtxfpFlhZjPWT5q3g==\n", "URj+EOv87z8=\n")).append(obj).toString(), e, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11148(Class cls, List list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if ((str.equals("") && (cls.getPackage() == null || cls.getPackage().getName().equals(""))) || (!str.equals("") && cls.getName().startsWith(str))) {
                return true;
            }
        }
        return !AbstractC0964.class.getName().startsWith(StringFog.decrypt("/rMTO3nupqLuswtnc/nnrfmtC3R89b21\n", "ndx+FRCcycw=\n")) && ((AbstractC0964.class.getPackage() == null && cls.getPackage() == null) || (AbstractC0964.class.getPackage() != null && AbstractC0964.class.getPackage().equals(cls.getPackage())));
    }
}
