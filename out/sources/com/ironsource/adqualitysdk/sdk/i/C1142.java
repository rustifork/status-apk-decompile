package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⅴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1142 extends AbstractC1111 {
    static {
        StringFog.decrypt("U0Oe\n", "PiLuyVUD4+k=\n");
        StringFog.decrypt("ycGL40FTOw==\n", "r675piAwUyo=\n");
        StringFog.decrypt("02DKSopZ\n", "tQmmPu8rEcs=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m11249(C1212 c1212, ArrayList arrayList) {
        List list = (List) AbstractC1111.m11219(arrayList, 0, List.class);
        C1143 c1143 = (C1143) AbstractC1111.m11219(arrayList, 1, C1143.class);
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            if (AbstractC1111.m11218(arrayList, 2, C1212.class)) {
                c1212 = (C1212) AbstractC1111.m11219(arrayList, 2, C1212.class);
                if (arrayList.size() > 3) {
                    arrayList2 = AbstractC1111.m11220(arrayList, 3);
                }
            } else {
                arrayList2 = AbstractC1111.m11220(arrayList, 2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList2.add(0, list.get(i));
            C0903 c0903 = c1212.f3720;
            c1143.getClass();
            arrayList3.add(c1143.m11251(c0903, c0903.f2477, c1212, arrayList2).f3103);
            arrayList2.remove(0);
        }
        return arrayList3;
    }
}
