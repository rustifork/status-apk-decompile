package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ῑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1111 {
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m11218(List list, int i, Class cls) {
        Object obj = list.get(i);
        return obj == null || cls.isAssignableFrom(obj.getClass());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m11219(List list, int i, Class cls) {
        Object obj = list.get(i);
        if (obj == null || cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        throw new ClassCastException(StringFog.decrypt("seAo/pv7rdyT8jKw\n", "8oFGkPSPjb8=\n") + obj.getClass().getName() + StringFog.decrypt("MHh/9w==\n", "EAwQ15fEZlI=\n") + cls.getName());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List m11220(List list, int i) {
        return (list.size() <= i || !m11218(list, i, List.class)) ? new ArrayList() : (List) m11219(list, i, List.class);
    }
}
