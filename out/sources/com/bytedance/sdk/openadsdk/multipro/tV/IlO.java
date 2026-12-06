package com.bytedance.sdk.openadsdk.multipro.tV;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.vCE;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import java.util.HashSet;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static HashSet<String> IlO = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.tV.IlO.1
        {
            add("app_id");
            add("tt_gdpr");
            add("keywords");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    public static boolean IlO() {
        return cl.IlO() != null;
    }

    private static vCE MY() {
        try {
            if (IlO()) {
                return com.bytedance.sdk.openadsdk.multipro.IlO.IlO.IlO(cl.IlO());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Context EO() {
        return cl.IlO();
    }

    private static String tV() {
        return com.bytedance.sdk.openadsdk.multipro.tV.MY + "/t_sp/";
    }

    private static String MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static synchronized void IlO(String str, String str2, Boolean bool) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.IlO(EO(), str, str2, bool);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    Uri uri = Uri.parse(tV() + "boolean/" + str2 + MY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    vceMY.IlO(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void IlO(String str, String str2, String str3) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.IlO(EO(), str, str2, str3);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    Uri uri = Uri.parse(tV() + "string/" + str2 + MY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    vceMY.IlO(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void IlO(String str, String str2, Integer num) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.IlO(EO(), str, str2, num);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    Uri uri = Uri.parse(tV() + "int/" + str2 + MY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    vceMY.IlO(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void IlO(String str, String str2, Long l) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.IlO(EO(), str, str2, l);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    Uri uri = Uri.parse(tV() + "long/" + str2 + MY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l);
                    vceMY.IlO(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String MY(String str, String str2, String str3) {
        String strIlO;
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    return IlO(EO(), str, str2, str3);
                }
                vCE vceMY = MY();
                if (vceMY != null && (strIlO = vceMY.IlO(Uri.parse(tV() + "string/" + str2 + MY(str)))) != null && !strIlO.equals("null")) {
                    return strIlO;
                }
            } catch (Throwable unused) {
            }
        }
        return str3;
    }

    protected static String IlO(Context context, String str, String str2, String str3) {
        String strIlO = IlO(str, str2);
        if (DmF.Bc(strIlO)) {
            return com.bytedance.sdk.component.IlO.IlO(context, strIlO).IlO(str2, str3);
        }
        SharedPreferences sharedPreferencesIlO = MY.IlO(context, strIlO);
        return sharedPreferencesIlO == null ? str3 : sharedPreferencesIlO.getString(str2, str3);
    }

    public static String IlO(String str, String str2) {
        return IlO.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int IlO(String str, String str2, int i) {
        String strIlO;
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    return IlO(EO(), str, str2, i);
                }
                vCE vceMY = MY();
                if (vceMY != null && (strIlO = vceMY.IlO(Uri.parse(tV() + "int/" + str2 + MY(str)))) != null && !strIlO.equals("null")) {
                    return Integer.parseInt(strIlO);
                }
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    protected static int IlO(Context context, String str, String str2, int i) {
        String strIlO = IlO(str, str2);
        if (DmF.Bc(strIlO)) {
            return com.bytedance.sdk.component.IlO.IlO(context, strIlO).IlO(str2, i);
        }
        SharedPreferences sharedPreferencesIlO = MY.IlO(context, strIlO);
        return sharedPreferencesIlO == null ? i : sharedPreferencesIlO.getInt(str2, i);
    }

    protected static float IlO(Context context, String str, String str2, float f) {
        String strIlO = IlO(str, str2);
        if (DmF.Bc(strIlO)) {
            return com.bytedance.sdk.component.IlO.IlO(context, strIlO).IlO(str2, f);
        }
        SharedPreferences sharedPreferencesIlO = MY.IlO(context, strIlO);
        return sharedPreferencesIlO == null ? f : sharedPreferencesIlO.getFloat(str2, f);
    }

    public static boolean IlO(String str, String str2, boolean z) {
        String strIlO;
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    return IlO(EO(), str, str2, z);
                }
                vCE vceMY = MY();
                if (vceMY != null && (strIlO = vceMY.IlO(Uri.parse(tV() + "boolean/" + str2 + MY(str)))) != null && !strIlO.equals("null")) {
                    return Boolean.parseBoolean(strIlO);
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    protected static boolean IlO(Context context, String str, String str2, boolean z) {
        String strIlO = IlO(str, str2);
        if (DmF.Bc(strIlO)) {
            return com.bytedance.sdk.component.IlO.IlO(context, strIlO).IlO(str2, z);
        }
        SharedPreferences sharedPreferencesIlO = MY.IlO(context, strIlO);
        return sharedPreferencesIlO == null ? z : sharedPreferencesIlO.getBoolean(str2, z);
    }

    public static long IlO(String str, String str2, long j) {
        String strIlO;
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    return IlO(EO(), str, str2, j);
                }
                vCE vceMY = MY();
                if (vceMY != null && (strIlO = vceMY.IlO(Uri.parse(tV() + "long/" + str2 + MY(str)))) != null && !strIlO.equals("null")) {
                    return Long.parseLong(strIlO);
                }
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    protected static long IlO(Context context, String str, String str2, long j) {
        String strIlO = IlO(str, str2);
        if (DmF.Bc(strIlO)) {
            return com.bytedance.sdk.component.IlO.IlO(context, strIlO).IlO(str2, j);
        }
        SharedPreferences sharedPreferencesIlO = MY.IlO(context, strIlO);
        return sharedPreferencesIlO == null ? j : sharedPreferencesIlO.getLong(str2, j);
    }

    public static void MY(String str, String str2) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.MY(EO(), str, str2);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    vceMY.IlO(Uri.parse(tV() + "long/" + str2 + MY(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void IlO(String str) {
        if (IlO()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    MY.MY(EO(), str);
                    return;
                }
                vCE vceMY = MY();
                if (vceMY != null) {
                    vceMY.IlO(Uri.parse(tV() + "clean" + MY(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
