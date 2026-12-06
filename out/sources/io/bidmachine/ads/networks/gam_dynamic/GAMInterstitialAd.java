package io.bidmachine.ads.networks.gam_dynamic;

import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.unified.UnifiedFullscreenAdCallback;
import io.bidmachine.unified.UnifiedFullscreenAdRequestParams;
import io.bidmachine.unified.UnifiedMediationParams;

/* JADX INFO: loaded from: classes4.dex */
class GAMInterstitialAd extends GAMFullscreenAd {
    InternalInterstitialAdListener listener;

    protected GAMInterstitialAd(GAMNetwork gamNetwork) {
        super(gamNetwork);
    }

    @Override // io.bidmachine.unified.UnifiedAd
    public void load(ContextProvider contextProvider, UnifiedFullscreenAdCallback callback, UnifiedFullscreenAdRequestParams requestParams, UnifiedMediationParams unifiedMediationParams, NetworkAdUnit networkAdUnit) throws Throwable {
        this.listener = new Listener(callback, this);
        this.gamNetwork.loadInterstitial(networkAdUnit, this.listener);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.GAMFullscreenAd, io.bidmachine.unified.UnifiedAd
    public void onDestroy() {
        this.listener = null;
        super.onDestroy();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.GAMFullscreenAd
    protected InternalFullscreenAdPresentListener getPresentListener() {
        return this.listener;
    }

    static final class Listener extends GAMFullscreenAdListener<InternalInterstitialAd> implements InternalInterstitialAdListener {
        Listener(UnifiedFullscreenAdCallback unifiedFullscreenAdCallback, GAMFullscreenAd gamFullscreenAd) {
            super(unifiedFullscreenAdCallback, gamFullscreenAd);
        }
    }
}
