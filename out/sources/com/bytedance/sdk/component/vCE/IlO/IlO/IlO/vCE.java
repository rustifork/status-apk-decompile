package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    public static String IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Base64.encodeToString(str.getBytes(), 10);
    }

    public static String MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(Base64.decode(str, 10));
    }
}
