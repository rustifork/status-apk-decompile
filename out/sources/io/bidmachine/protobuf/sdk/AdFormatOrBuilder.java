package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.AdFormat;

/* JADX INFO: loaded from: classes5.dex */
public interface AdFormatOrBuilder extends MessageOrBuilder {
    AdFormat.Banner getBanner();

    AdFormat.BannerOrBuilder getBannerOrBuilder();

    AdFormat.Interstitial getInterstitial();

    AdFormat.InterstitialOrBuilder getInterstitialOrBuilder();

    AdFormat.Native getNative();

    AdFormat.NativeOrBuilder getNativeOrBuilder();

    AdFormat.Rewarded getRewarded();

    AdFormat.RewardedOrBuilder getRewardedOrBuilder();

    AdFormat.SpecCase getSpecCase();

    boolean hasBanner();

    boolean hasInterstitial();

    boolean hasNative();

    boolean hasRewarded();
}
