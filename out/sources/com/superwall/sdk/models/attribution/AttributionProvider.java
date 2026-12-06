package com.superwall.sdk.models.attribution;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AttributionProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0087\u0081\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006%"}, d2 = {"Lcom/superwall/sdk/models/attribution/AttributionProvider;", "", "rawName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawName", "()Ljava/lang/String;", "ADJUST_ID", "SINGULAR_DEVICE_ID", "AMPLITUDE_DEVICE_ID", "AMPLITUDE_USER_ID", "APPSFLYER_ID", "BRAZE_ALIAS_NAME", "BRAZE_ALIAS_LABEL", "ONESIGNAL_ID", "FB_ANON_ID", "FIREBASE_APP_INSTANCE_ID", "ITERABLE_USER_ID", "ITERABLE_CAMPAIGN_ID", "ITERABLE_TEMPLATE_ID", "MIXPANEL_DISTINCT_ID", "MPARTICLE_ID", "CLEVERTAP_ID", "AIRSHIP_CHANNEL_ID", "KOCHAVA_DEVICE_ID", "TENJIN_ID", "POSTHOG_USER_ID", "CUSTOMERIO_ID", "META", "AMPLITUDE", "MIXPANEL", "GOOGLE_ADS", "GOOGLE_APP_SET", "APPSTACK", "CUSTOM", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class AttributionProvider {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AttributionProvider[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String rawName;

    @SerialName("adjustId")
    public static final AttributionProvider ADJUST_ID = new AttributionProvider("ADJUST_ID", 0, "adjustId");

    @SerialName("singularDeviceId")
    public static final AttributionProvider SINGULAR_DEVICE_ID = new AttributionProvider("SINGULAR_DEVICE_ID", 1, "singularDeviceId");

    @SerialName("amplitudeDeviceId")
    public static final AttributionProvider AMPLITUDE_DEVICE_ID = new AttributionProvider("AMPLITUDE_DEVICE_ID", 2, "amplitudeDeviceId");

    @SerialName("amplitudeUserId")
    public static final AttributionProvider AMPLITUDE_USER_ID = new AttributionProvider("AMPLITUDE_USER_ID", 3, "amplitudeUserId");

    @SerialName("appsflyerId")
    public static final AttributionProvider APPSFLYER_ID = new AttributionProvider("APPSFLYER_ID", 4, "appsflyerId");

    @SerialName("brazeAliasName")
    public static final AttributionProvider BRAZE_ALIAS_NAME = new AttributionProvider("BRAZE_ALIAS_NAME", 5, "brazeAliasName");

    @SerialName("brazeAliasLabel")
    public static final AttributionProvider BRAZE_ALIAS_LABEL = new AttributionProvider("BRAZE_ALIAS_LABEL", 6, "brazeAliasLabel");

    @SerialName("onesignalId")
    public static final AttributionProvider ONESIGNAL_ID = new AttributionProvider("ONESIGNAL_ID", 7, "onesignalId");

    @SerialName("fbAnonId")
    public static final AttributionProvider FB_ANON_ID = new AttributionProvider("FB_ANON_ID", 8, "fbAnonId");

    @SerialName("firebaseAppInstanceId")
    public static final AttributionProvider FIREBASE_APP_INSTANCE_ID = new AttributionProvider("FIREBASE_APP_INSTANCE_ID", 9, "firebaseAppInstanceId");

    @SerialName("iterableUserId")
    public static final AttributionProvider ITERABLE_USER_ID = new AttributionProvider("ITERABLE_USER_ID", 10, "iterableUserId");

    @SerialName("iterableCampaignId")
    public static final AttributionProvider ITERABLE_CAMPAIGN_ID = new AttributionProvider("ITERABLE_CAMPAIGN_ID", 11, "iterableCampaignId");

    @SerialName("iterableTemplateId")
    public static final AttributionProvider ITERABLE_TEMPLATE_ID = new AttributionProvider("ITERABLE_TEMPLATE_ID", 12, "iterableTemplateId");

    @SerialName("mixpanelDistinctId")
    public static final AttributionProvider MIXPANEL_DISTINCT_ID = new AttributionProvider("MIXPANEL_DISTINCT_ID", 13, "mixpanelDistinctId");

    @SerialName("mparticleId")
    public static final AttributionProvider MPARTICLE_ID = new AttributionProvider("MPARTICLE_ID", 14, "mparticleId");

    @SerialName("clevertapId")
    public static final AttributionProvider CLEVERTAP_ID = new AttributionProvider("CLEVERTAP_ID", 15, "clevertapId");

    @SerialName("airshipChannelId")
    public static final AttributionProvider AIRSHIP_CHANNEL_ID = new AttributionProvider("AIRSHIP_CHANNEL_ID", 16, "airshipChannelId");

    @SerialName("kochavaDeviceId")
    public static final AttributionProvider KOCHAVA_DEVICE_ID = new AttributionProvider("KOCHAVA_DEVICE_ID", 17, "kochavaDeviceId");

    @SerialName("tenjinId")
    public static final AttributionProvider TENJIN_ID = new AttributionProvider("TENJIN_ID", 18, "tenjinId");

    @SerialName("posthogUserId")
    public static final AttributionProvider POSTHOG_USER_ID = new AttributionProvider("POSTHOG_USER_ID", 19, "posthogUserId");

    @SerialName("customerioId")
    public static final AttributionProvider CUSTOMERIO_ID = new AttributionProvider("CUSTOMERIO_ID", 20, "customerioId");

    @SerialName("meta")
    public static final AttributionProvider META = new AttributionProvider("META", 21, "meta");

    @SerialName("amplitude")
    public static final AttributionProvider AMPLITUDE = new AttributionProvider("AMPLITUDE", 22, "amplitude");

    @SerialName("mixpanel")
    public static final AttributionProvider MIXPANEL = new AttributionProvider("MIXPANEL", 23, "mixpanel");

    @SerialName("googleAds")
    public static final AttributionProvider GOOGLE_ADS = new AttributionProvider("GOOGLE_ADS", 24, "googleAds");

    @SerialName("googleAppSetId")
    public static final AttributionProvider GOOGLE_APP_SET = new AttributionProvider("GOOGLE_APP_SET", 25, "googleAppSetId");

    @SerialName("appstackId")
    public static final AttributionProvider APPSTACK = new AttributionProvider("APPSTACK", 26, "appstackId");

    @SerialName("custom")
    public static final AttributionProvider CUSTOM = new AttributionProvider("CUSTOM", 27, "custom");

    private static final /* synthetic */ AttributionProvider[] $values() {
        return new AttributionProvider[]{ADJUST_ID, SINGULAR_DEVICE_ID, AMPLITUDE_DEVICE_ID, AMPLITUDE_USER_ID, APPSFLYER_ID, BRAZE_ALIAS_NAME, BRAZE_ALIAS_LABEL, ONESIGNAL_ID, FB_ANON_ID, FIREBASE_APP_INSTANCE_ID, ITERABLE_USER_ID, ITERABLE_CAMPAIGN_ID, ITERABLE_TEMPLATE_ID, MIXPANEL_DISTINCT_ID, MPARTICLE_ID, CLEVERTAP_ID, AIRSHIP_CHANNEL_ID, KOCHAVA_DEVICE_ID, TENJIN_ID, POSTHOG_USER_ID, CUSTOMERIO_ID, META, AMPLITUDE, MIXPANEL, GOOGLE_ADS, GOOGLE_APP_SET, APPSTACK, CUSTOM};
    }

    public static EnumEntries<AttributionProvider> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: AttributionProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/models/attribution/AttributionProvider$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/models/attribution/AttributionProvider;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) AttributionProvider.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<AttributionProvider> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.superwall.sdk.models.attribution.AttributionProvider", values(), new String[]{"adjustId", "singularDeviceId", "amplitudeDeviceId", "amplitudeUserId", "appsflyerId", "brazeAliasName", "brazeAliasLabel", "onesignalId", "fbAnonId", "firebaseAppInstanceId", "iterableUserId", "iterableCampaignId", "iterableTemplateId", "mixpanelDistinctId", "mparticleId", "clevertapId", "airshipChannelId", "kochavaDeviceId", "tenjinId", "posthogUserId", "customerioId", "meta", "amplitude", "mixpanel", "googleAds", "googleAppSetId", "appstackId", "custom"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    private AttributionProvider(String str, int i, String str2) {
        this.rawName = str2;
    }

    public final String getRawName() {
        return this.rawName;
    }

    static {
        AttributionProvider[] attributionProviderArr$values = $values();
        $VALUES = attributionProviderArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(attributionProviderArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.models.attribution.AttributionProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AttributionProvider._init_$_anonymous_();
            }
        });
    }

    public static AttributionProvider valueOf(String str) {
        return (AttributionProvider) Enum.valueOf(AttributionProvider.class, str);
    }

    public static AttributionProvider[] values() {
        return (AttributionProvider[]) $VALUES.clone();
    }
}
