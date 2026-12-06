package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes9.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize IlO;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.IlO;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }
}
