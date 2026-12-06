package io.bidmachine.ads.networks.gam_dynamic;

import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes4.dex */
public interface InternalLoadListener {
    void onAdLoadFailed(InternalAd internalAd, BMError bmError);

    void onAdLoaded(InternalAd internalAd, InternalAdLoadData internalAdLoadData);
}
