package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.vCE;

/* JADX INFO: loaded from: classes9.dex */
public interface IADLoader<R extends PAGRequest, L extends vCE> {
    void loadAd(String str, R r, L l);
}
