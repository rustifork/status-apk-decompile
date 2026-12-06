package com.bytedance.sdk.openadsdk.kBB.IlO;

import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    public static String EO = "engaged_view";
    public static boolean IlO = false;
    public static int MY = 6;

    public static void IlO(oeT oet) {
        MY myEO = EO(oet);
        if (myEO == null) {
            return;
        }
        myEO.IlO();
    }

    public static void MY(oeT oet) {
        MY myEO = EO(oet);
        if (myEO == null) {
            return;
        }
        myEO.MY();
    }

    public static void IlO(oeT oet, int i) {
        MY myEO = EO(oet);
        if (myEO == null || myEO.EO()) {
            return;
        }
        myEO.IlO(i);
    }

    public static void IlO(oeT oet, boolean z) {
        MY myEO = EO(oet);
        if (myEO == null || myEO.EO()) {
            return;
        }
        myEO.IlO(z);
        myEO.IlO(z ? 4 : 8);
    }

    private static MY EO(oeT oet) {
        if (oet == null || !oet.CL()) {
            return null;
        }
        return oet.Yq();
    }
}
