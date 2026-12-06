package com.bytedance.sdk.component.vCE.IlO.MY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.IlO.Cc;
import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static long IlO(int i, Context context) {
        return MY(i, context);
    }

    private static long MY(int i, Context context) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            if (jFreeMemory <= 10) {
                return Math.min(i, 10);
            }
            return Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        if (j <= 10) {
            return Math.min(i, 10);
        }
        return Math.min(j * 10, i);
    }

    public static boolean IlO() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.IlO())) ? false : true;
    }

    public static boolean MY() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.MY())) ? false : true;
    }

    public static boolean EO() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.tV())) ? false : true;
    }

    public static boolean tV() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.Cc())) ? false : true;
    }

    public static boolean Cc() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.EO())) ? false : true;
    }

    public static boolean vCE() {
        Cc ccTV = lEW.Bc().tV();
        return (ccTV == null || TextUtils.isEmpty(ccTV.vCE())) ? false : true;
    }
}
