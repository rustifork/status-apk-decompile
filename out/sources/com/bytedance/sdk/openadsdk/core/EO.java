package com.bytedance.sdk.openadsdk.core;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static volatile EO IlO;

    private EO() {
    }

    public static EO IlO(Context context) {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = new EO();
                }
            }
        }
        return IlO;
    }

    public void IlO(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, str2);
    }

    public String MY(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("ttopenadsdk", str, str2);
    }

    public void IlO(String str, int i) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, Integer.valueOf(i));
    }

    public int MY(String str, int i) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, i);
    }

    public void IlO(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, Long.valueOf(j));
    }

    public Long MY(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, j));
    }
}
