package com.bytedance.sdk.openadsdk.IlO.MY;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener IlO;

    public Cc(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.IlO = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.vCE
    public void onError(final int i, final String str) {
        if (this.IlO == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.Cc.1
            @Override // java.lang.Runnable
            public void run() {
                if (Cc.this.IlO != null) {
                    Cc.this.IlO.onError(i, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.Cc.2
            @Override // java.lang.Runnable
            public void run() {
                if (Cc.this.IlO != null) {
                    Cc.this.IlO.onAdLoaded(pAGNativeAd);
                }
            }
        });
    }
}
