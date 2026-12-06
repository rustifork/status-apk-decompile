package com.bytedance.sdk.openadsdk.xF;

/* JADX INFO: loaded from: classes9.dex */
public enum tV {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");

    private String lEW;

    tV(String str) {
        this.lEW = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.lEW;
    }
}
