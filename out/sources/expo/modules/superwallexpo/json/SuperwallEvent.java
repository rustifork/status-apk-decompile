package expo.modules.superwallexpo.json;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.device.iap.internal.c.b;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.NativeProtocol;
import com.superwall.sdk.analytics.superwall.SuperwallEvent;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatusReason;
import com.superwall.sdk.paywall.view.webview.WebviewError;
import com.superwall.sdk.store.abstractions.transactions.StoreTransaction;
import com.superwall.sdk.store.abstractions.transactions.StoreTransactionType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuperwallEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lexpo/modules/superwallexpo/json/SuperwallEvent;", "", "<init>", "()V", "Companion", "expo-superwall_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuperwallEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SuperwallEvent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lexpo/modules/superwallexpo/json/SuperwallEvent$Companion;", "", "<init>", "()V", "toJson", "", "", "superwallPlacement", "Lcom/superwall/sdk/analytics/superwall/SuperwallEvent;", "expo-superwall_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, Object> toJson(com.superwall.sdk.analytics.superwall.SuperwallEvent superwallPlacement) {
            Map<String, Object> json;
            Map<String, Object> json2;
            Intrinsics.checkNotNullParameter(superwallPlacement, "superwallPlacement");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (superwallPlacement instanceof SuperwallEvent.FirstSeen) {
                linkedHashMap.put("event", "firstSeen");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.Reset) {
                linkedHashMap.put("event", b.au);
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.Restore.Start) {
                linkedHashMap.put("event", "restoreStart");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.Restore.Complete) {
                linkedHashMap.put("event", "restoreComplete");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.ConfigRefresh) {
                linkedHashMap.put("event", "configRefresh");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.Restore.Fail) {
                linkedHashMap.put("event", "restoreFail");
                linkedHashMap.put("message", ((SuperwallEvent.Restore.Fail) superwallPlacement).getReason());
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.AppOpen) {
                linkedHashMap.put("event", "appOpen");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.AppLaunch) {
                linkedHashMap.put("event", "appLaunch");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.IdentityAlias) {
                linkedHashMap.put("event", "identityAlias");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.AppInstall) {
                linkedHashMap.put("event", "appInstall");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.SessionStart) {
                linkedHashMap.put("event", "sessionStart");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.DeviceAttributes) {
                linkedHashMap.put("event", "deviceAttributes");
                linkedHashMap.put("attributes", ((SuperwallEvent.DeviceAttributes) superwallPlacement).getAttributes());
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.SubscriptionStatusDidChange) {
                linkedHashMap.put("event", "subscriptionStatusDidChange");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.AppClose) {
                linkedHashMap.put("event", "appClose");
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.DeepLink) {
                linkedHashMap.put("event", SDKConstants.PARAM_DEEP_LINK);
                linkedHashMap.put("url", ((SuperwallEvent.DeepLink) superwallPlacement).getUri().toString());
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.TriggerFire) {
                linkedHashMap.put("event", "triggerFire");
                SuperwallEvent.TriggerFire triggerFire = (SuperwallEvent.TriggerFire) superwallPlacement;
                linkedHashMap.put(HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, triggerFire.getPlacementName());
                linkedHashMap.put("result", TriggerResult.INSTANCE.toJson(triggerFire.getResult()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.PaywallOpen) {
                linkedHashMap.put("event", "paywallOpen");
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallOpen) superwallPlacement).getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.PaywallClose) {
                linkedHashMap.put("event", "paywallClose");
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallClose) superwallPlacement).getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.PaywallPageView) {
                linkedHashMap.put("event", "paywallPageView");
                SuperwallEvent.PaywallPageView paywallPageView = (SuperwallEvent.PaywallPageView) superwallPlacement;
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(paywallPageView.getPaywallInfo()));
                linkedHashMap.put("data", PageViewDataKt.toJson(paywallPageView.getData()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.PaywallDecline) {
                linkedHashMap.put("event", "paywallDecline");
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallDecline) superwallPlacement).getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.TransactionStart) {
                linkedHashMap.put("event", "transactionStart");
                SuperwallEvent.TransactionStart transactionStart = (SuperwallEvent.TransactionStart) superwallPlacement;
                linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, StoreProductKt.toJson(transactionStart.getProduct()));
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(transactionStart.getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.TransactionFail) {
                linkedHashMap.put("event", "transactionFail");
                SuperwallEvent.TransactionFail transactionFail = (SuperwallEvent.TransactionFail) superwallPlacement;
                String localizedMessage = transactionFail.getError().getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Error message unavailable";
                }
                linkedHashMap.put("error", localizedMessage);
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(transactionFail.getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.TransactionAbandon) {
                linkedHashMap.put("event", "transactionAbandon");
                SuperwallEvent.TransactionAbandon transactionAbandon = (SuperwallEvent.TransactionAbandon) superwallPlacement;
                linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, StoreProductKt.toJson(transactionAbandon.getProduct()));
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(transactionAbandon.getPaywallInfo()));
                return linkedHashMap;
            }
            if (superwallPlacement instanceof SuperwallEvent.TransactionComplete) {
                linkedHashMap.put("event", "transactionComplete");
                SuperwallEvent.TransactionComplete transactionComplete = (SuperwallEvent.TransactionComplete) superwallPlacement;
                linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, StoreProductKt.toJson(transactionComplete.getProduct()));
                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(transactionComplete.getPaywallInfo()));
                StoreTransactionType transaction = transactionComplete.getTransaction();
                StoreTransaction storeTransaction = transaction instanceof StoreTransaction ? (StoreTransaction) transaction : null;
                if (storeTransaction != null && (json2 = StoreTransactionKt.toJson(storeTransaction)) != null) {
                    linkedHashMap.put("transaction", json2);
                    return linkedHashMap;
                }
            } else {
                if (superwallPlacement instanceof SuperwallEvent.SubscriptionStart) {
                    linkedHashMap.put("event", "subscriptionStart");
                    SuperwallEvent.SubscriptionStart subscriptionStart = (SuperwallEvent.SubscriptionStart) superwallPlacement;
                    linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, StoreProductKt.toJson(subscriptionStart.getProduct()));
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(subscriptionStart.getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.FreeTrialStart) {
                    linkedHashMap.put("event", "freeTrialStart");
                    SuperwallEvent.FreeTrialStart freeTrialStart = (SuperwallEvent.FreeTrialStart) superwallPlacement;
                    linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, StoreProductKt.toJson(freeTrialStart.getProduct()));
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(freeTrialStart.getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.TransactionRestore) {
                    linkedHashMap.put("event", "transactionRestore");
                    SuperwallEvent.TransactionRestore transactionRestore = (SuperwallEvent.TransactionRestore) superwallPlacement;
                    linkedHashMap.put("restoreType", RestoreTypeKt.toJson(transactionRestore.getRestoreType()));
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(transactionRestore.getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.TransactionTimeout) {
                    linkedHashMap.put("event", "transactionTimeout");
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.TransactionTimeout) superwallPlacement).getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.UserAttributes) {
                    linkedHashMap.put("event", "userAttributes");
                    linkedHashMap.put("attributes", ((SuperwallEvent.UserAttributes) superwallPlacement).getAttributes());
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.IntegrationProps) {
                    linkedHashMap.put("event", "integrationAttributes");
                    linkedHashMap.put("attributes", ((SuperwallEvent.IntegrationProps) superwallPlacement).getAudienceFilterParams());
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.IntegrationAttributes) {
                    linkedHashMap.put("event", "integrationAttributes");
                    linkedHashMap.put("attributes", ((SuperwallEvent.IntegrationAttributes) superwallPlacement).getAudienceFilterParams());
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.NonRecurringProductPurchase) {
                    linkedHashMap.put("event", "nonRecurringProductPurchase");
                    SuperwallEvent.NonRecurringProductPurchase nonRecurringProductPurchase = (SuperwallEvent.NonRecurringProductPurchase) superwallPlacement;
                    linkedHashMap.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, TransactionProductKt.toJson(nonRecurringProductPurchase.getProduct()));
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(nonRecurringProductPurchase.getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallResponseLoadStart) {
                    linkedHashMap.put("event", "paywallResponseLoadStart");
                    String triggeredPlacementName = ((SuperwallEvent.PaywallResponseLoadStart) superwallPlacement).getTriggeredPlacementName();
                    linkedHashMap.put("triggeredPlacementName", triggeredPlacementName != null ? triggeredPlacementName : "");
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallResponseLoadNotFound) {
                    linkedHashMap.put("event", "paywallResponseLoadNotFound");
                    String triggeredPlacementName2 = ((SuperwallEvent.PaywallResponseLoadNotFound) superwallPlacement).getTriggeredPlacementName();
                    linkedHashMap.put("triggeredPlacementName", triggeredPlacementName2 != null ? triggeredPlacementName2 : "");
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallResponseLoadFail) {
                    linkedHashMap.put("event", "paywallResponseLoadFail");
                    String triggeredPlacementName3 = ((SuperwallEvent.PaywallResponseLoadFail) superwallPlacement).getTriggeredPlacementName();
                    linkedHashMap.put("triggeredPlacementName", triggeredPlacementName3 != null ? triggeredPlacementName3 : "");
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallResponseLoadComplete) {
                    linkedHashMap.put("event", "paywallResponseLoadComplete");
                    SuperwallEvent.PaywallResponseLoadComplete paywallResponseLoadComplete = (SuperwallEvent.PaywallResponseLoadComplete) superwallPlacement;
                    String triggeredPlacementName4 = paywallResponseLoadComplete.getTriggeredPlacementName();
                    linkedHashMap.put("triggeredPlacementName", triggeredPlacementName4 != null ? triggeredPlacementName4 : "");
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(paywallResponseLoadComplete.getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallWebviewLoadStart) {
                    linkedHashMap.put("event", "paywallWebviewLoadStart");
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallWebviewLoadStart) superwallPlacement).getPaywallInfo()));
                    return linkedHashMap;
                }
                if (superwallPlacement instanceof SuperwallEvent.PaywallWebviewLoadFail) {
                    linkedHashMap.put("event", "paywallWebviewLoadFail");
                    SuperwallEvent.PaywallWebviewLoadFail paywallWebviewLoadFail = (SuperwallEvent.PaywallWebviewLoadFail) superwallPlacement;
                    linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(paywallWebviewLoadFail.getPaywallInfo()));
                    WebviewError errorMessage = paywallWebviewLoadFail.getErrorMessage();
                    if (errorMessage != null) {
                        linkedHashMap.put("errorMessage", errorMessage.toString());
                        return linkedHashMap;
                    }
                } else {
                    if (superwallPlacement instanceof SuperwallEvent.PaywallWebviewLoadComplete) {
                        linkedHashMap.put("event", "paywallWebviewLoadComplete");
                        linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallWebviewLoadComplete) superwallPlacement).getPaywallInfo()));
                        return linkedHashMap;
                    }
                    if (superwallPlacement instanceof SuperwallEvent.PaywallWebviewLoadTimeout) {
                        linkedHashMap.put("event", "paywallWebviewLoadTimeout");
                        linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallWebviewLoadTimeout) superwallPlacement).getPaywallInfo()));
                        return linkedHashMap;
                    }
                    if (superwallPlacement instanceof SuperwallEvent.PaywallProductsLoadStart) {
                        linkedHashMap.put("event", "paywallProductsLoadStart");
                        SuperwallEvent.PaywallProductsLoadStart paywallProductsLoadStart = (SuperwallEvent.PaywallProductsLoadStart) superwallPlacement;
                        String triggeredPlacementName5 = paywallProductsLoadStart.getTriggeredPlacementName();
                        linkedHashMap.put("triggeredPlacementName", triggeredPlacementName5 != null ? triggeredPlacementName5 : "");
                        linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(paywallProductsLoadStart.getPaywallInfo()));
                        return linkedHashMap;
                    }
                    if (superwallPlacement instanceof SuperwallEvent.PaywallProductsLoadFail) {
                        linkedHashMap.put("event", "paywallProductsLoadFail");
                        SuperwallEvent.PaywallProductsLoadFail paywallProductsLoadFail = (SuperwallEvent.PaywallProductsLoadFail) superwallPlacement;
                        String triggeredPlacementName6 = paywallProductsLoadFail.getTriggeredPlacementName();
                        linkedHashMap.put("triggeredPlacementName", triggeredPlacementName6 != null ? triggeredPlacementName6 : "");
                        linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(paywallProductsLoadFail.getPaywallInfo()));
                        String errorMessage2 = paywallProductsLoadFail.getErrorMessage();
                        if (errorMessage2 != null) {
                            linkedHashMap.put("errorMessage", errorMessage2);
                            return linkedHashMap;
                        }
                    } else {
                        if (superwallPlacement instanceof SuperwallEvent.PaywallProductsLoadComplete) {
                            linkedHashMap.put("event", "paywallProductsLoadComplete");
                            String triggeredPlacementName7 = ((SuperwallEvent.PaywallProductsLoadComplete) superwallPlacement).getTriggeredPlacementName();
                            linkedHashMap.put("triggeredPlacementName", triggeredPlacementName7 != null ? triggeredPlacementName7 : "");
                            return linkedHashMap;
                        }
                        if (superwallPlacement instanceof SuperwallEvent.SurveyResponse) {
                            linkedHashMap.put("event", "surveyResponse");
                            SuperwallEvent.SurveyResponse surveyResponse = (SuperwallEvent.SurveyResponse) superwallPlacement;
                            linkedHashMap.put("survey", SurveyKt.toJson(surveyResponse.getSurvey()));
                            linkedHashMap.put("selectedOption", SurveyKt.toJson(surveyResponse.getSelectedOption()));
                            String customResponse = surveyResponse.getCustomResponse();
                            linkedHashMap.put("customResponse", customResponse != null ? customResponse : "");
                            linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(surveyResponse.getPaywallInfo()));
                            return linkedHashMap;
                        }
                        if (superwallPlacement instanceof SuperwallEvent.PaywallPresentationRequest) {
                            linkedHashMap.put("event", "paywallPresentationRequest");
                            SuperwallEvent.PaywallPresentationRequest paywallPresentationRequest = (SuperwallEvent.PaywallPresentationRequest) superwallPlacement;
                            linkedHashMap.put("status", PaywallPresentationRequestStatusKt.toJson(paywallPresentationRequest.getStatus()));
                            PaywallPresentationRequestStatusReason reason = paywallPresentationRequest.getReason();
                            if (reason != null && (json = PaywallPresentationRequestStatusKt.toJson(reason)) != null) {
                                linkedHashMap.put("reason", json);
                                return linkedHashMap;
                            }
                        } else {
                            if (superwallPlacement instanceof SuperwallEvent.SurveyClose) {
                                linkedHashMap.put("event", "surveyClose");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ConfigAttributes) {
                                linkedHashMap.put("event", "configAttributes");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.CustomPlacement) {
                                linkedHashMap.put("event", "customPlacement");
                                SuperwallEvent.CustomPlacement customPlacement = (SuperwallEvent.CustomPlacement) superwallPlacement;
                                linkedHashMap.put("name", customPlacement.getPlacementName());
                                linkedHashMap.put(NativeProtocol.WEB_DIALOG_PARAMS, customPlacement.getParams());
                                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(customPlacement.getPaywallInfo()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PaywallWebviewLoadFallback) {
                                linkedHashMap.put("event", "paywallWebviewLoadFallback");
                                linkedHashMap.put("paywallInfo", PaywallInfoKt.toJson(((SuperwallEvent.PaywallWebviewLoadFallback) superwallPlacement).getPaywallInfo()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ConfigFail) {
                                linkedHashMap.put("event", "configFail");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ConfirmAllAssignments) {
                                linkedHashMap.put("event", "confirmAllAssignments");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PaywallResourceLoadFail) {
                                linkedHashMap.put("event", "paywallResourceLoadFail");
                                SuperwallEvent.PaywallResourceLoadFail paywallResourceLoadFail = (SuperwallEvent.PaywallResourceLoadFail) superwallPlacement;
                                linkedHashMap.put("url", paywallResourceLoadFail.getUrl().toString());
                                linkedHashMap.put("error", paywallResourceLoadFail.getError());
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ShimmerViewComplete) {
                                linkedHashMap.put("event", "shimmerViewComplete");
                                linkedHashMap.put(TypedValues.TransitionType.S_DURATION, Double.valueOf(((SuperwallEvent.ShimmerViewComplete) superwallPlacement).getDuration()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ShimmerViewStart) {
                                linkedHashMap.put("event", "shimmerViewStart");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.RedemptionComplete) {
                                linkedHashMap.put("event", "redemptionComplete");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.RedemptionFail) {
                                linkedHashMap.put("event", "redemptionFail");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.RedemptionStart) {
                                linkedHashMap.put("event", "redemptionStart");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.EnrichmentStart) {
                                linkedHashMap.put("event", "enrichmentStart");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.EnrichmentFail) {
                                linkedHashMap.put("event", "enrichmentFail");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.EnrichmentComplete) {
                                linkedHashMap.put("event", "enrichmentComplete");
                                SuperwallEvent.EnrichmentComplete enrichmentComplete = (SuperwallEvent.EnrichmentComplete) superwallPlacement;
                                linkedHashMap.put("userEnrichment", enrichmentComplete.getUserEnrichment());
                                linkedHashMap.put("deviceEnrichment", enrichmentComplete.getDeviceEnrichment());
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.ReviewRequested) {
                                linkedHashMap.put("event", "reviewRequested");
                                linkedHashMap.put("count", Integer.valueOf(((SuperwallEvent.ReviewRequested) superwallPlacement).getCount()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.CustomerInfoDidChange) {
                                linkedHashMap.put("event", "customerInfoDidChange");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PermissionRequested) {
                                linkedHashMap.put("event", "permissionRequested");
                                SuperwallEvent.PermissionRequested permissionRequested = (SuperwallEvent.PermissionRequested) superwallPlacement;
                                linkedHashMap.put("permissionName", permissionRequested.getPermissionName());
                                linkedHashMap.put("paywallIdentifier", permissionRequested.getPaywallIdentifier());
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PermissionGranted) {
                                linkedHashMap.put("event", "permissionGranted");
                                SuperwallEvent.PermissionGranted permissionGranted = (SuperwallEvent.PermissionGranted) superwallPlacement;
                                linkedHashMap.put("permissionName", permissionGranted.getPermissionName());
                                linkedHashMap.put("paywallIdentifier", permissionGranted.getPaywallIdentifier());
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PermissionDenied) {
                                linkedHashMap.put("event", "permissionDenied");
                                SuperwallEvent.PermissionDenied permissionDenied = (SuperwallEvent.PermissionDenied) superwallPlacement;
                                linkedHashMap.put("permissionName", permissionDenied.getPermissionName());
                                linkedHashMap.put("paywallIdentifier", permissionDenied.getPaywallIdentifier());
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PaywallPreloadStart) {
                                linkedHashMap.put("event", "paywallPreloadStart");
                                linkedHashMap.put("paywallCount", Integer.valueOf(((SuperwallEvent.PaywallPreloadStart) superwallPlacement).getPaywallCount()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.PaywallPreloadComplete) {
                                linkedHashMap.put("event", "paywallPreloadComplete");
                                linkedHashMap.put("paywallCount", Integer.valueOf(((SuperwallEvent.PaywallPreloadComplete) superwallPlacement).getPaywallCount()));
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.TestModeModalOpen) {
                                linkedHashMap.put("event", "testModeModalOpen");
                                return linkedHashMap;
                            }
                            if (superwallPlacement instanceof SuperwallEvent.TestModeModalClose) {
                                linkedHashMap.put("event", "testModeModalClose");
                            }
                        }
                    }
                }
            }
            return linkedHashMap;
        }
    }
}
