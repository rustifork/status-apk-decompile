package com.bytedance.sdk.openadsdk.IlO.IlO;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener IlO;

    public IlO(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.IlO = pAGBannerAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.vCE
    public void onError(final int i, final String str) {
        if (this.IlO == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.IlO.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.IlO.onError(i, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.IlO.IlO.2
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.IlO.onAdLoaded(pAGBannerAd);
            }
        });
    }
}
