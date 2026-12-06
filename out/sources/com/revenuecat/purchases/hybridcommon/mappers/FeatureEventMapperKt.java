package com.revenuecat.purchases.hybridcommon.mappers;

import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.hermes.intl.Constants;
import com.mbridge.msdk.MBridgeConstans;
import com.revenuecat.purchases.common.events.FeatureEvent;
import com.revenuecat.purchases.customercenter.events.CustomerCenterImpressionEvent;
import com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent;
import com.revenuecat.purchases.paywalls.events.PaywallEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FeatureEventMapper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"toMap", "", "", "", "Lcom/revenuecat/purchases/common/events/FeatureEvent;", "hybridcommon_bc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FeatureEventMapperKt {
    public static final Map<String, Object> toMap(FeatureEvent featureEvent) {
        Intrinsics.checkNotNullParameter(featureEvent, "<this>");
        if (featureEvent instanceof PaywallEvent) {
            PaywallEvent paywallEvent = (PaywallEvent) featureEvent;
            return MapsKt.mapOf(TuplesKt.to("discriminator", "paywalls"), TuplesKt.to("type", paywallEvent.getType().getValue()), TuplesKt.to("id", paywallEvent.getCreationData().getId().toString()), TuplesKt.to("timestamp", Long.valueOf(paywallEvent.getCreationData().getDate().getTime())), TuplesKt.to("offering_id", paywallEvent.getData().getPresentedOfferingContext().getOfferingIdentifier()), TuplesKt.to("paywall_revision", Integer.valueOf(paywallEvent.getData().getPaywallRevision())), TuplesKt.to(SDKAnalyticsEvents.PARAMETER_SESSION_ID, paywallEvent.getData().getSessionIdentifier().toString()), TuplesKt.to("display_mode", paywallEvent.getData().getDisplayMode()), TuplesKt.to(Constants.LOCALE, paywallEvent.getData().getLocaleIdentifier()), TuplesKt.to("dark_mode", Boolean.valueOf(paywallEvent.getData().getDarkMode())));
        }
        if (featureEvent instanceof CustomerCenterImpressionEvent) {
            CustomerCenterImpressionEvent customerCenterImpressionEvent = (CustomerCenterImpressionEvent) featureEvent;
            return MapsKt.mapOf(TuplesKt.to("discriminator", "customer_center"), TuplesKt.to("type", "customer_center_impression"), TuplesKt.to("id", customerCenterImpressionEvent.getCreationData().getId().toString()), TuplesKt.to("timestamp", Long.valueOf(customerCenterImpressionEvent.getCreationData().getDate().getTime())), TuplesKt.to("dark_mode", Boolean.valueOf(customerCenterImpressionEvent.getData().getDarkMode())), TuplesKt.to(Constants.LOCALE, customerCenterImpressionEvent.getData().getLocale()), TuplesKt.to("display_mode", customerCenterImpressionEvent.getData().getDisplayMode().name()), TuplesKt.to("revision_id", Integer.valueOf(customerCenterImpressionEvent.getData().getRevisionID())));
        }
        if (featureEvent instanceof CustomerCenterSurveyOptionChosenEvent) {
            CustomerCenterSurveyOptionChosenEvent customerCenterSurveyOptionChosenEvent = (CustomerCenterSurveyOptionChosenEvent) featureEvent;
            return MapsKt.mapOf(TuplesKt.to("discriminator", "customer_center"), TuplesKt.to("type", "customer_center_survey_option_chosen"), TuplesKt.to("id", customerCenterSurveyOptionChosenEvent.getCreationData().getId().toString()), TuplesKt.to("timestamp", Long.valueOf(customerCenterSurveyOptionChosenEvent.getCreationData().getDate().getTime())), TuplesKt.to("dark_mode", Boolean.valueOf(customerCenterSurveyOptionChosenEvent.getData().getDarkMode())), TuplesKt.to(Constants.LOCALE, customerCenterSurveyOptionChosenEvent.getData().getLocale()), TuplesKt.to("display_mode", customerCenterSurveyOptionChosenEvent.getData().getDisplayMode().name()), TuplesKt.to("survey_option_id", customerCenterSurveyOptionChosenEvent.getData().getSurveyOptionID()), TuplesKt.to(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, customerCenterSurveyOptionChosenEvent.getData().getPath().name()), TuplesKt.to("url", customerCenterSurveyOptionChosenEvent.getData().getUrl()), TuplesKt.to("revision_id", Integer.valueOf(customerCenterSurveyOptionChosenEvent.getData().getRevisionID())));
        }
        return MapsKt.mapOf(TuplesKt.to("discriminator", "unknown"), TuplesKt.to("type", "unknown"), TuplesKt.to("class_name", Reflection.getOrCreateKotlinClass(featureEvent.getClass()).getSimpleName()));
    }
}
