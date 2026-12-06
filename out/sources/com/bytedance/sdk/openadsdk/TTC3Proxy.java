package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.EO.MY;
import com.bytedance.sdk.openadsdk.component.reward.Bc;
import com.bytedance.sdk.openadsdk.component.reward.Cc;
import com.bytedance.sdk.openadsdk.component.reward.NV;
import com.bytedance.sdk.openadsdk.component.reward.hp;

/* JADX INFO: loaded from: classes9.dex */
public class TTC3Proxy {
    public static void verityPlayable(String str, int i, String str2, String str3, String str4) {
        NV.IlO(str, i, str2, str3, str4);
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        hp.IlO(context).IlO(adSlot, new Bc(pAGRewardedAdLoadListener));
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        Cc.IlO(context).IlO(adSlot, new MY(pAGInterstitialAdLoadListener));
    }

    public static void a(Context context) {
        try {
            hp.IlO(context).IlO();
        } catch (Throwable unused) {
        }
        try {
            Cc.IlO(context).IlO();
        } catch (Throwable unused2) {
        }
    }
}
