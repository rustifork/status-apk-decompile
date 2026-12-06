package io.bidmachine.ads.networks.gam;

import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes4.dex */
public interface InternalLoadListener {
    void onAdLoadFailed(InternalGAMAd internalGAMAd, BMError bmError);

    void onAdLoaded(InternalGAMAd internalGAMAd);
}
