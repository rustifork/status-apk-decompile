package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ऽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0716 extends AbstractC1111 {
    static {
        StringFog.decrypt("20tfY975Ih8=\n", "vC4rJbecTns=\n");
        StringFog.decrypt("IGzWyirXCn80\n", "RwmijEOyZhs=\n");
        StringFog.decrypt("R79NvhDuuJdms1yUHdOtt1mqXA==\n", "INo5+Hmcy+M=\n");
        StringFog.decrypt("GCknwjAaqAQ5JTboPT+yBBccIeE/AaM=\n", "f0xThFlo23A=\n");
        StringFog.decrypt("gvBDiwCk4b6E7kKuEafloojuQo8G\n", "4YIm6nTBp9c=\n");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Field m10992(ArrayList arrayList) {
        Field[] fields;
        Class cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
        String str = (String) AbstractC1111.m11219(arrayList, 1, String.class);
        C0757 c0757 = C0904.m11061().f2482;
        synchronized (C0757.class) {
            if (c0757.f2028 == null) {
                c0757.f2028 = new ArrayList();
            }
            c0757.f2028.clear();
            ArrayList arrayList2 = c0757.f2028;
            try {
                fields = cls.getDeclaredFields();
            } catch (Error unused) {
                fields = cls.getFields();
            }
            for (Field field : fields) {
                if (field.getType().getName().toLowerCase().startsWith(str.toLowerCase())) {
                    field.setAccessible(true);
                    arrayList2.add(field);
                }
            }
            if (c0757.f2028.isEmpty()) {
                return null;
            }
            return (Field) c0757.f2028.get(0);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Field m10993(ArrayList arrayList) {
        if (!(arrayList.get(0) instanceof Class)) {
            Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
            return C0904.m11061().f2482.m11009(objM11219.getClass(), (Class) AbstractC1111.m11219(arrayList, 1, Class.class));
        }
        Class cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
        if (arrayList.get(1) instanceof Class) {
            return C0904.m11061().f2482.m11009(cls, (Class) AbstractC1111.m11219(arrayList, 1, Class.class));
        }
        return C0904.m11061().f2482.m11008(cls, (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List m10994(ArrayList arrayList) {
        if (!(arrayList.get(0) instanceof Class)) {
            Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
            boolean zBooleanValue = arrayList.size() > 1 ? ((Boolean) AbstractC1111.m11219(arrayList, 1, Boolean.class)).booleanValue() : false;
            C0757 c0757 = C0904.m11061().f2482;
            return Arrays.asList(C0757.m11007(objM11219.getClass(), zBooleanValue, -1, null));
        }
        if (arrayList.size() <= 1) {
            return new ArrayList();
        }
        Class cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
        C0774 c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
        C0757 c07572 = C0904.m11061().f2482;
        ArrayList arrayList2 = new ArrayList();
        c07572.m11010(cls, c0774, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Field m10996(ArrayList arrayList) {
        return C0904.m11061().f2482.m11008((Class) AbstractC1111.m11219(arrayList, 0, Class.class), (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C0811 m10995() {
        C0757 c0757 = C0904.m11061().f2482;
        return new C0811();
    }
}
