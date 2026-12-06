package io.bidmachine;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB%\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\nHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0012\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lio/bidmachine/AdPlacementConfig;", "", "adsFormat", "Lio/bidmachine/AdsFormat;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "customParams", "Lio/bidmachine/CustomParams;", "(Lio/bidmachine/AdsFormat;Ljava/lang/String;Lio/bidmachine/CustomParams;)V", "adFormat", "Lio/bidmachine/AdFormat;", "(Lio/bidmachine/AdFormat;Ljava/lang/String;Lio/bidmachine/CustomParams;)V", "getAdFormat", "()Lio/bidmachine/AdFormat;", "getCustomParams", "()Lio/bidmachine/CustomParams;", "getPlacementId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "newBuilder", "Lio/bidmachine/AdPlacementConfig$Builder;", InAppPurchaseConstants.METHOD_TO_STRING, "Builder", "Companion", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AdPlacementConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AdFormat adFormat;
    private final CustomParams customParams;
    private final String placementId;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/bidmachine/AdPlacementConfig$Builder;", "", "adsFormat", "Lio/bidmachine/AdsFormat;", "(Lio/bidmachine/AdsFormat;)V", "adFormat", "Lio/bidmachine/AdFormat;", "(Lio/bidmachine/AdFormat;)V", "customParams", "Lio/bidmachine/CustomParams;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "build", "Lio/bidmachine/AdPlacementConfig;", "withCustomParams", "withPlacementId", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private final AdFormat adFormat;
        private CustomParams customParams;
        private String placementId;

        public Builder(AdFormat adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        public final AdPlacementConfig build() {
            return new AdPlacementConfig(this.adFormat, this.placementId, this.customParams);
        }

        public final Builder withCustomParams(CustomParams customParams) {
            this.customParams = customParams;
            return this;
        }

        public final Builder withPlacementId(String placementId) {
            this.placementId = placementId;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @Deprecated(message = "Use primary constructor with AdFormat instead")
        public Builder(AdsFormat adsFormat) {
            Intrinsics.checkNotNullParameter(adsFormat, "adsFormat");
            AdFormat adFormat = adsFormat.toAdFormat();
            Intrinsics.checkNotNullExpressionValue(adFormat, "adsFormat.toAdFormat()");
            this(adFormat);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007J\u0012\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¨\u0006\u000f"}, d2 = {"Lio/bidmachine/AdPlacementConfig$Companion;", "", "()V", "bannerBuilder", "Lio/bidmachine/AdPlacementConfig$Builder;", "bannerAdSize", "Lio/bidmachine/BannerAdSize;", "interstitialBuilder", "adContentType", "Lio/bidmachine/AdContentType;", "nativeBuilder", "mediaAssetTypes", "", "Lio/bidmachine/MediaAssetType;", "rewardedBuilder", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Builder bannerBuilder$default(Companion companion, BannerAdSize bannerAdSize, int i, Object obj) {
            if ((i & 1) != 0) {
                bannerAdSize = BannerAdSize.Banner;
            }
            return companion.bannerBuilder(bannerAdSize);
        }

        public static /* synthetic */ Builder interstitialBuilder$default(Companion companion, AdContentType adContentType, int i, Object obj) {
            if ((i & 1) != 0) {
                adContentType = AdContentType.All;
            }
            return companion.interstitialBuilder(adContentType);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder nativeBuilder$default(Companion companion, List DEFAULT, int i, Object obj) {
            if ((i & 1) != 0) {
                DEFAULT = MediaAssetType.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            }
            return companion.nativeBuilder(DEFAULT);
        }

        public static /* synthetic */ Builder rewardedBuilder$default(Companion companion, AdContentType adContentType, int i, Object obj) {
            if ((i & 1) != 0) {
                adContentType = AdContentType.All;
            }
            return companion.rewardedBuilder(adContentType);
        }

        @JvmStatic
        public final Builder bannerBuilder() {
            return bannerBuilder$default(this, null, 1, null);
        }

        @JvmStatic
        public final Builder interstitialBuilder() {
            return interstitialBuilder$default(this, null, 1, null);
        }

        @JvmStatic
        public final Builder nativeBuilder() {
            return nativeBuilder$default(this, null, 1, null);
        }

        @JvmStatic
        public final Builder rewardedBuilder() {
            return rewardedBuilder$default(this, null, 1, null);
        }

        private Companion() {
        }

        @JvmStatic
        public final Builder bannerBuilder(BannerAdSize bannerAdSize) {
            Intrinsics.checkNotNullParameter(bannerAdSize, "bannerAdSize");
            return new Builder(AdFormat.INSTANCE.createBanner(bannerAdSize));
        }

        @JvmStatic
        public final Builder interstitialBuilder(AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Builder(AdFormat.INSTANCE.createInterstitial(adContentType));
        }

        @JvmStatic
        public final Builder nativeBuilder(List<? extends MediaAssetType> mediaAssetTypes) {
            Intrinsics.checkNotNullParameter(mediaAssetTypes, "mediaAssetTypes");
            return new Builder(AdFormat.INSTANCE.createNative(mediaAssetTypes));
        }

        @JvmStatic
        public final Builder rewardedBuilder(AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Builder(AdFormat.INSTANCE.createRewarded(adContentType));
        }
    }

    public AdPlacementConfig(AdFormat adFormat, String str, CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.adFormat = adFormat;
        this.placementId = str;
        this.customParams = customParams;
    }

    @JvmStatic
    public static final Builder bannerBuilder() {
        return INSTANCE.bannerBuilder();
    }

    public static /* synthetic */ AdPlacementConfig copy$default(AdPlacementConfig adPlacementConfig, AdFormat adFormat, String str, CustomParams customParams, int i, Object obj) {
        if ((i & 1) != 0) {
            adFormat = adPlacementConfig.adFormat;
        }
        if ((i & 2) != 0) {
            str = adPlacementConfig.placementId;
        }
        if ((i & 4) != 0) {
            customParams = adPlacementConfig.customParams;
        }
        return adPlacementConfig.copy(adFormat, str, customParams);
    }

    @JvmStatic
    public static final Builder interstitialBuilder() {
        return INSTANCE.interstitialBuilder();
    }

    @JvmStatic
    public static final Builder nativeBuilder() {
        return INSTANCE.nativeBuilder();
    }

    public static /* synthetic */ Builder newBuilder$default(AdPlacementConfig adPlacementConfig, AdFormat adFormat, int i, Object obj) {
        if ((i & 1) != 0) {
            adFormat = adPlacementConfig.adFormat;
        }
        return adPlacementConfig.newBuilder(adFormat);
    }

    @JvmStatic
    public static final Builder rewardedBuilder() {
        return INSTANCE.rewardedBuilder();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CustomParams getCustomParams() {
        return this.customParams;
    }

    public final AdPlacementConfig copy(AdFormat adFormat, String placementId, CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return new AdPlacementConfig(adFormat, placementId, customParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdPlacementConfig)) {
            return false;
        }
        AdPlacementConfig adPlacementConfig = (AdPlacementConfig) other;
        return Intrinsics.areEqual(this.adFormat, adPlacementConfig.adFormat) && Intrinsics.areEqual(this.placementId, adPlacementConfig.placementId) && Intrinsics.areEqual(this.customParams, adPlacementConfig.customParams);
    }

    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    public final CustomParams getCustomParams() {
        return this.customParams;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int iHashCode = this.adFormat.hashCode() * 31;
        String str = this.placementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CustomParams customParams = this.customParams;
        return iHashCode2 + (customParams != null ? customParams.hashCode() : 0);
    }

    public final Builder newBuilder() {
        return newBuilder$default(this, null, 1, null);
    }

    public String toString() {
        return "AdPlacementConfig(adFormat=" + this.adFormat + ", placementId=" + this.placementId + ", customParams=" + this.customParams + ')';
    }

    @JvmStatic
    public static final Builder bannerBuilder(BannerAdSize bannerAdSize) {
        return INSTANCE.bannerBuilder(bannerAdSize);
    }

    @JvmStatic
    public static final Builder interstitialBuilder(AdContentType adContentType) {
        return INSTANCE.interstitialBuilder(adContentType);
    }

    @JvmStatic
    public static final Builder nativeBuilder(List<? extends MediaAssetType> list) {
        return INSTANCE.nativeBuilder(list);
    }

    @JvmStatic
    public static final Builder rewardedBuilder(AdContentType adContentType) {
        return INSTANCE.rewardedBuilder(adContentType);
    }

    public final Builder newBuilder(AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return new Builder(adFormat).withPlacementId(this.placementId).withCustomParams(this.customParams);
    }

    public /* synthetic */ AdPlacementConfig(AdFormat adFormat, String str, CustomParams customParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adFormat, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : customParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "Use primary constructor with AdFormat instead")
    public AdPlacementConfig(AdsFormat adsFormat, String str, CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adsFormat, "adsFormat");
        AdFormat adFormat = adsFormat.toAdFormat();
        Intrinsics.checkNotNullExpressionValue(adFormat, "adsFormat.toAdFormat()");
        this(adFormat, str, customParams);
    }
}
