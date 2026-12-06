package com.superwall.sdk.analytics.superwall;

import com.facebook.internal.NativeProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SuperwallEvents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bD\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bF¨\u0006G"}, d2 = {"Lcom/superwall/sdk/analytics/superwall/SuperwallEvents;", "", "rawName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawName", "()Ljava/lang/String;", "FirstSeen", "AppOpen", "AppLaunch", "AppInstall", "SessionStart", "AppClose", "DeepLink", "TriggerFire", "PaywallOpen", "PaywallClose", "PaywallDecline", "TransactionStart", "TransactionFail", "TransactionAbandon", "TransactionComplete", "TransactionRestore", "TransactionTimeout", "SubscriptionStart", "SurveyResponse", "SurveyClose", "SubscriptionStatusDidChange", "FreeTrialStart", "UserAttributes", "NonRecurringProductPurchase", "PaywallResponseLoadStart", "PaywallResponseLoadNotFound", "PaywallResponseLoadFail", "PaywallResponseLoadComplete", "PaywallWebviewLoadStart", "PaywallWebviewLoadFail", "PaywallWebviewLoadComplete", "PaywallWebviewLoadTimeout", "PaywallWebviewLoadFallback", "PaywallResourceLoadFail", "PaywallProductsLoadStart", "PaywallProductsLoadFail", "PaywallProductsLoadComplete", "PaywallPresentationRequest", "RestoreStart", "RestoreFail", "RestoreComplete", "CustomPlacement", "ShimmerViewStart", "ShimmerViewComplete", "ConfigAttributes", "ConfirmAllAssignments", "ConfigFail", "RedemptionStart", "RedemptionComplete", "RedemptionFail", "ReviewRequested", "ReviewGranted", "ReviewDenied", "IntegrationAttributes", "CustomerInfoDidChange", "PermissionRequested", "PermissionGranted", NativeProtocol.ERROR_PERMISSION_DENIED, "PaywallPreloadStart", "PaywallPreloadComplete", "PaywallPageView", "TestModeModalOpen", "TestModeModalClose", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuperwallEvents {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuperwallEvents[] $VALUES;
    private final String rawName;
    public static final SuperwallEvents FirstSeen = new SuperwallEvents("FirstSeen", 0, CustomerInfoResponseJsonKeys.FIRST_SEEN);
    public static final SuperwallEvents AppOpen = new SuperwallEvents("AppOpen", 1, FirebaseAnalytics.Event.APP_OPEN);
    public static final SuperwallEvents AppLaunch = new SuperwallEvents("AppLaunch", 2, "app_launch");
    public static final SuperwallEvents AppInstall = new SuperwallEvents("AppInstall", 3, "app_install");
    public static final SuperwallEvents SessionStart = new SuperwallEvents("SessionStart", 4, "session_start");
    public static final SuperwallEvents AppClose = new SuperwallEvents("AppClose", 5, "app_close");
    public static final SuperwallEvents DeepLink = new SuperwallEvents("DeepLink", 6, "deepLink_open");
    public static final SuperwallEvents TriggerFire = new SuperwallEvents("TriggerFire", 7, "trigger_fire");
    public static final SuperwallEvents PaywallOpen = new SuperwallEvents("PaywallOpen", 8, "paywall_open");
    public static final SuperwallEvents PaywallClose = new SuperwallEvents("PaywallClose", 9, "paywall_close");
    public static final SuperwallEvents PaywallDecline = new SuperwallEvents("PaywallDecline", 10, "paywall_decline");
    public static final SuperwallEvents TransactionStart = new SuperwallEvents("TransactionStart", 11, "transaction_start");
    public static final SuperwallEvents TransactionFail = new SuperwallEvents("TransactionFail", 12, "transaction_fail");
    public static final SuperwallEvents TransactionAbandon = new SuperwallEvents("TransactionAbandon", 13, "transaction_abandon");
    public static final SuperwallEvents TransactionComplete = new SuperwallEvents("TransactionComplete", 14, "transaction_complete");
    public static final SuperwallEvents TransactionRestore = new SuperwallEvents("TransactionRestore", 15, "transaction_restore");
    public static final SuperwallEvents TransactionTimeout = new SuperwallEvents("TransactionTimeout", 16, "transaction_timeout");
    public static final SuperwallEvents SubscriptionStart = new SuperwallEvents("SubscriptionStart", 17, "subscription_start");
    public static final SuperwallEvents SurveyResponse = new SuperwallEvents("SurveyResponse", 18, "survey_response");
    public static final SuperwallEvents SurveyClose = new SuperwallEvents("SurveyClose", 19, "survey_close");
    public static final SuperwallEvents SubscriptionStatusDidChange = new SuperwallEvents("SubscriptionStatusDidChange", 20, "subscriptionStatus_didChange");
    public static final SuperwallEvents FreeTrialStart = new SuperwallEvents("FreeTrialStart", 21, "freeTrial_start");
    public static final SuperwallEvents UserAttributes = new SuperwallEvents("UserAttributes", 22, "user_attributes");
    public static final SuperwallEvents NonRecurringProductPurchase = new SuperwallEvents("NonRecurringProductPurchase", 23, "nonRecurringProduct_purchase");
    public static final SuperwallEvents PaywallResponseLoadStart = new SuperwallEvents("PaywallResponseLoadStart", 24, "paywallResponseLoad_start");
    public static final SuperwallEvents PaywallResponseLoadNotFound = new SuperwallEvents("PaywallResponseLoadNotFound", 25, "paywallResponseLoad_notFound");
    public static final SuperwallEvents PaywallResponseLoadFail = new SuperwallEvents("PaywallResponseLoadFail", 26, "paywallResponseLoad_fail");
    public static final SuperwallEvents PaywallResponseLoadComplete = new SuperwallEvents("PaywallResponseLoadComplete", 27, "paywallResponseLoad_complete");
    public static final SuperwallEvents PaywallWebviewLoadStart = new SuperwallEvents("PaywallWebviewLoadStart", 28, "paywallWebviewLoad_start");
    public static final SuperwallEvents PaywallWebviewLoadFail = new SuperwallEvents("PaywallWebviewLoadFail", 29, "paywallWebviewLoad_fail");
    public static final SuperwallEvents PaywallWebviewLoadComplete = new SuperwallEvents("PaywallWebviewLoadComplete", 30, "paywallWebviewLoad_complete");

    @Deprecated(message = "Due to confusion this event was causing we're deprecating it's usage")
    public static final SuperwallEvents PaywallWebviewLoadTimeout = new SuperwallEvents("PaywallWebviewLoadTimeout", 31, "paywallWebviewLoad_timeout");
    public static final SuperwallEvents PaywallWebviewLoadFallback = new SuperwallEvents("PaywallWebviewLoadFallback", 32, "paywallWebviewLoad_fallback");
    public static final SuperwallEvents PaywallResourceLoadFail = new SuperwallEvents("PaywallResourceLoadFail", 33, "paywallResourceLoad_fail");
    public static final SuperwallEvents PaywallProductsLoadStart = new SuperwallEvents("PaywallProductsLoadStart", 34, "paywallProductsLoad_start");
    public static final SuperwallEvents PaywallProductsLoadFail = new SuperwallEvents("PaywallProductsLoadFail", 35, "paywallProductsLoad_fail");
    public static final SuperwallEvents PaywallProductsLoadComplete = new SuperwallEvents("PaywallProductsLoadComplete", 36, "paywallProductsLoad_complete");
    public static final SuperwallEvents PaywallPresentationRequest = new SuperwallEvents("PaywallPresentationRequest", 37, "paywallPresentationRequest");
    public static final SuperwallEvents RestoreStart = new SuperwallEvents("RestoreStart", 38, "restore_start");
    public static final SuperwallEvents RestoreFail = new SuperwallEvents("RestoreFail", 39, "restore_fail");
    public static final SuperwallEvents RestoreComplete = new SuperwallEvents("RestoreComplete", 40, "restore_complete");
    public static final SuperwallEvents CustomPlacement = new SuperwallEvents("CustomPlacement", 41, "custom_placement");
    public static final SuperwallEvents ShimmerViewStart = new SuperwallEvents("ShimmerViewStart", 42, "shimmerView_start");
    public static final SuperwallEvents ShimmerViewComplete = new SuperwallEvents("ShimmerViewComplete", 43, "shimmerView_complete");
    public static final SuperwallEvents ConfigAttributes = new SuperwallEvents("ConfigAttributes", 44, "config_attributes");
    public static final SuperwallEvents ConfirmAllAssignments = new SuperwallEvents("ConfirmAllAssignments", 45, "confirm_all_assignments");
    public static final SuperwallEvents ConfigFail = new SuperwallEvents("ConfigFail", 46, "config_fail");
    public static final SuperwallEvents RedemptionStart = new SuperwallEvents("RedemptionStart", 47, "redemption_start");
    public static final SuperwallEvents RedemptionComplete = new SuperwallEvents("RedemptionComplete", 48, "redemption_complete");
    public static final SuperwallEvents RedemptionFail = new SuperwallEvents("RedemptionFail", 49, "redemption_fail");
    public static final SuperwallEvents ReviewRequested = new SuperwallEvents("ReviewRequested", 50, "review_requested");
    public static final SuperwallEvents ReviewGranted = new SuperwallEvents("ReviewGranted", 51, "review_granted");
    public static final SuperwallEvents ReviewDenied = new SuperwallEvents("ReviewDenied", 52, "review_denied");
    public static final SuperwallEvents IntegrationAttributes = new SuperwallEvents("IntegrationAttributes", 53, "integration_attributes");
    public static final SuperwallEvents CustomerInfoDidChange = new SuperwallEvents("CustomerInfoDidChange", 54, "customerInfo_didChange");
    public static final SuperwallEvents PermissionRequested = new SuperwallEvents("PermissionRequested", 55, "permission_requested");
    public static final SuperwallEvents PermissionGranted = new SuperwallEvents("PermissionGranted", 56, "permission_granted");
    public static final SuperwallEvents PermissionDenied = new SuperwallEvents(NativeProtocol.ERROR_PERMISSION_DENIED, 57, "permission_denied");
    public static final SuperwallEvents PaywallPreloadStart = new SuperwallEvents("PaywallPreloadStart", 58, "paywallPreload_start");
    public static final SuperwallEvents PaywallPreloadComplete = new SuperwallEvents("PaywallPreloadComplete", 59, "paywallPreload_complete");
    public static final SuperwallEvents PaywallPageView = new SuperwallEvents("PaywallPageView", 60, "paywall_page_view");
    public static final SuperwallEvents TestModeModalOpen = new SuperwallEvents("TestModeModalOpen", 61, "testModeModal_open");
    public static final SuperwallEvents TestModeModalClose = new SuperwallEvents("TestModeModalClose", 62, "testModeModal_close");

    private static final /* synthetic */ SuperwallEvents[] $values() {
        return new SuperwallEvents[]{FirstSeen, AppOpen, AppLaunch, AppInstall, SessionStart, AppClose, DeepLink, TriggerFire, PaywallOpen, PaywallClose, PaywallDecline, TransactionStart, TransactionFail, TransactionAbandon, TransactionComplete, TransactionRestore, TransactionTimeout, SubscriptionStart, SurveyResponse, SurveyClose, SubscriptionStatusDidChange, FreeTrialStart, UserAttributes, NonRecurringProductPurchase, PaywallResponseLoadStart, PaywallResponseLoadNotFound, PaywallResponseLoadFail, PaywallResponseLoadComplete, PaywallWebviewLoadStart, PaywallWebviewLoadFail, PaywallWebviewLoadComplete, PaywallWebviewLoadTimeout, PaywallWebviewLoadFallback, PaywallResourceLoadFail, PaywallProductsLoadStart, PaywallProductsLoadFail, PaywallProductsLoadComplete, PaywallPresentationRequest, RestoreStart, RestoreFail, RestoreComplete, CustomPlacement, ShimmerViewStart, ShimmerViewComplete, ConfigAttributes, ConfirmAllAssignments, ConfigFail, RedemptionStart, RedemptionComplete, RedemptionFail, ReviewRequested, ReviewGranted, ReviewDenied, IntegrationAttributes, CustomerInfoDidChange, PermissionRequested, PermissionGranted, PermissionDenied, PaywallPreloadStart, PaywallPreloadComplete, PaywallPageView, TestModeModalOpen, TestModeModalClose};
    }

    public static EnumEntries<SuperwallEvents> getEntries() {
        return $ENTRIES;
    }

    private SuperwallEvents(String str, int i, String str2) {
        this.rawName = str2;
    }

    public final String getRawName() {
        return this.rawName;
    }

    static {
        SuperwallEvents[] superwallEventsArr$values = $values();
        $VALUES = superwallEventsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(superwallEventsArr$values);
    }

    public static SuperwallEvents valueOf(String str) {
        return (SuperwallEvents) Enum.valueOf(SuperwallEvents.class, str);
    }

    public static SuperwallEvents[] values() {
        return (SuperwallEvents[]) $VALUES.clone();
    }
}
