package com.bytedance.adsdk.ugeno.tV;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    private static Map<String, Bc> IlO = new HashMap();

    public static void IlO(List<Bc> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (Bc bc : list) {
            if (bc != null) {
                IlO.put(bc.IlO(), bc);
            }
        }
    }

    public static Bc IlO(String str) {
        return IlO.get(str);
    }
}
