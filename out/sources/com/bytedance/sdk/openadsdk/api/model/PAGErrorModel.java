package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes9.dex */
public class PAGErrorModel {
    private final int IlO;
    private final String MY;

    public PAGErrorModel(int i, String str) {
        this.IlO = i;
        this.MY = str;
    }

    public int getErrorCode() {
        return this.IlO;
    }

    public String getErrorMessage() {
        return this.MY;
    }
}
