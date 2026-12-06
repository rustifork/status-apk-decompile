package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amazon.a.a.h.a;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class rp {
    private static String EO;
    private static String IlO;
    private static String MY;
    private static boolean tV;

    private static Context tV(Context context) {
        return context == null ? cl.IlO() : context;
    }

    public static String IlO(Context context) {
        if (!TextUtils.isEmpty(IlO)) {
            return IlO;
        }
        vCE(context);
        return IlO;
    }

    public static String MY(Context context) {
        if (MY == null && !tV) {
            synchronized (rp.class) {
                if (!tV) {
                    Cc(context);
                }
            }
        }
        return MY;
    }

    public static String EO(Context context) {
        if (TextUtils.isEmpty(EO) && !tV) {
            synchronized (rp.class) {
                if (!tV) {
                    Cc(context);
                }
            }
        }
        return EO;
    }

    public static void IlO(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(IlO)) {
                IlO = str;
            }
            IlO();
        }
        if (TextUtils.isEmpty(IlO)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.DmF.EO.MY(IlO);
        EV.IlO(IlO);
    }

    private static void Cc(Context context) {
        Context contextTV;
        if (tV || (contextTV = tV(context)) == null) {
            return;
        }
        MY = String.valueOf(Build.TIME);
        EO = EO.IlO(contextTV).MY("uuid", (String) null);
        tV = true;
    }

    private static void vCE(Context context) {
        Context contextTV = tV(context);
        if (contextTV == null) {
            return;
        }
        String strMY = EO.IlO(contextTV).MY("abcd", (String) null);
        if (TextUtils.isEmpty(strMY)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strMY);
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 3) {
                String strEO = com.bytedance.sdk.component.utils.IlO.EO(strOptString);
                if (TextUtils.isEmpty(strEO)) {
                    return;
                }
                IlO = new JSONObject(strEO).optString("abcd");
                IlO();
            }
        } catch (Throwable unused) {
        }
    }

    public static void IlO() {
        if (TextUtils.isEmpty(IlO)) {
            return;
        }
        mmj.MY(new com.bytedance.sdk.component.lEW.lEW("update_did") { // from class: com.bytedance.sdk.openadsdk.core.rp.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(a.b, SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", rp.IlO);
                    EO.IlO(cl.IlO()).IlO("abcd", com.bytedance.sdk.component.utils.IlO.IlO(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static String MY() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(string)) {
                return "zh";
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }
}
