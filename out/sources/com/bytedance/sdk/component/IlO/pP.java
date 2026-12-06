package com.bytedance.sdk.component.IlO;

import android.text.TextUtils;
import com.amazon.a.a.o.b.f;

/* JADX INFO: loaded from: classes9.dex */
class pP {
    private static boolean IlO;

    static String IlO(Throwable th) {
        return "{\"code\":" + (th instanceof es ? ((es) th).IlO : 0) + "}";
    }

    static String IlO(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        if (!IlO) {
            strSubstring = "";
        } else {
            strSubstring = str.substring(1, str.length() - 1);
        }
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (!strSubstring.isEmpty()) {
            return strConcat + f.f4369a + strSubstring + "}";
        }
        return strConcat + "}";
    }

    static String IlO() {
        return "";
    }

    static void IlO(boolean z) {
        IlO = z;
    }
}
