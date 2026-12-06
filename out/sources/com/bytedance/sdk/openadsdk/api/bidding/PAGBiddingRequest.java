package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: loaded from: classes9.dex */
public class PAGBiddingRequest {
    private PAGBannerSize IlO = null;
    private String MY = null;
    private String EO = null;

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }

    public PAGBannerSize getBannerSize() {
        return this.IlO;
    }

    public void setSlotId(String str) {
        this.MY = str;
    }

    public String getSlotId() {
        return this.MY;
    }

    public String getAdxId() {
        return this.EO;
    }

    public void setAdxId(String str) {
        this.EO = str;
    }
}
