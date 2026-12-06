package com.revenuecat.purchases.hybridcommon.ui;

import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.customercenter.CustomerCenterListener;
import com.revenuecat.purchases.customercenter.CustomerCenterManagementOption;
import com.revenuecat.purchases.hybridcommon.mappers.CustomerInfoMapperKt;
import com.revenuecat.purchases.hybridcommon.mappers.PurchasesErrorKt;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerCenterListenerWrapper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H&J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H&J$\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00042\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H&J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001e\u0010\u001a\u001a\u00020\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H&J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H&J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u0004H&¨\u0006\u001f"}, d2 = {"Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;", "Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;", "()V", "onCustomActionSelectedWrapper", "", "actionId", "", "purchaseIdentifier", "onFeedbackSurveyCompleted", "feedbackSurveyOptionId", "onFeedbackSurveyCompletedWrapper", "onManagementOptionSelected", "action", "Lcom/revenuecat/purchases/customercenter/CustomerCenterManagementOption;", "onManagementOptionSelectedWrapper", "url", "customAction", "onRestoreCompleted", "customerInfo", "Lcom/revenuecat/purchases/CustomerInfo;", "onRestoreCompletedWrapper", "", "", "onRestoreFailed", "error", "Lcom/revenuecat/purchases/PurchasesError;", "onRestoreFailedWrapper", "onRestoreStarted", "onRestoreStartedWrapper", "onShowingManageSubscriptions", "onShowingManageSubscriptionsWrapper", "hybridcommon-ui_bc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CustomerCenterListenerWrapper implements CustomerCenterListener {
    public abstract void onCustomActionSelectedWrapper(String actionId, String purchaseIdentifier);

    public abstract void onFeedbackSurveyCompletedWrapper(String feedbackSurveyOptionId);

    public abstract void onManagementOptionSelectedWrapper(String action, String url);

    @Deprecated(message = "Use onCustomActionSelectedWrapper instead.")
    public abstract void onManagementOptionSelectedWrapper(String action, String customAction, String purchaseIdentifier);

    public abstract void onRestoreCompletedWrapper(Map<String, ? extends Object> customerInfo);

    public abstract void onRestoreFailedWrapper(Map<String, ? extends Object> error);

    public abstract void onRestoreStartedWrapper();

    public abstract void onShowingManageSubscriptionsWrapper();

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onFeedbackSurveyCompleted(String feedbackSurveyOptionId) {
        Intrinsics.checkNotNullParameter(feedbackSurveyOptionId, "feedbackSurveyOptionId");
        onFeedbackSurveyCompletedWrapper(feedbackSurveyOptionId);
    }

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onRestoreCompleted(CustomerInfo customerInfo) {
        Intrinsics.checkNotNullParameter(customerInfo, "customerInfo");
        onRestoreCompletedWrapper(CustomerInfoMapperKt.map(customerInfo));
    }

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onRestoreFailed(PurchasesError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        onRestoreFailedWrapper(PurchasesErrorKt.map$default(error, null, 1, null).getInfo());
    }

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onRestoreStarted() {
        onRestoreStartedWrapper();
    }

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onShowingManageSubscriptions() {
        onShowingManageSubscriptionsWrapper();
    }

    @Override // com.revenuecat.purchases.customercenter.CustomerCenterListener
    public void onManagementOptionSelected(CustomerCenterManagementOption action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof CustomerCenterManagementOption.CustomUrl) {
            onManagementOptionSelectedWrapper(CustomerCenterListenerWrapperKt.getOptionName(action), ((CustomerCenterManagementOption.CustomUrl) action).getUri().toString());
        } else {
            if (!(action instanceof CustomerCenterManagementOption.CustomAction)) {
                onManagementOptionSelectedWrapper(CustomerCenterListenerWrapperKt.getOptionName(action), null);
                return;
            }
            CustomerCenterManagementOption.CustomAction customAction = (CustomerCenterManagementOption.CustomAction) action;
            onCustomActionSelectedWrapper(customAction.getActionIdentifier(), customAction.getPurchaseIdentifier());
            onManagementOptionSelectedWrapper(CustomerCenterListenerWrapperKt.getOptionName(action), customAction.getActionIdentifier(), customAction.getPurchaseIdentifier());
        }
    }
}
