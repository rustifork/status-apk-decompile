package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class rp {
    public static void IlO(String str) {
        IlO("any_door_id", str);
    }

    public static String IlO() {
        return MY("any_door_id", null);
    }

    private static void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }

    private static String MY(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
