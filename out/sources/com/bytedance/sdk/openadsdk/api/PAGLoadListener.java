package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.vCE;

/* JADX INFO: loaded from: classes9.dex */
public interface PAGLoadListener<Ad> extends vCE {
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.vCE
    void onError(int i, String str);
}
