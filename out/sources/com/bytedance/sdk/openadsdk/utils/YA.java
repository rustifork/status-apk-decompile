package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

/* JADX INFO: loaded from: classes9.dex */
public class YA {
    private static String IlO;

    public static boolean EO() {
        return false;
    }

    public static boolean IlO() {
        return com.bytedance.sdk.component.utils.ea.tV() && com.bytedance.sdk.openadsdk.core.DmF.MY().es() && com.bytedance.sdk.openadsdk.core.DmF.MY().AXM();
    }

    public static String IlO(String str) {
        try {
            if (!IlO()) {
                return str;
            }
            String strOeT = com.bytedance.sdk.openadsdk.core.DmF.MY().oeT();
            if (TextUtils.isEmpty(strOeT)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(strOeT)));
            return Uri.parse(str).buildUpon().appendQueryParameter(MY(), strOeT).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String MY() {
        if (TextUtils.isEmpty(IlO)) {
            IlO = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return IlO;
    }
}
