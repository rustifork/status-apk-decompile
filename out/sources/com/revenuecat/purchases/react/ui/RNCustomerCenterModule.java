package com.revenuecat.purchases.react.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.facebook.internal.NativeProtocol;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.customercenter.CustomerCenterListener;
import com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper;
import com.revenuecat.purchases.ui.revenuecatui.customercenter.ShowCustomerCenter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RNCustomerCenterModule.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0007J\u0017\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/revenuecat/purchases/react/ui/RNCustomerCenterModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "customerCenterPromise", "Lcom/facebook/react/bridge/Promise;", "activityEventListener", "Lcom/facebook/react/bridge/ActivityEventListener;", "getName", "", "presentCustomerCenter", "", BaseJavaModule.METHOD_TYPE_PROMISE, "addListener", "eventName", "removeListeners", "count", "", "(Ljava/lang/Integer;)V", "presentCustomerCenterFromActivity", "activity", "Landroid/app/Activity;", "createCustomerCenterListener", "Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;", "sendEvent", NativeProtocol.WEB_DIALOG_PARAMS, "Lcom/facebook/react/bridge/WritableMap;", "Companion", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNCustomerCenterModule extends ReactContextBaseJavaModule {
    public static final String NAME = "RNCustomerCenter";
    private static final int REQUEST_CODE_CUSTOMER_CENTER = 1001;
    private final ActivityEventListener activityEventListener;
    private Promise customerCenterPromise;
    private final ReactApplicationContext reactContext;

    @ReactMethod
    public final void addListener(String eventName) {
    }

    @ReactMethod
    public final void removeListeners(Integer count) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNCustomerCenterModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        BaseActivityEventListener baseActivityEventListener = new BaseActivityEventListener() { // from class: com.revenuecat.purchases.react.ui.RNCustomerCenterModule$activityEventListener$1
            @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
            public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent intent) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (requestCode == 1001) {
                    if (resultCode == -1) {
                        Promise promise = this.this$0.customerCenterPromise;
                        if (promise != null) {
                            promise.resolve(null);
                        }
                    } else {
                        Promise promise2 = this.this$0.customerCenterPromise;
                        if (promise2 != null) {
                            promise2.reject("CUSTOMER_CENTER_ERROR", "Customer Center closed with result code: " + resultCode, (Throwable) null);
                        }
                    }
                    this.this$0.customerCenterPromise = null;
                }
            }
        };
        this.activityEventListener = baseActivityEventListener;
        reactContext.addActivityEventListener(baseActivityEventListener);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public final void presentCustomerCenter(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            this.customerCenterPromise = promise;
            presentCustomerCenterFromActivity(currentActivity);
        } else {
            promise.reject("CUSTOMER_CENTER_MISSING_ACTIVITY", "Could not present Customer Center. There's no activity", (Throwable) null);
        }
    }

    private final void presentCustomerCenterFromActivity(Activity activity) {
        Purchases.INSTANCE.getSharedInstance().setCustomerCenterListener(createCustomerCenterListener());
        activity.startActivityForResult(new ShowCustomerCenter().createIntent((Context) activity, Unit.INSTANCE), 1001);
    }

    private final CustomerCenterListener createCustomerCenterListener() {
        return new CustomerCenterListenerWrapper() { // from class: com.revenuecat.purchases.react.ui.RNCustomerCenterModule.createCustomerCenterListener.1
            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onManagementOptionSelectedWrapper(String action, String customAction, String purchaseIdentifier) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onFeedbackSurveyCompletedWrapper(String feedbackSurveyOptionId) {
                Intrinsics.checkNotNullParameter(feedbackSurveyOptionId, "feedbackSurveyOptionId");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("feedbackSurveyOptionId", feedbackSurveyOptionId);
                RNCustomerCenterModule.this.sendEvent("onFeedbackSurveyCompleted", writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onManagementOptionSelectedWrapper(String action, String url) {
                Intrinsics.checkNotNullParameter(action, "action");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("option", action);
                writableNativeMap.putString("url", url);
                RNCustomerCenterModule.this.sendEvent("onManagementOptionSelected", writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onCustomActionSelectedWrapper(String actionId, String purchaseIdentifier) {
                Intrinsics.checkNotNullParameter(actionId, "actionId");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("actionId", actionId);
                writableNativeMap.putString("purchaseIdentifier", purchaseIdentifier);
                RNCustomerCenterModule.this.sendEvent("onCustomActionSelected", writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onShowingManageSubscriptionsWrapper() {
                RNCustomerCenterModule.this.sendEvent("onShowingManageSubscriptions", null);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreCompletedWrapper(Map<String, ? extends Object> customerInfo) {
                Intrinsics.checkNotNullParameter(customerInfo, "customerInfo");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("customerInfo", RNPurchasesConverters.convertMapToWriteableMap(customerInfo));
                RNCustomerCenterModule.this.sendEvent("onRestoreCompleted", writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreFailedWrapper(Map<String, ? extends Object> error) {
                Intrinsics.checkNotNullParameter(error, "error");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("error", RNPurchasesConverters.convertMapToWriteableMap(error));
                RNCustomerCenterModule.this.sendEvent("onRestoreFailed", writableNativeMap);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.CustomerCenterListenerWrapper
            public void onRestoreStartedWrapper() {
                RNCustomerCenterModule.this.sendEvent("onRestoreStarted", null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(final String eventName, final WritableMap params) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.revenuecat.purchases.react.ui.RNCustomerCenterModule$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RNCustomerCenterModule.sendEvent$lambda$2(this.f$0, eventName, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEvent$lambda$2(RNCustomerCenterModule rNCustomerCenterModule, String str, WritableMap writableMap) {
        try {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) rNCustomerCenterModule.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
        } catch (Exception e) {
            Log.e(NAME, "Error sending event " + str, e);
        }
    }
}
