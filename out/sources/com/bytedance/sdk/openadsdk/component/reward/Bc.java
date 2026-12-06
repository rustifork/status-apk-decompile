package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class Bc implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener IlO;

    public Bc(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.IlO = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.vCE
    public void onError(final int i, final String str) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Bc.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Bc.this.IlO != null) {
                        Bc.this.IlO.onError(i, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Bc.2
                @Override // java.lang.Runnable
                public void run() {
                    if (Bc.this.IlO != null) {
                        Bc.this.IlO.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }
}
