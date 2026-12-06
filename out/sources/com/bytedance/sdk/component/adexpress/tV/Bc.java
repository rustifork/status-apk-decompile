package com.bytedance.sdk.component.adexpress.tV;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.pP;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private static boolean IlO;

    public static int IlO(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static float IlO(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().MY();
        }
        return (f * tV(context)) + 0.5f;
    }

    public static int MY(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().MY();
        }
        float fTV = tV(context);
        if (fTV <= 0.0f) {
            fTV = 1.0f;
        }
        return (int) ((f / fTV) + 0.5f);
    }

    public static float EO(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().MY();
        }
        return f * tV(context);
    }

    private static float tV(Context context) {
        try {
            if (IlO) {
                context.getClassLoader().loadClass("android.util.DisplayMetrics").getDeclaredMethod("getDeviceDensity", new Class[0]).setAccessible(true);
                return ((Integer) r1.invoke(r0, new Object[0])).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int IlO(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().MY();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int MY(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().MY();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static String EO(Context context) {
        String language;
        try {
            Locale locale = pP.MY(context).getConfiguration().getLocales().get(0);
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return IlO(language);
    }

    private static String IlO(String str) {
        str.hashCode();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }
}
