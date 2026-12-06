package com.revenuecat.purchases.react.ui;

import android.app.Activity;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.revenuecat.purchases.hybridcommon.ui.PaywallHelpersKt;
import com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper;
import com.revenuecat.purchases.hybridcommon.ui.PaywallResultListener;
import com.revenuecat.purchases.hybridcommon.ui.PaywallSource;
import com.revenuecat.purchases.hybridcommon.ui.PresentPaywallOptions;
import com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult;
import com.revenuecat.purchases.ui.revenuecatui.fonts.PaywallFontFamily;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RNPaywallsModule.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016JG\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017JH\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0012H\u0007J\u0012\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0007J\u0017\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0002\u0010\"JQ\u0010\f\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010$R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006&"}, d2 = {"Lcom/revenuecat/purchases/react/ui/RNPaywallsModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "currentFragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "getCurrentFragmentActivity", "()Landroidx/fragment/app/FragmentActivity;", "getName", "", "presentPaywall", "", "offeringIdentifier", "presentedOfferingContext", "Lcom/facebook/react/bridge/ReadableMap;", "displayCloseButton", "", "fontFamily", "customVariables", BaseJavaModule.METHOD_TYPE_PROMISE, "Lcom/facebook/react/bridge/Promise;", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "presentPaywallIfNeeded", "requiredEntitlementIdentifier", "resumePurchasePackageInitiated", "requestId", "shouldProceed", "addListener", "eventName", "removeListeners", "count", "", "(Ljava/lang/Integer;)V", "fontFamilyName", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "Companion", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNPaywallsModule extends ReactContextBaseJavaModule {
    public static final String NAME = "RNPaywalls";

    @ReactMethod
    public final void addListener(String eventName) {
    }

    @ReactMethod
    public final void removeListeners(Integer count) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNPaywallsModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    private final FragmentActivity getCurrentFragmentActivity() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (FragmentActivity) currentActivity;
        }
        Log.e(NAME, "RevenueCat paywalls require applications to use a FragmentActivity");
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public final void presentPaywall(String offeringIdentifier, ReadableMap presentedOfferingContext, Boolean displayCloseButton, String fontFamily, ReadableMap customVariables, Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        presentPaywall(null, offeringIdentifier, presentedOfferingContext, displayCloseButton, fontFamily, customVariables, promise);
    }

    @ReactMethod
    public final void presentPaywallIfNeeded(String requiredEntitlementIdentifier, String offeringIdentifier, ReadableMap presentedOfferingContext, boolean displayCloseButton, String fontFamily, ReadableMap customVariables, Promise promise) {
        Intrinsics.checkNotNullParameter(requiredEntitlementIdentifier, "requiredEntitlementIdentifier");
        Intrinsics.checkNotNullParameter(promise, "promise");
        presentPaywall(requiredEntitlementIdentifier, offeringIdentifier, presentedOfferingContext, Boolean.valueOf(displayCloseButton), fontFamily, customVariables, promise);
    }

    @ReactMethod
    public final void resumePurchasePackageInitiated(String requestId, boolean shouldProceed) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        PaywallListenerWrapper.INSTANCE.resumePurchasePackageInitiated(requestId, shouldProceed);
    }

    private final void presentPaywall(final String requiredEntitlementIdentifier, String offeringIdentifier, ReadableMap presentedOfferingContext, final Boolean displayCloseButton, String fontFamilyName, ReadableMap customVariables, final Promise promise) {
        final PaywallFontFamily paywallFontFamily;
        PaywallSource.DefaultOffering offeringIdentifierWithPresentedOfferingContext;
        final FragmentActivity currentFragmentActivity = getCurrentFragmentActivity();
        if (currentFragmentActivity == null) {
            return;
        }
        LinkedHashMap linkedHashMap = null;
        if (fontFamilyName != null) {
            FontAssetManager fontAssetManager = FontAssetManager.INSTANCE;
            AssetManager assets = currentFragmentActivity.getResources().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            paywallFontFamily = fontAssetManager.getPaywallFontFamily(fontFamilyName, assets);
        } else {
            paywallFontFamily = null;
        }
        if (offeringIdentifier != null) {
            offeringIdentifierWithPresentedOfferingContext = new PaywallSource.OfferingIdentifierWithPresentedOfferingContext(offeringIdentifier, RNPurchasesConverters.INSTANCE.presentedOfferingContext(offeringIdentifier, presentedOfferingContext != null ? presentedOfferingContext.toHashMap() : null));
        } else {
            offeringIdentifierWithPresentedOfferingContext = PaywallSource.DefaultOffering.INSTANCE;
        }
        final PaywallSource paywallSource = offeringIdentifierWithPresentedOfferingContext;
        if (customVariables != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = customVariables.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                String string = customVariables.getString(strNextKey);
                if (string != null) {
                    linkedHashMap2.put(strNextKey, string);
                }
            }
            if (!linkedHashMap2.isEmpty()) {
                linkedHashMap = linkedHashMap2;
            }
        }
        final LinkedHashMap linkedHashMap3 = linkedHashMap;
        currentFragmentActivity.runOnUiThread(new Runnable() { // from class: com.revenuecat.purchases.react.ui.RNPaywallsModule$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RNPaywallsModule.presentPaywall$lambda$5(currentFragmentActivity, paywallSource, requiredEntitlementIdentifier, displayCloseButton, paywallFontFamily, linkedHashMap3, promise);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void presentPaywall$lambda$5(FragmentActivity fragmentActivity, PaywallSource paywallSource, String str, Boolean bool, PaywallFontFamily paywallFontFamily, Map map, final Promise promise) {
        PaywallHelpersKt.presentPaywallFromFragment(fragmentActivity, new PresentPaywallOptions(new PaywallResultListener() { // from class: com.revenuecat.purchases.react.ui.RNPaywallsModule$presentPaywall$1$1
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallResultListener
            @Deprecated(message = "Use onPaywallResult(paywallResult: String) instead", replaceWith = @ReplaceWith(expression = "onPaywallResult(paywallResult: String)", imports = {}))
            public void onPaywallResult(PaywallResult paywallResult) {
                PaywallResultListener.DefaultImpls.onPaywallResult(this, paywallResult);
            }

            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallResultListener
            public void onPaywallResult(String paywallResult) {
                Intrinsics.checkNotNullParameter(paywallResult, "paywallResult");
                promise.resolve(paywallResult);
            }
        }, paywallSource, str, bool, paywallFontFamily, map, null, null, 192, null));
    }
}
