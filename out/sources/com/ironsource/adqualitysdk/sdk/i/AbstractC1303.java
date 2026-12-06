package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻤ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1303 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static WeakReference f3976;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11318(String str, String str2, Throwable th, boolean z) {
        try {
            m11319(str, str2, th, z, false, false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11319(String str, String str2, Throwable th, boolean z, boolean z2, boolean z3) {
        try {
            if (z) {
                AbstractC0522.m10912(str, str2, z3);
                if (th != null) {
                    AbstractC0522.m10910(str, str, StringFog.decrypt("Y9UFEVAumqc=\n", "J7BxcDlC6Z0=\n"), th, null, z3);
                }
            } else {
                AbstractC0522.m10910(str, str, str2, th, null, z3);
            }
            m11317(str, str2, StringFog.decrypt("PKieneG7cWAD4A==\n", "aNr//oTZEAM=\n") + str, th, null, null, false, z2, z3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11317(String str, String str2, String str3, Throwable th, AbstractC0817 abstractC0817, JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        String str4;
        String stackTraceString;
        if (z) {
            try {
                String str5 = str3 + StringFog.decrypt("WA==\n", "Ylt8TdxrO5U=\n") + str;
                AbstractC0522.m10910(str, str, str2 + StringFog.decrypt("YjFX1xpRJA==\n", "Qhk0uH40BL0=\n") + str5 + StringFog.decrypt("7A==\n", "xZ9TzQ1u7Rs=\n"), th, abstractC0817, z3);
                str4 = str5;
            } catch (Throwable unused) {
                return;
            }
        } else {
            str4 = str3;
        }
        C1134 c1134 = (C1134) f3976.get();
        if (c1134 != null) {
            if (abstractC0817 != null) {
                stackTraceString = abstractC0817.toString();
            } else if (th instanceof AbstractC0817) {
                stackTraceString = th.toString();
            } else {
                stackTraceString = Log.getStackTraceString(th);
            }
            c1134.m11241(str, str2, str4, stackTraceString, jSONObject, z2);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11316(String str, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            String str5 = str3 + StringFog.decrypt("yA==\n", "8jM9Q5QJ+cI=\n") + str;
            AbstractC0522.m10912(str, StringFog.decrypt("CS9PocKKPOw4NR0=\n", "TF09zrCqS4U=\n") + str5 + StringFog.decrypt("iXeNEwj/J9Tdd4wJQw==\n", "qR7jZ22YVbU=\n"), false);
            AbstractC0522.m10912(str, str2 + (str4 != null ? "\n".concat(str4) : ""), false);
            C1134 c1134 = (C1134) f3976.get();
            if (c1134 != null) {
                c1134.m11241(str, str2, str5, str4, null, false);
            }
        } catch (Throwable unused) {
        }
    }
}
