package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ۃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0692 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f1831 = StringFog.decrypt("D4vWC1xK008ujdkc\n", "QOm8bj8+lSY=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashMap f1830 = new HashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final InterfaceC0880 m10987(Object obj, C0763 c0763, int i, C0873 c0873) {
        Field[] fieldArrM11007;
        if (i != c0763.f2081.f2097.f2157 && obj != null && !c0763.f2079.contains(obj) && (i <= 0 || !(obj instanceof Activity))) {
            c0763.f2079.add(obj);
            try {
                C5056e1 c5056e1 = c0763.f2081.f2095;
                if (c5056e1 != null) {
                    C0757 c0757 = C0904.m11061().f2482;
                    fieldArrM11007 = C0757.m11007(obj.getClass(), true, -1, c5056e1.f412);
                } else {
                    Class<?> superclass = obj.getClass();
                    C0771 c0771 = c0763.f2081;
                    int i2 = C0771.m11011(i, c0771.f2097.f2155) ? c0771.f2097.f2154 : 0;
                    Field[] declaredFields = superclass.getDeclaredFields();
                    for (int i3 = 0; superclass != null && i3 != i2; i3++) {
                        superclass = superclass.getSuperclass();
                        if (superclass != null) {
                            Field[] declaredFields2 = superclass.getDeclaredFields();
                            String str = AbstractC0964.f2663;
                            int length = declaredFields.length;
                            int length2 = declaredFields2.length;
                            Field[] fieldArr = new Field[length + length2];
                            System.arraycopy(declaredFields, 0, fieldArr, 0, length);
                            System.arraycopy(declaredFields2, 0, fieldArr, length, length2);
                            declaredFields = fieldArr;
                        }
                    }
                    fieldArrM11007 = declaredFields;
                }
                C0752 c0752 = c0763.f2080;
                for (Field field : fieldArrM11007) {
                    field.setAccessible(true);
                    ((List) c0752.f2023.get(c0752.f2022)).add(field);
                    InterfaceC0880 interfaceC0880M10985 = m10985(new C0873(field, obj, c0873), c0763, i);
                    if (interfaceC0880M10985 != null && !c0763.f2078) {
                        return interfaceC0880M10985;
                    }
                    ((List) c0752.f2023.get(c0752.f2022)).remove(field);
                }
            } catch (Throwable th) {
                String str2 = this.f1831;
                AbstractC0522.m10910(str2, str2, StringFog.decrypt("IqzbU84qOnQTqsBS2yoScw27ykj6Yzh9Aw==\n", "Z96pPLwKXRE=\n"), th, null, false);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0880 m10986(InterfaceC0880 interfaceC0880, C0752 c0752, int i) {
        C0873 c0873;
        Object obj;
        if (i >= c0752.f2023.size()) {
            return interfaceC0880;
        }
        List<Field> list = (List) c0752.f2023.get(i);
        C0873 c08732 = (C0873) interfaceC0880;
        Object objM11046 = c08732.m11046();
        ArrayList arrayListM10984 = m10984(objM11046, true, true, true);
        if (arrayListM10984 == null) {
            AbstractC0522.m10901(this.f1831, StringFog.decrypt("R/VQiWpvrtIizk+AZX6owmviTsxmaev7Y/0MzHt+qNNr+0WIKQ==\n", "Ao0g7Akby7Y=\n") + objM11046.getClass());
            return null;
        }
        Iterator it = arrayListM10984.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (objM11046 != null) {
                try {
                    if (objM11046 instanceof Collection) {
                        c0873 = new C0873((Collection) objM11046, next, c08732);
                    } else if (objM11046 instanceof Map) {
                        c0873 = new C0873((Map) objM11046, next, c08732);
                    } else {
                        c0873 = objM11046.getClass().isArray() ? new C0873(new ArrayList(Arrays.asList(objM11046)), next, c08732) : null;
                    }
                    for (Field field : list) {
                        if (WeakReference.class.isAssignableFrom(field.getType())) {
                            obj = ((WeakReference) field.get(next)).get();
                        } else {
                            obj = field.get(next);
                        }
                        C0873 c08733 = new C0873(field, next, c0873);
                        next = obj;
                        c0873 = c08733;
                    }
                    if (c0873 != null) {
                        return m10986(c0873, c0752, i + 1);
                    }
                    continue;
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final InterfaceC0880 m10988(Object obj, C0771 c0771) {
        InterfaceC0880 interfaceC0880M10986;
        boolean zMo10780;
        Object obj2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Class<?> cls = obj.getClass();
        C0796 c0796 = c0771.f2097;
        c0796.f2161 = cls;
        C0752 c0752 = (C0752) this.f1830.get(c0796);
        if (c0752 != null) {
            try {
                Object obj3 = obj;
                C0873 c0873 = null;
                for (Field field : (List) c0752.f2023.get(0)) {
                    if (WeakReference.class.isAssignableFrom(field.getType())) {
                        obj2 = ((WeakReference) field.get(obj3)).get();
                    } else {
                        obj2 = field.get(obj3);
                    }
                    C0873 c08732 = new C0873(field, obj3, c0873);
                    obj3 = obj2;
                    c0873 = c08732;
                }
                interfaceC0880M10986 = m10986(c0873, c0752, 1);
            } catch (Exception e) {
                String str = this.f1831;
                AbstractC0522.m10910(str, str, StringFog.decrypt("MIPK91mSFYEBhdH2TJI9hh+U2+xt2xeIEdHe6kTfUpQUhdA=\n", "dfG4mCuycuQ=\n"), e, null, false);
                interfaceC0880M10986 = null;
            }
            if (interfaceC0880M10986 != null) {
                try {
                    zMo10780 = c0771.f2096.mo10780(interfaceC0880M10986);
                } catch (Exception unused) {
                    zMo10780 = false;
                }
                if (zMo10780) {
                    m10989(interfaceC0880M10986, obj, AbstractC1169.m11281("Ebo=\n", "fMn2MGYNbPo=\n", new StringBuilder().append(StringFog.decrypt("8+a8jJYipOv65OmSk3aqufzn6Q==\n", "lYnJ4vICwpk=\n")).append(System.currentTimeMillis() - jCurrentTimeMillis)));
                    return interfaceC0880M10986;
                }
            }
            AbstractC0522.m10901(this.f1831, obj + StringFog.decrypt("t1zYuK55o/PkD9s=\n", "jXyo2doRg54=\n"));
            this.f1830.remove(c0796);
        }
        C0763 c0763 = new C0763(c0771);
        InterfaceC0880 interfaceC0880M10987 = m10987(obj, c0763, 0, (C0873) null);
        if (interfaceC0880M10987 != null) {
            m10989(interfaceC0880M10987, obj, AbstractC1169.m11281("jN26NadX6naM27Z/sVHq\n", "rLLYX8I0ngU=\n", new StringBuilder().append(StringFog.decrypt("VlxQldQeCcAQ\n", "MDMl+7A+YK4=\n")).append(System.currentTimeMillis() - jCurrentTimeMillis).append(StringFog.decrypt("GfzG9Q==\n", "dI/q1eIqhZk=\n")).append(c0763.f2079.size())));
            this.f1830.put(c0796, c0763.f2080);
            return interfaceC0880M10987;
        }
        m10989((InterfaceC0880) null, obj, AbstractC1169.m11281("2+slbVPySwTb7SknRfRL\n", "+4RHBzaRP3c=\n", new StringBuilder().append(StringFog.decrypt("evZfBO+iralwuUJKqQ==\n", "FJkrJInN2Mc=\n")).append(System.currentTimeMillis() - jCurrentTimeMillis).append(StringFog.decrypt("7fb+5g==\n", "gIXSxhzdQFc=\n")).append(c0763.f2079.size())));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0880 m10985(C0873 c0873, C0763 c0763, int i) {
        C0873 c08732;
        boolean zMo10780;
        Object objM11046 = c0873.m11046();
        if (c0763.f2079.contains(objM11046) || c0763.f2077.contains(objM11046)) {
            return null;
        }
        if (C0771.m11011(i, c0763.f2081.f2097.f2156)) {
            try {
                zMo10780 = c0763.f2081.f2096.mo10780(c0873);
            } catch (Exception unused) {
                zMo10780 = false;
            }
            if (zMo10780) {
                if (c0763.f2078) {
                    c0763.f2076.add(c0873);
                    c0763.f2077.add(objM11046);
                }
                return c0873;
            }
        }
        if (objM11046 instanceof WeakReference) {
            WeakReference weakReference = (WeakReference) objM11046;
            if (weakReference.get() != null && C0771.m11011(i, c0763.f2081.f2097.f2153)) {
                Object obj = weakReference.get();
                if (obj != null ? AbstractC0964.m11148(obj.getClass(), c0763.f2081.f2097.f2158) : false) {
                    return m10987(weakReference.get(), c0763, i + 1, c0873);
                }
            }
        }
        if (objM11046 != null ? AbstractC0964.m11148(objM11046.getClass(), c0763.f2081.f2097.f2158) : false) {
            return m10987(objM11046, c0763, i + 1, c0873);
        }
        if (c0763.f2081.f2097.f2149 && objM11046 != null) {
            c0763.f2079.add(objM11046);
        }
        C0771 c0771 = c0763.f2081;
        ArrayList arrayListM10984 = m10984(objM11046, C0771.m11011(i, c0771.f2097.f2152), C0771.m11011(i, c0771.f2097.f2151), C0771.m11011(i, c0771.f2097.f2150));
        C0752 c0752 = c0763.f2080;
        if (arrayListM10984 == null) {
            return null;
        }
        InterfaceC0880 interfaceC0880M10985 = null;
        for (Object obj2 : arrayListM10984) {
            if (objM11046 == null) {
                c08732 = null;
            } else if (objM11046 instanceof Collection) {
                c08732 = new C0873((Collection) objM11046, obj2, c0873);
            } else if (objM11046 instanceof Map) {
                c08732 = new C0873((Map) objM11046, obj2, c0873);
            } else if (objM11046.getClass().isArray()) {
                c08732 = new C0873(new ArrayList(Arrays.asList(objM11046)), obj2, c0873);
            }
            int i2 = c0752.f2022 + 1;
            c0752.f2022 = i2;
            c0752.f2023.add(i2, new ArrayList());
            interfaceC0880M10985 = m10985(c08732, c0763, i);
            if (interfaceC0880M10985 != null && !c0763.f2078) {
                return interfaceC0880M10985;
            }
            c0752.f2023.remove(c0752.f2022);
            c0752.f2022--;
        }
        return interfaceC0880M10985;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m10984(Object obj, boolean z, boolean z2, boolean z3) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Collection) && z) {
            return new ArrayList((Collection) obj);
        }
        if (obj.getClass().isArray() && z3) {
            return new ArrayList(Arrays.asList(obj));
        }
        if (!(obj instanceof Map) || !z2) {
            return null;
        }
        Map map = (Map) obj;
        ArrayList arrayList = new ArrayList(map.values());
        arrayList.addAll(map.keySet());
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m10983(Object obj, Class cls, String str) {
        String str2;
        if (cls == null || cls.equals(Object.class)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType().equals(String.class)) {
                arrayList.add(field);
            }
        }
        for (Field field2 : (Field[]) arrayList.toArray(new Field[0])) {
            field2.setAccessible(true);
            try {
                str2 = (String) field2.get(obj);
            } catch (Exception unused) {
            }
            if (str2 != null && Pattern.compile(str).matcher(str2).matches()) {
                return str2;
            }
        }
        return m10983(obj, cls.getSuperclass(), str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10989(InterfaceC0880 interfaceC0880, Object obj, String str) {
        if (interfaceC0880 != null) {
            AbstractC0522.m10902(this.f1831, AbstractC0701.m10990("16A=\n", "7YCS180j1m4=\n", new StringBuilder().append(obj), str).append(StringFog.decrypt("ZVrHKK+xHC0=\n", "SXqxScPEeQ0=\n")).append(((C0873) interfaceC0880).m11046()).toString());
        } else {
            AbstractC0522.m10902(this.f1831, obj + StringFog.decrypt("B48=\n", "Pa+i6JpqHsY=\n") + str);
        }
    }
}
