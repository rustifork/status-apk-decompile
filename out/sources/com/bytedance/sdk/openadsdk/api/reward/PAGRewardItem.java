package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes9.dex */
public class PAGRewardItem {
    private final int IlO;
    private final String MY;

    public PAGRewardItem(int i, String str) {
        this.IlO = i;
        this.MY = str;
    }

    public int getRewardAmount() {
        return this.IlO;
    }

    public String getRewardName() {
        return this.MY;
    }
}
