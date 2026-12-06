package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.IlO$IlO, reason: collision with other inner class name */
    static class C0244IlO {
        static final Random IlO = IlO.EO();
    }

    public static JSONObject IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return IlO(jSONObject.toString());
    }

    public static JSONObject IlO(String str) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                try {
                    String strMY = MY(str);
                    if (!TextUtils.isEmpty(strMY)) {
                        jSONObject.put("message", strMY);
                        jSONObject.put("cypher", 3);
                        return jSONObject;
                    }
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                } catch (Throwable th) {
                    th.getMessage();
                }
            } catch (Throwable unused) {
                jSONObject.put("message", str);
                jSONObject.put("cypher", 0);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public static String MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strIlO = IlO();
        String strIlO2 = IlO(strIlO, 32);
        String strMY = MY();
        String strIlO3 = (strIlO2 == null || strMY == null) ? null : com.bytedance.sdk.component.tV.IlO.IlO(str, strMY, strIlO2);
        StringBuilder sb = new StringBuilder(ExifInterface.GPS_MEASUREMENT_3D);
        sb.append(strIlO).append(strMY).append(strIlO3);
        return sb.toString();
    }

    public static String EO(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strIlO = IlO(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strIlO == null) ? str : com.bytedance.sdk.component.tV.IlO.MY(str.substring(49), strSubstring, strIlO);
    }

    public static String IlO() {
        String strIlO = IlO(16);
        if (strIlO == null || strIlO.length() != 32) {
            return null;
        }
        return strIlO;
    }

    public static String IlO(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String MY() {
        String strIlO = IlO(8);
        if (strIlO == null || strIlO.length() != 16) {
            return null;
        }
        return strIlO;
    }

    public static String IlO(int i) {
        try {
            byte[] bArr = new byte[i];
            C0244IlO.IlO.nextBytes(bArr);
            return Cc.IlO(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Random EO() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }
}
