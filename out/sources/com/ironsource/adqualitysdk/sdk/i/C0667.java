package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ٽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0667 extends AppOpenAd.AppOpenAdLoadCallback implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f1777;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f1778;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AppOpenAd.AppOpenAdLoadCallback f1779;

    public C0667(C0642 c0642, AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback, C0765 c0765) {
        this.f1777 = c0642;
        this.f1779 = appOpenAdLoadCallback;
        this.f1778 = c0765;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f1777.m10932(this, this.f1778, StringFog.decrypt("t1b/bvLR4yeSauBA5vfsCppE7kLpmuIIt0LJQOvY6AKiScNO49A=\n", "9iaPIYK0jWY=\n"), loadAdError);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f1779;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAdFailedToLoad(loadAdError);
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd appOpenAd2 = appOpenAd;
        this.f1777.m10932(this, this.f1778, StringFog.decrypt("Sz42UeAC+IxuAil/9CT3oWYsJ337SfmjSyoKcfED86k=\n", "Ck5GHpBnls0=\n"), appOpenAd2);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f1779;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAdLoaded(appOpenAd2);
        }
    }

    public final void onAppOpenAdFailedToLoad(int i) {
        this.f1777.m10932(this, this.f1778, StringFog.decrypt("9DQ7+QXOBSzRCCTXEegKAdkmKtUehQQD9DQ7+QXOBSzRAirfGc4POdoIJNcR\n", "tURLtnWra20=\n"), Integer.valueOf(i));
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f1779;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdFailedToLoad(i);
        }
    }

    public final void onAppOpenAdLoaded(AppOpenAd appOpenAd) {
        this.f1777.m10932(this, this.f1778, StringFog.decrypt("kSgFEpZdxDS0FBo8gnvLGbw6FD6NFsUbkSgFEpZdxDS0FBo8gl3O\n", "0Fh1XeY4qnU=\n"), appOpenAd);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f1779;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdLoaded(appOpenAd);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this.f1779;
    }

    public final void onAppOpenAdFailedToLoad(LoadAdError loadAdError) {
        this.f1777.m10932(this, this.f1778, StringFog.decrypt("2VvS4NrrdNr8Z83Ozs179/RJw8zBoHX12VvS4NrrdNr8bcPGxut+z/dnzc7O2XPv8G7Q3cX8\n", "mCuir6qOGps=\n"), loadAdError);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f1779;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdFailedToLoad(loadAdError);
        }
    }
}
