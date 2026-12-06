package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public class kBB {
    public static String IlO(Context context) {
        int iIlO = com.bytedance.sdk.component.utils.wPn.IlO(context, 0L);
        if (iIlO == 2) {
            return "2g";
        }
        if (iIlO == 3) {
            return "3g";
        }
        if (iIlO == 4) {
            return "wifi";
        }
        if (iIlO == 5) {
            return "4g";
        }
        if (iIlO == 6) {
            return "5g";
        }
        return "mobile";
    }
}
