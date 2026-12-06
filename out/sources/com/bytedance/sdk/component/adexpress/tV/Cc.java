package com.bytedance.sdk.component.adexpress.tV;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    public static boolean IlO(String str) {
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            return TextUtils.equals(str, "embeded_ad") || TextUtils.equals(str, "banner_ad");
        }
        return false;
    }
}
