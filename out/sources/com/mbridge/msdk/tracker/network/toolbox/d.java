package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.t;

/* JADX INFO: compiled from: Common.java */
/* JADX INFO: loaded from: classes14.dex */
public class d {
    public static String a(String str, t<?> tVar) {
        if (TextUtils.isEmpty(str) || tVar == null) {
            return "";
        }
        byte[] bArrB = tVar.b();
        return (bArrB == null || bArrB.length == 0) ? str : str.endsWith("?") ? str + new String(bArrB) : str + "?" + new String(bArrB);
    }
}
