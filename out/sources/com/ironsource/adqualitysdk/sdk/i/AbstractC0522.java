package com.ironsource.adqualitysdk.sdk.i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Λ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0522 {
    static {
        StringFog.decrypt("rwBTNj8OJSCFFxwZCDAlM4obSCE=\n", "5nI8WGxhUFI=\n");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m10901(String str, String str2) {
        m10910(str, str, str2, null, null, false);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m10902(String str, String str2) {
        m10909(str, str, str2, null, false);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m10905() {
        boolean z;
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            z = c1341M11361.f4052;
        }
        return z;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ISAdQualityLogLevel m10906() {
        ISAdQualityLogLevel iSAdQualityLogLevel;
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            iSAdQualityLogLevel = c1341M11361.f4051;
        }
        return iSAdQualityLogLevel;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m10903(String str, String str2) {
        m10910(str, str, str2, null, null, true);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10912(String str, String str2, boolean z) {
        m10910(str, str, str2, null, null, z);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m10904(String str, String str2, String str3, boolean z) {
        if (m10905()) {
            Log.v(m10907(str), str3);
        } else if (z && m10906().shouldPrintLog(ISAdQualityLogLevel.VERBOSE)) {
            Log.v(m10907(str2), str3);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10910(String str, String str2, String str3, Throwable th, AbstractC0817 abstractC0817, boolean z) {
        if (m10905()) {
            String strM10907 = m10907(str);
            if (abstractC0817 != null) {
                str3 = str3 + "\n" + abstractC0817;
            }
            Log.e(strM10907, str3, th);
            return;
        }
        if (z && m10906().shouldPrintLog(ISAdQualityLogLevel.ERROR)) {
            String strM109072 = m10907(str2);
            if (abstractC0817 != null) {
                str3 = str3 + "\n" + abstractC0817;
            }
            Log.e(strM109072, str3, th);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10911(String str, String str2, String str3, boolean z) {
        if (m10905()) {
            Log.i(m10907(str), str3);
        } else if (z && m10906().shouldPrintLog(ISAdQualityLogLevel.INFO)) {
            Log.i(m10907(str2), str3);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10908(String str, String str2) {
        m10909(str, str, str2, null, true);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10909(String str, String str2, String str3, Object obj, boolean z) {
        if (obj != null) {
            str3 = str3 + "\n" + obj.toString();
        }
        if (m10905()) {
            Log.d(m10907(str), str3);
        } else if (z && m10906().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
            Log.d(m10907(str2), str3);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m10907(String str) {
        return AbstractC0542.m10928("Cep2y9tparAj/Tnk7FdqoyzxbdyyJg==\n", "QJgZpYgGH8I=\n", new StringBuilder(), str);
    }
}
