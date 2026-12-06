package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private static long EO = 0;
    static int IlO = -1;
    static float MY;

    private static void IlO(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            IlO = 1;
        } else {
            IlO = 0;
        }
        MY = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
    }

    public static IlO IlO() {
        if (EO == 0 || SystemClock.elapsedRealtime() - EO > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.cl.IlO().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                IlO(intentRegisterReceiver);
                EO = SystemClock.elapsedRealtime();
            }
        }
        IlO ilO = new IlO(IlO, MY);
        int i = ilO.IlO;
        float f = ilO.MY;
        return ilO;
    }

    public static class IlO {
        public final int IlO;
        public final float MY;

        public IlO(int i, float f) {
            this.IlO = i;
            this.MY = f;
        }
    }
}
