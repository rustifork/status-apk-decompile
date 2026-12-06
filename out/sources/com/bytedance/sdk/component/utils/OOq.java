package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class OOq {
    private static volatile String IlO;

    public static String IlO() {
        if (!TextUtils.isEmpty(IlO)) {
            return IlO;
        }
        String str = Build.MODEL;
        IlO = str;
        return str;
    }
}
