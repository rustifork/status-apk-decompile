package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ย, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0757 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public ArrayList f2028;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public C0774 f2029;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public C0764 f2030;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Field m11009(Class cls, Class cls2) {
        Field fieldM11008;
        synchronized (AbstractC0401.class) {
            if (this.f2029 == null) {
                this.f2029 = new C0774();
            }
            C0774 c0774 = this.f2029;
            c0774.f2102 = cls2;
            fieldM11008 = m11008(cls, c0774);
        }
        return fieldM11008;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Field m11008(Class cls, C0774 c0774) {
        synchronized (AbstractC0401.class) {
            if (this.f2028 == null) {
                this.f2028 = new ArrayList();
            }
            this.f2028.clear();
            m11010(cls, c0774, this.f2028);
            if (this.f2028.isEmpty()) {
                return null;
            }
            return (Field) this.f2028.get(0);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11010(Class cls, C0774 c0774, ArrayList arrayList) {
        synchronized (C0757.class) {
            if (this.f2030 == null) {
                this.f2030 = new C0764();
            }
            C0764 c0764 = this.f2030;
            c0764.f2083 = c0774;
            c0764.f2082 = c0774.f2101;
            m11006(cls, c0764, arrayList);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Field[] m11007(Class cls, boolean z, int i, List list) {
        while (cls != null && !AbstractC0964.m11148(cls, list)) {
            cls = cls.getSuperclass();
        }
        Field[] fieldArr = new Field[0];
        if (cls == null) {
            return fieldArr;
        }
        Field[] declaredFields = new Field[0];
        Field[] fields = new Field[0];
        try {
            declaredFields = cls.getDeclaredFields();
        } catch (Error unused) {
        }
        try {
            fields = cls.getFields();
        } catch (Error unused2) {
        }
        String str = AbstractC0964.f2663;
        int length = declaredFields.length;
        int length2 = fields.length;
        Field[] fieldArr2 = new Field[length + length2];
        System.arraycopy(declaredFields, 0, fieldArr2, 0, length);
        System.arraycopy(fields, 0, fieldArr2, length, length2);
        if (!z) {
            return fieldArr2;
        }
        Class superclass = cls.getSuperclass();
        for (int i2 = 0; superclass != null && i2 != i; i2++) {
            try {
                Field[] declaredFields2 = superclass.getDeclaredFields();
                int length3 = fieldArr2.length;
                int length4 = declaredFields2.length;
                Field[] fieldArr3 = new Field[length3 + length4];
                System.arraycopy(fieldArr2, 0, fieldArr3, 0, length3);
                System.arraycopy(declaredFields2, 0, fieldArr3, length3, length4);
                fieldArr2 = fieldArr3;
            } catch (Error unused3) {
            }
            try {
                Field[] fields2 = superclass.getFields();
                int length5 = fieldArr2.length;
                int length6 = fields2.length;
                Field[] fieldArr4 = new Field[length5 + length6];
                System.arraycopy(fieldArr2, 0, fieldArr4, 0, length5);
                System.arraycopy(fields2, 0, fieldArr4, length5, length6);
                fieldArr2 = fieldArr4;
            } catch (Error unused4) {
            }
            superclass = superclass.getSuperclass();
        }
        return fieldArr2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11006(Class cls, C0764 c0764, ArrayList arrayList) {
        Field[] fields;
        boolean zIsAssignableFrom;
        boolean z;
        C0774 c0774 = c0764.f2083;
        if (c0774 != null && (z = c0774.f4107)) {
            fields = m11007(cls, z, c0774.f4106, null);
        } else {
            try {
                fields = cls.getDeclaredFields();
            } catch (Error unused) {
                fields = cls.getFields();
            }
        }
        for (Field field : fields) {
            if (c0764.f2083 != null) {
                int modifiers = field.getModifiers();
                int i = c0764.f2083.f4105;
                if ((modifiers & i) == i) {
                    int modifiers2 = field.getModifiers();
                    C0774 c07742 = c0764.f2083;
                    if ((modifiers2 & c07742.f4104) == 0 && !c07742.f2099.contains(field.getType())) {
                        C0774 c07743 = c0764.f2083;
                        if (c07743.f2100) {
                            zIsAssignableFrom = field.getType().equals(c0764.f2083.f2102);
                        } else {
                            zIsAssignableFrom = c07743.f2102.isAssignableFrom(field.getType());
                        }
                        if (zIsAssignableFrom) {
                            int i2 = c0764.f2082;
                            if (i2 != 0) {
                                c0764.f2082 = i2 - 1;
                            } else {
                                field.setAccessible(true);
                                arrayList.add(field);
                            }
                        }
                    }
                }
            }
        }
    }
}
