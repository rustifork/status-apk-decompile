package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class xF {
    public static boolean IlO(Context context) {
        return EO(context) != 0;
    }

    public static int MY(Context context) {
        int iEO = EO(context);
        if (iEO == 1) {
            return 0;
        }
        if (iEO == 4) {
            return 1;
        }
        if (iEO == 5) {
            return 4;
        }
        if (iEO != 6) {
            return iEO;
        }
        return 6;
    }

    public static int EO(Context context) {
        return wPn.IlO(context, 60000L);
    }

    public static boolean tV(Context context) {
        return EO(context) == 4;
    }

    public static boolean Cc(Context context) {
        return EO(context) == 5;
    }

    public static boolean vCE(Context context) {
        return EO(context) == 6;
    }

    public static String Bc(Context context) {
        int iEO = EO(context);
        if (iEO == 2) {
            return "2g";
        }
        if (iEO == 3) {
            return "3g";
        }
        if (iEO == 4) {
            return "wifi";
        }
        if (iEO == 5) {
            return "4g";
        }
        if (iEO == 6) {
            return "5g";
        }
        return "mobile";
    }

    public static boolean IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public static boolean lEW(Context context) {
        if (context == null) {
            return false;
        }
        int iEO = EO(context);
        return iEO == 2 || iEO == 3 || iEO == 4 || iEO == 5 || iEO == 6;
    }
}
