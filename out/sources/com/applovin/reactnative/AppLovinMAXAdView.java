package com.applovin.reactnative;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.ads.MaxAdView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AppLovinMAXAdView extends ReactViewGroup {
    private MaxAdFormat adFormat;
    private String adUnitId;
    private int adViewId;
    private boolean adaptiveBannerEnabled;
    private boolean autoRefreshEnabled;
    private String customData;
    private Map<String, Object> extraParameters;
    private boolean loadOnMount;
    private Map<String, Object> localExtraParameters;
    private String placement;
    private final ReactContext reactContext;
    private AppLovinMAXAdViewUiComponent uiComponent;
    private static final Map<Integer, AppLovinMAXAdViewUiComponent> uiComponentInstances = new HashMap(2);
    private static final Map<Integer, AppLovinMAXAdViewUiComponent> preloadedUiComponentInstances = new HashMap(2);

    public static MaxAdView getInstance(String str) {
        for (Map.Entry<Integer, AppLovinMAXAdViewUiComponent> entry : preloadedUiComponentInstances.entrySet()) {
            if (entry.getValue().getAdUnitId().equals(str)) {
                return entry.getValue().getAdView();
            }
        }
        for (Map.Entry<Integer, AppLovinMAXAdViewUiComponent> entry2 : uiComponentInstances.entrySet()) {
            if (entry2.getValue().getAdUnitId().equals(str)) {
                return entry2.getValue().getAdView();
            }
        }
        return null;
    }

    public static boolean hasPreloadedAdView(int i) {
        return preloadedUiComponentInstances.get(Integer.valueOf(i)) != null;
    }

    public static void preloadNativeUIComponentAdView(String str, MaxAdFormat maxAdFormat, boolean z, String str2, String str3, Map<String, Object> map, Map<String, Object> map2, Promise promise, ReactContext reactContext) {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = new AppLovinMAXAdViewUiComponent(str, maxAdFormat, z, reactContext);
        preloadedUiComponentInstances.put(Integer.valueOf(appLovinMAXAdViewUiComponent.hashCode()), appLovinMAXAdViewUiComponent);
        appLovinMAXAdViewUiComponent.setPlacement(str2);
        appLovinMAXAdViewUiComponent.setCustomData(str3);
        appLovinMAXAdViewUiComponent.setExtraParameters(map);
        appLovinMAXAdViewUiComponent.setLocalExtraParameters(map2);
        appLovinMAXAdViewUiComponent.loadAd();
        promise.resolve(Integer.valueOf(appLovinMAXAdViewUiComponent.hashCode()));
    }

    public static void destroyNativeUIComponentAdView(int i, Promise promise) {
        Map<Integer, AppLovinMAXAdViewUiComponent> map = preloadedUiComponentInstances;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = map.get(Integer.valueOf(i));
        if (appLovinMAXAdViewUiComponent == null) {
            promise.reject(new IllegalStateException("No preloaded AdView found to destroy"));
            return;
        }
        if (appLovinMAXAdViewUiComponent.hasContainerView()) {
            promise.reject(new IllegalStateException("Cannot destroy - the preloaded AdView is currently in use"));
            return;
        }
        map.remove(Integer.valueOf(i));
        appLovinMAXAdViewUiComponent.detachAdView();
        appLovinMAXAdViewUiComponent.destroy();
        promise.resolve(null);
    }

    public AppLovinMAXAdView(Context context) {
        super(context);
        this.reactContext = (ReactContext) context;
    }

    public void setAdUnitId(String str) {
        if (this.uiComponent != null) {
            AppLovinMAXModuleImpl.e("Attempting to set Ad Unit ID " + str + " after the native UI component is created");
        } else {
            this.adUnitId = str;
        }
    }

    public void setAdFormat(String str) {
        if (this.uiComponent != null) {
            AppLovinMAXModuleImpl.e("Attempting to set ad format " + str + " after the native UI component is created");
            return;
        }
        if ("BANNER".equalsIgnoreCase(str)) {
            this.adFormat = AppLovinMAXModuleImpl.getDeviceSpecificBannerAdViewAdFormat(this.reactContext);
        } else if ("MREC".equalsIgnoreCase(str)) {
            this.adFormat = MaxAdFormat.MREC;
        } else {
            AppLovinMAXModuleImpl.e("Attempting to set an invalid ad format of \"" + str + "\" for " + this.adUnitId);
        }
    }

    public void setAdViewId(int i) {
        this.adViewId = i;
    }

    public void setPlacement(String str) {
        this.placement = str;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setPlacement(str);
        }
    }

    public void setCustomData(String str) {
        this.customData = str;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setCustomData(str);
        }
    }

    public void setAdaptiveBannerEnabled(boolean z) {
        this.adaptiveBannerEnabled = z;
    }

    public void setAutoRefreshEnabled(boolean z) {
        this.autoRefreshEnabled = z;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(z);
        }
    }

    public void setLoadOnMount(boolean z) {
        this.loadOnMount = z;
    }

    public void setExtraParameters(ReadableArray readableArray) {
        this.extraParameters = AppLovinMAXUtils.convertReadbleArrayToHashMap(readableArray);
    }

    public void setLocalExtraParameters(ReadableArray readableArray) {
        Map<String, Object> mapConvertReadbleArrayToHashMap = AppLovinMAXUtils.convertReadbleArrayToHashMap(readableArray);
        if (mapConvertReadbleArrayToHashMap == null) {
            return;
        }
        Map<String, Object> map = this.localExtraParameters;
        if (map != null) {
            map.putAll(mapConvertReadbleArrayToHashMap);
        } else {
            this.localExtraParameters = mapConvertReadbleArrayToHashMap;
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.uiComponent != null) {
            postDelayed(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXAdView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestLayout$0();
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestLayout$0() {
        this.uiComponent.measureAndLayout(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(false);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
        }
    }

    public void onSetProps() {
        maybeAttachAdView();
    }

    private void maybeAttachAdView() {
        final String str = this.adUnitId;
        final MaxAdFormat maxAdFormat = this.adFormat;
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXAdView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$maybeAttachAdView$1(str, maxAdFormat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeAttachAdView$1(String str, MaxAdFormat maxAdFormat) {
        if (AppLovinMAXModuleImpl.getInstance().getSdk() == null) {
            AppLovinMAXModuleImpl.logUninitializedAccessError("AppLovinMAXAdView.maybeAttachAdView");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AppLovinMAXModuleImpl.e("Attempting to attach a native UI component without Ad Unit ID");
            return;
        }
        if (maxAdFormat == null) {
            AppLovinMAXModuleImpl.e("Attempting to attach a native UI component without ad format");
            return;
        }
        if (this.uiComponent != null) {
            AppLovinMAXModuleImpl.e("Attempting to re-attach with existing AdView (" + this.uiComponent.hashCode() + ") for Ad Unit ID " + str);
            return;
        }
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = preloadedUiComponentInstances.get(Integer.valueOf(this.adViewId));
        this.uiComponent = appLovinMAXAdViewUiComponent;
        if (appLovinMAXAdViewUiComponent != null && !appLovinMAXAdViewUiComponent.hasContainerView() && !this.uiComponent.isAdViewAttached()) {
            AppLovinMAXModuleImpl.d("Mounting the preloaded AdView (" + this.adViewId + ") for Ad Unit ID " + str);
            this.uiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
            this.uiComponent.attachAdView(this);
            return;
        }
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent2 = new AppLovinMAXAdViewUiComponent(str, maxAdFormat, this.adaptiveBannerEnabled, this.reactContext);
        this.uiComponent = appLovinMAXAdViewUiComponent2;
        int iHashCode = appLovinMAXAdViewUiComponent2.hashCode();
        this.adViewId = iHashCode;
        uiComponentInstances.put(Integer.valueOf(iHashCode), this.uiComponent);
        AppLovinMAXModuleImpl.d("Mounting a new AdView (" + this.adViewId + ") for Ad Unit ID " + str);
        this.uiComponent.setPlacement(this.placement);
        this.uiComponent.setCustomData(this.customData);
        this.uiComponent.setExtraParameters(this.extraParameters);
        this.uiComponent.setLocalExtraParameters(this.localExtraParameters);
        this.uiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
        this.uiComponent.attachAdView(this);
        if (this.loadOnMount) {
            this.uiComponent.loadAd();
        }
    }

    public void loadAd() {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent == null) {
            AppLovinMAXModuleImpl.e("Attempting to load uninitialized native UI component for " + this.adUnitId);
        } else {
            appLovinMAXAdViewUiComponent.loadAd();
        }
    }

    public void destroy() {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.detachAdView();
            if (this.uiComponent == preloadedUiComponentInstances.get(Integer.valueOf(this.adViewId))) {
                AppLovinMAXModuleImpl.d("Unmounting the preloaded AdView (" + this.adViewId + ") for Ad Unit ID " + this.adUnitId);
                this.uiComponent.setAutoRefreshEnabled(false);
            } else {
                AppLovinMAXModuleImpl.d("Unmounting the AdView (" + this.adViewId + ") to destroy for Ad Unit ID " + this.adUnitId);
                uiComponentInstances.remove(Integer.valueOf(this.adViewId));
                this.uiComponent.destroy();
            }
        }
    }
}
