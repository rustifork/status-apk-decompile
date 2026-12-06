package com.bytedance.sdk.openadsdk.component.EO;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener IlO;

    public MY(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.IlO = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.vCE
    public void onError(final int i, final String str) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.EO.MY.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MY.this.IlO != null) {
                        MY.this.IlO.onError(i, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.EO.MY.2
                @Override // java.lang.Runnable
                public void run() {
                    if (MY.this.IlO != null) {
                        MY.this.IlO.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }
}
