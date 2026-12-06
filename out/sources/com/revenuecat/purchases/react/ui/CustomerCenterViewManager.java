package com.revenuecat.purchases.react.ui;

import android.util.Log;
import android.view.View;
import com.facebook.internal.NativeProtocol;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper;
import com.revenuecat.purchases.react.ui.customercenter.events.CustomerCenterEventName;
import com.revenuecat.purchases.react.ui.views.WrappedCustomerCenterView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerCenterViewManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J,\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0011*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J*\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002J*\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002J*\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010!H\u0002¨\u0006#"}, d2 = {"Lcom/revenuecat/purchases/react/ui/CustomerCenterViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/revenuecat/purchases/react/ui/views/WrappedCustomerCenterView;", "<init>", "()V", "getName", "", "getExportedCustomDirectEventTypeConstants", "", "", "createViewInstance", "themedReactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "onDropViewInstance", "", "view", "putEvent", "Lcom/facebook/react/common/MapBuilder$Builder;", "event", "Lcom/revenuecat/purchases/react/ui/customercenter/events/CustomerCenterEventName;", "emitDismissEvent", "context", "Lcom/facebook/react/bridge/ReactContext;", "createCustomerCenterListener", "Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;", "emitManagementOptionSelectedEvent", "action", "url", "emitCustomActionSelectedEvent", "actionId", "purchaseIdentifier", "emitEvent", NativeProtocol.WEB_DIALOG_PARAMS, "Lcom/facebook/react/bridge/WritableMap;", "Companion", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomerCenterViewManager extends SimpleViewManager<WrappedCustomerCenterView> {
    public static final String REACT_CLASS = "CustomerCenterView";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(MapBuilder.builder(), CustomerCenterEventName.ON_DISMISS), CustomerCenterEventName.ON_CUSTOM_ACTION_SELECTED), CustomerCenterEventName.ON_RESTORE_STARTED), CustomerCenterEventName.ON_RESTORE_COMPLETED), CustomerCenterEventName.ON_RESTORE_FAILED), CustomerCenterEventName.ON_SHOWING_MANAGE_SUBSCRIPTIONS), CustomerCenterEventName.ON_FEEDBACK_SURVEY_COMPLETED), CustomerCenterEventName.ON_MANAGEMENT_OPTION_SELECTED), CustomerCenterEventName.ON_REFUND_REQUEST_STARTED), CustomerCenterEventName.ON_REFUND_REQUEST_COMPLETED).build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public WrappedCustomerCenterView createViewInstance(final ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        final WrappedCustomerCenterView wrappedCustomerCenterView = new WrappedCustomerCenterView(themedReactContext);
        wrappedCustomerCenterView.setId(View.generateViewId());
        wrappedCustomerCenterView.setDismissHandler(new Function0() { // from class: com.revenuecat.purchases.react.ui.CustomerCenterViewManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CustomerCenterViewManager.createViewInstance$lambda$0(this.f$0, themedReactContext, wrappedCustomerCenterView);
            }
        });
        wrappedCustomerCenterView.setCustomerCenterListener(createCustomerCenterListener(themedReactContext, wrappedCustomerCenterView));
        return wrappedCustomerCenterView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createViewInstance$lambda$0(CustomerCenterViewManager customerCenterViewManager, ThemedReactContext themedReactContext, WrappedCustomerCenterView wrappedCustomerCenterView) {
        customerCenterViewManager.emitDismissEvent(themedReactContext, wrappedCustomerCenterView);
        return Unit.INSTANCE;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(WrappedCustomerCenterView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onDropViewInstance(view);
        view.setCustomerCenterListener(null);
    }

    private final MapBuilder.Builder<String, Object> putEvent(MapBuilder.Builder<String, Object> builder, CustomerCenterEventName customerCenterEventName) {
        return builder.put(customerCenterEventName.getEventName(), MapBuilder.of("registrationName", customerCenterEventName.getEventName()));
    }

    private final void emitDismissEvent(ReactContext context, WrappedCustomerCenterView view) {
        Log.d(REACT_CLASS, "CustomerCenter dismiss event triggered");
        emitEvent(context, view, CustomerCenterEventName.ON_DISMISS, null);
    }

    private final CustomerCenterListenerWrapper createCustomerCenterListener(final ThemedReactContext themedReactContext, final WrappedCustomerCenterView view) {
        return new CustomerCenterListenerWrapper() { // from class: com.revenuecat.purchases.react.ui.CustomerCenterViewManager.createCustomerCenterListener.1
            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onManagementOptionSelectedWrapper(String action, String customAction, String purchaseIdentifier) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreStartedWrapper() {
                CustomerCenterViewManager.this.emitEvent(themedReactContext, view, CustomerCenterEventName.ON_RESTORE_STARTED, Arguments.createMap());
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreCompletedWrapper(Map<String, ? extends Object> customerInfo) {
                Intrinsics.checkNotNullParameter(customerInfo, "customerInfo");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("customerInfo", RNPurchasesConverters.convertMapToWriteableMap(customerInfo));
                CustomerCenterViewManager.this.emitEvent(themedReactContext, view, CustomerCenterEventName.ON_RESTORE_COMPLETED, writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreFailedWrapper(Map<String, ? extends Object> error) {
                Intrinsics.checkNotNullParameter(error, "error");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("error", RNPurchasesConverters.convertMapToWriteableMap(error));
                CustomerCenterViewManager.this.emitEvent(themedReactContext, view, CustomerCenterEventName.ON_RESTORE_FAILED, writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onShowingManageSubscriptionsWrapper() {
                CustomerCenterViewManager.this.emitEvent(themedReactContext, view, CustomerCenterEventName.ON_SHOWING_MANAGE_SUBSCRIPTIONS, Arguments.createMap());
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onFeedbackSurveyCompletedWrapper(String feedbackSurveyOptionId) {
                Intrinsics.checkNotNullParameter(feedbackSurveyOptionId, "feedbackSurveyOptionId");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("feedbackSurveyOptionId", feedbackSurveyOptionId);
                CustomerCenterViewManager.this.emitEvent(themedReactContext, view, CustomerCenterEventName.ON_FEEDBACK_SURVEY_COMPLETED, writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onManagementOptionSelectedWrapper(String action, String url) {
                Intrinsics.checkNotNullParameter(action, "action");
                CustomerCenterViewManager.this.emitManagementOptionSelectedEvent(themedReactContext, view, action, url);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onCustomActionSelectedWrapper(String actionId, String purchaseIdentifier) {
                Intrinsics.checkNotNullParameter(actionId, "actionId");
                CustomerCenterViewManager.this.emitCustomActionSelectedEvent(themedReactContext, view, actionId, purchaseIdentifier);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitManagementOptionSelectedEvent(ReactContext context, WrappedCustomerCenterView view, String action, String url) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("option", action);
        if (url != null) {
            writableNativeMap.putString("url", url);
        } else {
            writableNativeMap.putNull("url");
        }
        emitEvent(context, view, CustomerCenterEventName.ON_MANAGEMENT_OPTION_SELECTED, writableNativeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitCustomActionSelectedEvent(ReactContext context, WrappedCustomerCenterView view, String actionId, String purchaseIdentifier) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("actionId", actionId);
        if (purchaseIdentifier != null) {
            writableNativeMap.putString("purchaseIdentifier", purchaseIdentifier);
        } else {
            writableNativeMap.putNull("purchaseIdentifier");
        }
        emitEvent(context, view, CustomerCenterEventName.ON_CUSTOM_ACTION_SELECTED, writableNativeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitEvent(ReactContext context, WrappedCustomerCenterView view, CustomerCenterEventName event, WritableMap params) {
        ((RCTEventEmitter) context.getJSModule(RCTEventEmitter.class)).receiveEvent(view.getId(), event.getEventName(), params);
    }
}
