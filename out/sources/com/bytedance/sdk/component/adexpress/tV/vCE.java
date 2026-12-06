package com.bytedance.sdk.component.adexpress.tV;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    public static boolean IlO(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean MY(String str) {
        return com.bytedance.sdk.component.adexpress.tV.MY() && IlO(str);
    }
}
