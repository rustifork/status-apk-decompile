package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static Boolean IlO;

    public static void IlO() {
        IlO = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_info", "is_support_multi_process", Boolean.TRUE);
    }

    public static void MY() {
        IlO = Boolean.FALSE;
        BinderPoolService.IlO = true;
    }

    public static boolean EO() {
        Boolean bool = IlO;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!bWL.Cc()) {
            return false;
        }
        if (IlO == null) {
            IlO = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_info", "is_support_multi_process", false));
        }
        return IlO.booleanValue();
    }
}
