package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.cl;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static String IlO = "com.bytedance.openadsdk";
    public static String MY = "content://" + IlO + ".TTMultiProvider";

    static {
        IlO();
    }

    public static void IlO() {
        if (cl.IlO() != null) {
            IlO = cl.IlO().getPackageName();
            MY = "content://" + IlO + ".TTMultiProvider";
        }
    }
}
