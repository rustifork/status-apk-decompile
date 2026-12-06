package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    public static String IlO(String str) {
        if (!com.bytedance.sdk.component.utils.ea.tV() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.lEW lew = new com.bytedance.sdk.openadsdk.core.model.lEW(com.bytedance.sdk.openadsdk.core.DmF.MY().ea());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = lew.MY().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&").append(lew.IlO());
                } else {
                    sb.append("?").append(lew.IlO());
                }
            }
        }
        return sb.toString();
    }
}
