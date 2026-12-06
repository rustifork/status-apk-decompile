package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｺ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1347 {

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static volatile long f4063;

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static volatile JSONObject f4064;

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static JSONObject f4065;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f4092 = StringFog.decrypt("L8IAlDaZW4wCywU=\n", "a6d2/VX8Dvg=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f4091 = StringFog.decrypt("C+zkxA==\n", "ZZuXtFtQMXU=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f4090 = StringFog.decrypt("SQXgeg==\n", "J3KSAlmMZmc=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f4089 = StringFog.decrypt("J35yLw==\n", "ShMTWTiV8ts=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f4088 = StringFog.decrypt("HMb/1g==\n", "cauLviVym+8=\n");

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f4087 = StringFog.decrypt("Ee2iWw==\n", "fIDOLOE/4Qk=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f4086 = StringFog.decrypt("G8gwTA==\n", "dqVEOLwiOs8=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f4085 = StringFog.decrypt("sQ==\n", "xuHnBf8EqmQ=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f4084 = StringFog.decrypt("2A==\n", "sBmIzmfUklY=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f4083 = StringFog.decrypt("h/6m5A==\n", "9JfcgTMiIy0=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f4082 = StringFog.decrypt("vgbJ7w==\n", "yWC6mwdS/x0=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f4081 = StringFog.decrypt("hYTn7Q==\n", "8uKVnj0va60=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f4080 = StringFog.decrypt("dROteA==\n", "AnXeCJiTgNQ=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f4079 = StringFog.decrypt("LElL0A==\n", "Wy8/ow7GfxI=\n");

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f4078 = StringFog.decrypt("M6rImQ==\n", "Xsi77TjzKm0=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f4077 = StringFog.decrypt("yQgHH2U=\n", "pGpzbwxH1dA=\n");

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f4076 = StringFog.decrypt("sgODsQ==\n", "32H3wcwwDf4=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f4075 = StringFog.decrypt("bZGhboc=\n", "APPSHu7/89k=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f4074 = StringFog.decrypt("FGN02w==\n", "eQEHq1Vyk+w=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f4073 = StringFog.decrypt("K+Pphg==\n", "RoGH6abepKI=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f4072 = StringFog.decrypt("ueQsfQ==\n", "1IZDE1sC4NU=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f4071 = StringFog.decrypt("o3olOw==\n", "zhhGWFlQ94w=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f4070 = StringFog.decrypt("Wxw9GQ==\n", "Nn5OdkDEqJM=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f4069 = StringFog.decrypt("O4qmzQ==\n", "VujVo5taers=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f4068 = StringFog.decrypt("bFpyyg==\n", "Di4Cphp25oU=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f4067 = StringFog.decrypt("IOewTg==\n", "QpPcOJnR/U0=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static JSONObject f4066 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized void m11379(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics;
        if (context != null) {
            try {
                windowManager = (WindowManager) context.getSystemService(StringFog.decrypt("ghoIgapg\n", "9XNm5cUX+yM=\n"));
            } finally {
            }
            if (windowManager != null && Build.VERSION.SDK_INT >= 30) {
                try {
                    Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                    if (bounds != null) {
                        m11384(bounds.height(), bounds.width());
                        return;
                    }
                } catch (Throwable th) {
                    String str = f4092;
                    AbstractC0522.m10910(str, str, StringFog.decrypt("mjaU9zZZ27f/I4PsMBDcvv8zj/YgFsWUujCU8ScKkr+tK4u4MxDcvbAzq/kqHter\n", "30TmmER5stk=\n"), th, null, false);
                }
            }
            Resources resources = context.getResources();
            if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                m11384(displayMetrics.heightPixels, displayMetrics.widthPixels);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m11381(JSONObject jSONObject) {
        try {
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (totalRxBytes != -1) {
                long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                jSONObject.put(f4091, Math.round((1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis)) * (totalRxBytes2 - totalRxBytes)));
                jSONObject.put(f4090, totalRxBytes2);
            }
        } catch (Throwable th) {
            String str = f4092;
            AbstractC0522.m10910(str, str, StringFog.decrypt("wzgCU3phS0ryPhlSb2FPX/NqEVJsYUJK8j0fTmNhWVznLRU=\n", "hkpwPAhBLC8=\n"), th, null, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized JSONObject m11383() {
        if (f4066 == null) {
            JSONObject jSONObject = new JSONObject();
            f4066 = jSONObject;
            try {
                jSONObject.put(f4085, -1);
                f4066.put(f4084, -1);
            } catch (JSONException unused) {
            }
        }
        return f4066;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized void m11385(Activity activity) {
        if (activity != null) {
            m11379(activity.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11384(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        try {
            JSONObject jSONObjectM11383 = m11383();
            jSONObjectM11383.put(f4085, i2);
            jSONObjectM11383.put(f4084, i);
        } catch (Throwable th) {
            String str = f4092;
            AbstractC0522.m10910(str, str, StringFog.decrypt("ht9p5V4MYfa32XLkSwxh8LHIfuQMX3vppg==\n", "w60biiwsEpM=\n"), th, null, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m11380(Context context) throws JSONException {
        JSONObject jSONObject;
        if (f4064 != null) {
            C1095 c1095 = (C1095) AbstractC1094.m11178();
            synchronized (c1095) {
                jSONObject = c1095.f2635;
            }
            if (SystemClock.elapsedRealtime() - f4063 >= (jSONObject == null ? 0 : Math.max(0, jSONObject.optInt(c1095.f3238, 0)))) {
            }
        } else {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService(StringFog.decrypt("r21K5Q==\n", "2AQsjLTi/z4=\n"))).getConnectionInfo();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(f4079, System.currentTimeMillis());
            if (connectionInfo != null) {
                jSONObject2.put(f4082, connectionInfo.getSupplicantState());
                if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                    jSONObject2.put(f4081, connectionInfo.getRssi());
                    jSONObject2.put(f4080, connectionInfo.getLinkSpeed());
                }
            }
            f4064 = jSONObject2;
            f4063 = SystemClock.elapsedRealtime();
        }
        return AbstractC1138.m11246(f4064, false);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11386(Context context, JSONObject jSONObject) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(StringFog.decrypt("/NnqDxgalJI=\n", "nbqeZm5z4Os=\n"));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(f4089, memoryInfo.availMem / 1048576);
            jSONObject.put(f4088, memoryInfo.threshold / 1048576);
            boolean z = memoryInfo.lowMemory;
            if (z) {
                jSONObject.put(f4087, z);
            }
            jSONObject.put(f4086, memoryInfo.totalMem / 1048576);
        } catch (Throwable th) {
            AbstractC0522.m10901(f4092, StringFog.decrypt("zhmXD2wNsqz/H4wOeQ24rOYElxk+WKao7A7fQA==\n", "i2vlYB4t1ck=\n") + th.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static int m11382(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(StringFog.decrypt("/NnqDxgalJI=\n", "nbqeZm5z4Os=\n"));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return (int) (memoryInfo.availMem / 1048576);
        } catch (Throwable th) {
            AbstractC0522.m10901(f4092, StringFog.decrypt("e6IaLXzJvGxKpAEsacm6f1+5BCNshb4pU7UFLXyQ4Sk=\n", "PtBoQg7p2wk=\n") + th.getLocalizedMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11387(JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (AbstractC1347.class) {
            jSONObject2 = f4065;
        }
        AbstractC1138.m11248(jSONObject, AbstractC1138.m11246(jSONObject2, false), false);
    }
}
