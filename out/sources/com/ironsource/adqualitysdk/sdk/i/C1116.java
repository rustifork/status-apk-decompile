package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ῐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1116 extends AbstractC1111 {
    static {
        StringFog.decrypt("CGbxBFnMBYQL\n", "bwOFSTy4bes=\n");
        StringFog.decrypt("wQgPsds/fnHCHg==\n", "pm17/L5LFh4=\n");
        StringFog.decrypt("NJccO4jGSfwjjRY+uMZi2yKMFT6Z0Q==\n", "V+V5WvyjBJk=\n");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static ArrayList m11229(ArrayList arrayList) {
        C1119 c1119 = (C1119) AbstractC1111.m11219(arrayList, 1, C1119.class);
        return arrayList.get(0) instanceof Class ? AbstractC1118.m11232((Class) AbstractC1111.m11219(arrayList, 0, Class.class), c1119) : AbstractC1118.m11232(AbstractC1111.m11219(arrayList, 0, Object.class).getClass(), c1119);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Method m11231(ArrayList arrayList) {
        C1119 c1119 = (C1119) AbstractC1111.m11219(arrayList, 1, C1119.class);
        if (arrayList.get(0) instanceof Class) {
            ArrayList arrayListM11232 = AbstractC1118.m11232((Class) AbstractC1111.m11219(arrayList, 0, Class.class), c1119);
            if (arrayListM11232.isEmpty()) {
                return null;
            }
            return (Method) arrayListM11232.get(0);
        }
        ArrayList arrayListM112322 = AbstractC1118.m11232(AbstractC1111.m11219(arrayList, 0, Object.class).getClass(), c1119);
        if (arrayListM112322.isEmpty()) {
            return null;
        }
        return (Method) arrayListM112322.get(0);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1132 m11230() {
        return new C1132();
    }
}
