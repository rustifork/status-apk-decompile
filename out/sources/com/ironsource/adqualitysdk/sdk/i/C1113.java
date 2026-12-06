package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ΐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1113 extends AbstractC1111 {
    static {
        StringFog.decrypt("PZZ8\n", "U/MLrJHxX4Y=\n");
        StringFog.decrypt("zpcGWQ==\n", "rf9nK05BPmA=\n");
        StringFog.decrypt("1NU/nVCxBTvQ\n", "tadN/CnlfEs=\n");
        StringFog.decrypt("eq0lh2MVFHBmgiqWaA44\n", "Fc9P4gBhXBE=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m11228(C1212 c1212, ArrayList arrayList) {
        int i = 0;
        Class cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 1) {
            arrayList2 = (List) AbstractC1111.m11219(arrayList, 1, List.class);
        }
        Constructor<?> constructor = null;
        List list = arrayList.size() > 2 ? (List) AbstractC1111.m11219(arrayList, 2, List.class) : null;
        try {
            if (list != null) {
                Class<?>[] clsArr = new Class[list.size()];
                list.toArray(clsArr);
                String str = AbstractC0964.f2663;
                return cls.getConstructor(clsArr).newInstance(arrayList2.toArray());
            }
            String str2 = AbstractC0964.f2663;
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                Constructor<?> constructor2 = constructors[i];
                if (constructor2.getParameterTypes().length == arrayList2.size() && AbstractC0964.m11149(constructor2.getParameterTypes(), arrayList2)) {
                    constructor = constructor2;
                    break;
                }
                i++;
            }
            return constructor.newInstance(arrayList2.toArray());
        } catch (Exception e) {
            throw new C1305(c1212, c1212.f3720, StringFog.decrypt("aiJzEor9VP5KMXUUlroX4konIQ==\n", "L1ABffjdN4w=\n") + cls.getName() + StringFog.decrypt("1Ua0DxlPV5mSQv0=\n", "9THde3FvNus=\n") + arrayList2 + (list != null ? StringFog.decrypt("Bb2NTni88IdWr4ZZeA==\n", "JdzjKljfnOY=\n") + list : ""), e);
        }
    }
}
