package com.applovin.reactnative;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.amazon.a.a.o.b;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.MaxSegment;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.appsflyer.AdRevenueScheme;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.unified.UnifiedMediationParams;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class AppLovinMAXModuleImpl implements LifecycleEventListener, MaxAdListener, MaxAdViewAdListener, MaxRewardedAdListener, MaxAdRevenueListener {
    private static final Map<String, String> ALCompatibleNativeSdkVersions;
    private static final String BOTTOM_CENTER = "bottom_center";
    private static final String BOTTOM_LEFT = "bottom_left";
    private static final String BOTTOM_RIGHT = "bottom_right";
    private static final String CENTERED = "centered";
    private static final String CENTER_LEFT = "center_left";
    private static final String CENTER_RIGHT = "center_right";
    private static final Point DEFAULT_AD_VIEW_OFFSET = new Point(0, 0);
    public static final String NAME = "AppLovinMAX";
    private static final String PLUGIN_VERSION = "9.5.0";
    private static final String SDK_TAG = "AppLovinSdk";
    private static final String TAG = "AppLovinMAXModule";
    private static final String TOP_CENTER = "top_center";
    private static final String TOP_LEFT = "top_left";
    private static final String TOP_RIGHT = "top_right";
    private static final String USER_GEOGRAPHY_GDPR = "G";
    private static final String USER_GEOGRAPHY_OTHER = "O";
    private static final String USER_GEOGRAPHY_UNKNOWN = "U";
    private static Activity currentActivity;
    public static AppLovinMAXModuleImpl instance;
    private List<String> initializationAdUnitIdsToSet;
    private boolean isPluginInitialized;
    private boolean isSdkInitialized;
    private int lastRotation;
    private final ReactApplicationContext reactContext;
    private final AppLovinSdk sdk;
    private AppLovinSdkConfiguration sdkConfiguration;
    private List<String> testDeviceAdvertisingIdsToSet;
    private WindowManager windowManager;
    private final MaxSegmentCollection.Builder segmentCollectionBuilder = MaxSegmentCollection.builder();
    private final Map<String, MaxInterstitialAd> interstitials = new HashMap(2);
    private final Map<String, MaxRewardedAd> rewardedAds = new HashMap(2);
    private final Map<String, MaxAppOpenAd> appOpenAds = new HashMap(2);
    private final Map<String, MaxAdView> adViews = new HashMap(2);
    private final Map<String, MaxAdFormat> adViewAdFormats = new HashMap(2);
    private final Map<String, String> adViewPositions = new HashMap(2);
    private final Map<String, Point> adViewOffsets = new HashMap(2);
    private final Map<String, Integer> adViewWidths = new HashMap(2);
    private final List<String> adUnitIdsToShowAfterCreate = new ArrayList(2);
    private final Set<String> disabledAdaptiveBannerAdUnitIds = new HashSet(2);

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    static {
        HashMap map = new HashMap();
        ALCompatibleNativeSdkVersions = map;
        map.put("9.5.0", "13.6.0");
        map.put("9.4.2", "13.5.1");
        map.put("9.4.2", "13.5.1");
        map.put("9.4.2", "13.5.1");
        map.put("9.4.1", "13.5.1");
        map.put("9.4.0", "13.5.0");
        map.put("9.3.1", "13.4.0");
        map.put("9.3.0", "13.4.0");
        map.put("9.2.1", "13.3.1");
        map.put("9.2.0", "13.3.0");
        map.put("9.1.0", "13.2.0");
        map.put("9.0.0", "13.0.1");
        map.put("8.2.0", "13.0.1");
        map.put("8.1.1", "13.0.1");
        map.put("8.1.0", "13.0.1");
        map.put("8.0.5", "13.0.1");
        map.put("8.0.4", "13.0.0");
        map.put("8.0.3", "13.0.0");
        map.put("8.0.2", "13.0.0");
        map.put("8.0.1", "13.0.0");
        map.put("8.0.0", "13.0.0");
    }

    public static AppLovinMAXModuleImpl getInstance() {
        return instance;
    }

    public AppLovinSdk getSdk() {
        return this.sdk;
    }

    public AppLovinMAXModuleImpl(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
        if (!isInclusiveVersion(AppLovinSdk.VERSION, ALCompatibleNativeSdkVersions.get("9.5.0"), null)) {
            throw new RuntimeException("Incompatible native SDK version " + AppLovinSdk.VERSION + " found for plugin 9.5.0");
        }
        instance = this;
        currentActivity = reactApplicationContext.getCurrentActivity();
        this.sdk = AppLovinSdk.getInstance(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private Activity maybeGetCurrentActivity() {
        if (this.reactContext.hasCurrentActivity()) {
            currentActivity = this.reactContext.getCurrentActivity();
        }
        return currentActivity;
    }

    public void isInitialized(Promise promise) {
        promise.resolve(Boolean.valueOf(this.isPluginInitialized && this.isSdkInitialized));
    }

    public void initialize(String str, String str2, final Promise promise) {
        if (this.isPluginInitialized) {
            promise.resolve(getInitializationMessage());
            return;
        }
        this.isPluginInitialized = true;
        d("Initializing AppLovin MAX React Native v" + str + "...");
        if (TextUtils.isEmpty(str2)) {
            promise.reject(new IllegalStateException("Unable to initialize AppLovin SDK - no SDK key provided!"));
            return;
        }
        AppLovinSdkInitializationConfiguration.Builder builder = AppLovinSdkInitializationConfiguration.builder(str2, this.reactContext);
        builder.setPluginVersion("React-Native-" + str);
        builder.setMediationProvider(AppLovinMediationProvider.MAX);
        builder.setSegmentCollection(this.segmentCollectionBuilder.build());
        List<String> list = this.initializationAdUnitIdsToSet;
        if (list != null) {
            builder.setAdUnitIds(list);
            this.initializationAdUnitIdsToSet = null;
        }
        List<String> list2 = this.testDeviceAdvertisingIdsToSet;
        if (list2 != null) {
            builder.setTestDeviceAdvertisingIds(list2);
            this.testDeviceAdvertisingIdsToSet = null;
        }
        this.sdk.initialize(builder.build(), new AppLovinSdk.SdkInitializationListener() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda11
            @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
            public final void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                this.f$0.lambda$initialize$0(promise, appLovinSdkConfiguration);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.applovin.reactnative.AppLovinMAXModuleImpl$1] */
    public /* synthetic */ void lambda$initialize$0(Promise promise, AppLovinSdkConfiguration appLovinSdkConfiguration) {
        d("SDK initialized");
        this.sdkConfiguration = appLovinSdkConfiguration;
        this.isSdkInitialized = true;
        WindowManager windowManager = (WindowManager) this.reactContext.getSystemService("window");
        this.windowManager = windowManager;
        this.lastRotation = windowManager.getDefaultDisplay().getRotation();
        new OrientationEventListener(this.reactContext) { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int rotation = AppLovinMAXModuleImpl.this.windowManager.getDefaultDisplay().getRotation();
                if (rotation != AppLovinMAXModuleImpl.this.lastRotation) {
                    AppLovinMAXModuleImpl.this.lastRotation = rotation;
                    for (Map.Entry entry : AppLovinMAXModuleImpl.this.adViewAdFormats.entrySet()) {
                        AppLovinMAXModuleImpl.this.positionAdView((String) entry.getKey(), (MaxAdFormat) entry.getValue());
                    }
                }
            }
        }.enable();
        promise.resolve(getInitializationMessage());
    }

    private WritableMap getInitializationMessage() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        AppLovinSdkConfiguration appLovinSdkConfiguration = this.sdkConfiguration;
        if (appLovinSdkConfiguration != null) {
            writableMapCreateMap.putString("countryCode", appLovinSdkConfiguration.getCountryCode());
            writableMapCreateMap.putString("consentFlowUserGeography", getRawAppLovinConsentFlowUserGeography(this.sdkConfiguration.getConsentFlowUserGeography()));
            writableMapCreateMap.putBoolean("isTestModeEnabled", this.sdkConfiguration.isTestModeEnabled());
        }
        return writableMapCreateMap;
    }

    public void isTablet(Promise promise) {
        Context contextMaybeGetCurrentActivity = maybeGetCurrentActivity();
        if (contextMaybeGetCurrentActivity == null) {
            contextMaybeGetCurrentActivity = this.reactContext;
        }
        promise.resolve(Boolean.valueOf(AppLovinSdkUtils.isTablet(contextMaybeGetCurrentActivity)));
    }

    public void showMediationDebugger() {
        if (!this.isSdkInitialized) {
            logUninitializedAccessError("showMediationDebugger");
        } else {
            this.sdk.showMediationDebugger();
        }
    }

    public void setHasUserConsent(boolean z) {
        AppLovinPrivacySettings.setHasUserConsent(z, this.reactContext);
    }

    public void hasUserConsent(Promise promise) {
        promise.resolve(Boolean.valueOf(AppLovinPrivacySettings.hasUserConsent(this.reactContext)));
    }

    public void setDoNotSell(boolean z) {
        AppLovinPrivacySettings.setDoNotSell(z, this.reactContext);
    }

    public void isDoNotSell(Promise promise) {
        promise.resolve(Boolean.valueOf(AppLovinPrivacySettings.isDoNotSell(this.reactContext)));
    }

    public void setUserId(String str) {
        this.sdk.getSettings().setUserIdentifier(str);
    }

    public void setMuted(boolean z) {
        this.sdk.getSettings().setMuted(z);
    }

    public void isMuted(Promise promise) {
        promise.resolve(Boolean.valueOf(this.sdk.getSettings().isMuted()));
    }

    public void setVerboseLogging(boolean z) {
        this.sdk.getSettings().setVerboseLogging(z);
    }

    public void setCreativeDebuggerEnabled(boolean z) {
        this.sdk.getSettings().setCreativeDebuggerEnabled(z);
    }

    public void setTestDeviceAdvertisingIds(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        this.testDeviceAdvertisingIdsToSet = arrayList;
    }

    public void setExtraParameter(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            e("ERROR: Failed to set extra parameter for null or empty key: " + str);
        } else {
            this.sdk.getSettings().setExtraParameter(str, str2);
        }
    }

    public void setInitializationAdUnitIds(ReadableArray readableArray) {
        this.initializationAdUnitIdsToSet = new ArrayList(readableArray.size());
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            this.initializationAdUnitIdsToSet.add((String) it.next());
        }
    }

    public void setTermsAndPrivacyPolicyFlowEnabled(boolean z) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setEnabled(z);
    }

    public void setPrivacyPolicyUrl(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setPrivacyPolicyUri(Uri.parse(str));
    }

    public void setTermsOfServiceUrl(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setTermsOfServiceUri(Uri.parse(str));
    }

    public void setConsentFlowDebugUserGeography(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setDebugUserGeography(getAppLovinConsentFlowUserGeography(str));
    }

    public void showCmpForExistingUser(final Promise promise) {
        if (!this.isPluginInitialized) {
            logUninitializedAccessError("showCmpForExistingUser", promise);
            return;
        }
        Activity activityMaybeGetCurrentActivity = maybeGetCurrentActivity();
        if (activityMaybeGetCurrentActivity == null) {
            promise.reject(new IllegalStateException("ERROR: Failed to execute showCmpForExistingUser() - unable to get current Activity."));
        } else {
            this.sdk.getCmpService().showCmpForExistingUser(activityMaybeGetCurrentActivity, new AppLovinCmpService.OnCompletedListener() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda8
                @Override // com.applovin.sdk.AppLovinCmpService.OnCompletedListener
                public final void onCompleted(AppLovinCmpError appLovinCmpError) {
                    AppLovinMAXModuleImpl.lambda$showCmpForExistingUser$1(promise, appLovinCmpError);
                }
            });
        }
    }

    static /* synthetic */ void lambda$showCmpForExistingUser$1(Promise promise, AppLovinCmpError appLovinCmpError) {
        if (appLovinCmpError == null) {
            promise.resolve(null);
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("code", appLovinCmpError.getCode().getValue());
        writableMapCreateMap.putString("message", appLovinCmpError.getMessage());
        writableMapCreateMap.putInt("cmpCode", appLovinCmpError.getCmpCode());
        writableMapCreateMap.putString("cmpMessage", appLovinCmpError.getCmpMessage());
        promise.resolve(writableMapCreateMap);
    }

    public void hasSupportedCmp(Promise promise) {
        if (!this.isPluginInitialized) {
            logUninitializedAccessError("showCmpForExistingUser", promise);
        } else {
            promise.resolve(Boolean.valueOf(this.sdk.getCmpService().hasSupportedCmp()));
        }
    }

    public void addSegment(int i, ReadableArray readableArray, Promise promise) {
        if (this.isPluginInitialized) {
            promise.reject(new IllegalStateException("A segment must be added before calling 'AppLovinMAX.initialize(...);'"));
            return;
        }
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (Object obj : readableArray.toArrayList()) {
            if (!(obj instanceof Number)) {
                break;
            } else {
                arrayList.add(Integer.valueOf(((Number) obj).intValue()));
            }
        }
        if (readableArray.size() != arrayList.size()) {
            promise.reject(new IllegalStateException("Value for key " + i + " is not an array of integers."));
        } else {
            this.segmentCollectionBuilder.addSegment(new MaxSegment(i, arrayList));
            promise.resolve(null);
        }
    }

    public void getSegments(Promise promise) {
        if (!this.isSdkInitialized) {
            promise.reject(new IllegalStateException("Segments cannot be retrieved before calling 'AppLovinMAX.initialize(...).'"));
            return;
        }
        List<MaxSegment> segments = this.sdk.getSegmentCollection().getSegments();
        if (segments.isEmpty()) {
            promise.resolve(null);
            return;
        }
        Bundle bundle = new Bundle();
        for (MaxSegment maxSegment : segments) {
            bundle.putIntegerArrayList(String.valueOf(maxSegment.getKey()), (ArrayList) maxSegment.getValues());
        }
        promise.resolve(Arguments.fromBundle(bundle));
    }

    public void trackEvent(String str, ReadableMap readableMap) {
        HashMap map = new HashMap();
        if (readableMap != null) {
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            for (String str2 : hashMap.keySet()) {
                map.put(str2, String.valueOf(hashMap.get(str2)));
            }
        }
        this.sdk.getEventService().trackEvent(str, map);
    }

    public void createBanner(String str, String str2, boolean z) {
        if (this.sdk == null) {
            logUninitializedAccessError("createBanner");
        } else {
            createAdView(str, getDeviceSpecificBannerAdViewAdFormat(), str2, DEFAULT_AD_VIEW_OFFSET, z);
        }
    }

    public void createBannerWithOffsets(String str, String str2, float f, float f2, boolean z) {
        if (this.sdk == null) {
            logUninitializedAccessError("createBannerWithOffsets");
        } else {
            createAdView(str, getDeviceSpecificBannerAdViewAdFormat(), str2, getOffsetPixels(f, f2, this.reactContext), z);
        }
    }

    public void setBannerBackgroundColor(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerBackgroundColor");
        } else {
            setAdViewBackgroundColor(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerPlacement(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerPlacement");
        } else {
            setAdViewPlacement(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerCustomData(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerCustomData");
        } else {
            setAdViewCustomData(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerWidth(String str, int i) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerWidth");
        } else {
            setAdViewWidth(str, i, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void updateBannerPosition(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateBannerPosition");
        } else {
            updateAdViewPosition(str, str2, DEFAULT_AD_VIEW_OFFSET, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void updateBannerOffsets(String str, float f, float f2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateBannerOffsets");
        } else {
            updateAdViewPosition(str, this.adViewPositions.get(str), getOffsetPixels(f, f2, this.reactContext), getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void setBannerExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerExtraParameter");
        } else {
            setAdViewExtraParameters(str, getDeviceSpecificBannerAdViewAdFormat(), str2, str3);
        }
    }

    public void setBannerLocalExtraParameter(String str, ReadableMap readableMap) {
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        setAdViewLocalExtraParameters(str, getDeviceSpecificBannerAdViewAdFormat(), next.getKey(), next.getValue());
    }

    public void startBannerAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("startBannerAutoRefresh");
        } else {
            startAutoRefresh(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void stopBannerAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("stopBannerAutoRefresh");
        } else {
            stopAutoRefresh(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void showBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("showBanner");
        } else {
            showAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void hideBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("hideBanner");
        } else {
            hideAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void destroyBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("destroyBanner");
        } else {
            destroyAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void getAdaptiveBannerHeightForWidth(float f, Promise promise) {
        promise.resolve(Integer.valueOf(getDeviceSpecificBannerAdViewAdFormat().getAdaptiveSize((int) f, this.reactContext).getHeight()));
    }

    public void createMRec(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("createMRec");
        } else {
            createAdView(str, MaxAdFormat.MREC, str2, DEFAULT_AD_VIEW_OFFSET, false);
        }
    }

    public void setMRecPlacement(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setMRecPlacement");
        } else {
            setAdViewPlacement(str, MaxAdFormat.MREC, str2);
        }
    }

    public void setMRecCustomData(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setMRecCustomData");
        } else {
            setAdViewCustomData(str, MaxAdFormat.MREC, str2);
        }
    }

    public void updateMRecPosition(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateMRecPosition");
        } else {
            updateAdViewPosition(str, str2, DEFAULT_AD_VIEW_OFFSET, MaxAdFormat.MREC);
        }
    }

    public void setMRecExtraParameter(String str, String str2, String str3) {
        setAdViewExtraParameters(str, MaxAdFormat.MREC, str2, str3);
    }

    public void setMRecLocalExtraParameter(String str, ReadableMap readableMap) {
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        setAdViewLocalExtraParameters(str, MaxAdFormat.MREC, next.getKey(), next.getValue());
    }

    public void startMRecAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("startMRecAutoRefresh");
        } else {
            startAutoRefresh(str, MaxAdFormat.MREC);
        }
    }

    public void stopMRecAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("stopMRecAutoRefresh");
        } else {
            stopAutoRefresh(str, MaxAdFormat.MREC);
        }
    }

    public void showMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("showMRec");
        } else {
            showAdView(str, MaxAdFormat.MREC);
        }
    }

    public void hideMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("hideMRec");
        } else {
            hideAdView(str, MaxAdFormat.MREC);
        }
    }

    public void destroyMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("destroyMRec");
        } else {
            destroyAdView(str, MaxAdFormat.MREC);
        }
    }

    public void loadInterstitial(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("loadInterstitial");
            return;
        }
        MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "loadInterstitial");
        if (maxInterstitialAdRetrieveInterstitial == null) {
            sendReactNativeEventForAdLoadFailed(AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT, str, null);
        } else {
            maxInterstitialAdRetrieveInterstitial.loadAd();
        }
    }

    public void isInterstitialReady(String str, Promise promise) {
        if (this.sdk == null) {
            logUninitializedAccessError("isInterstitialReady");
            promise.resolve(false);
            return;
        }
        MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "isInterstitialReady");
        if (maxInterstitialAdRetrieveInterstitial == null) {
            promise.resolve(false);
        } else {
            promise.resolve(Boolean.valueOf(maxInterstitialAdRetrieveInterstitial.isReady()));
        }
    }

    public void showInterstitial(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("showInterstitial");
            return;
        }
        MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "showInterstitial");
        if (maxInterstitialAdRetrieveInterstitial == null) {
            sendReactNativeEvent(AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT, getAdUnitInfo(str));
        } else {
            maxInterstitialAdRetrieveInterstitial.showAd(str2, str3);
        }
    }

    public void setInterstitialExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setInterstitialExtraParameter");
            return;
        }
        MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "setInterstitialExtraParameter");
        if (maxInterstitialAdRetrieveInterstitial == null) {
            return;
        }
        maxInterstitialAdRetrieveInterstitial.setExtraParameter(str2, str3);
    }

    public void setInterstitialLocalExtraParameter(String str, ReadableMap readableMap) {
        if (this.sdk == null) {
            logUninitializedAccessError("setInterstitialLocalExtraParameter");
            return;
        }
        MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "setInterstitialLocalExtraParameter");
        if (maxInterstitialAdRetrieveInterstitial == null) {
            return;
        }
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        maxInterstitialAdRetrieveInterstitial.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void loadRewardedAd(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("loadRewardedAd");
            return;
        }
        MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "loadRewardedAd");
        if (maxRewardedAdRetrieveRewardedAd == null) {
            sendReactNativeEventForAdLoadFailed(AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT, str, null);
        } else {
            maxRewardedAdRetrieveRewardedAd.loadAd();
        }
    }

    public void isRewardedAdReady(String str, Promise promise) {
        if (this.sdk == null) {
            logUninitializedAccessError("isRewardedAdReady");
            promise.resolve(false);
            return;
        }
        MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "isRewardedAdReady");
        if (maxRewardedAdRetrieveRewardedAd == null) {
            promise.resolve(false);
        } else {
            promise.resolve(Boolean.valueOf(maxRewardedAdRetrieveRewardedAd.isReady()));
        }
    }

    public void showRewardedAd(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("showRewardedAd");
            return;
        }
        MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "showRewardedAd");
        if (maxRewardedAdRetrieveRewardedAd == null) {
            sendReactNativeEvent(AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT, getAdUnitInfo(str));
        } else {
            maxRewardedAdRetrieveRewardedAd.showAd(str2, str3);
        }
    }

    public void setRewardedAdExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setRewardedAdExtraParameter");
            return;
        }
        MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "setRewardedAdExtraParameter");
        if (maxRewardedAdRetrieveRewardedAd == null) {
            return;
        }
        maxRewardedAdRetrieveRewardedAd.setExtraParameter(str2, str3);
    }

    public void setRewardedAdLocalExtraParameter(String str, ReadableMap readableMap) {
        if (this.sdk == null) {
            logUninitializedAccessError("setRewardedAdLocalExtraParameter");
            return;
        }
        MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "setRewardedAdLocalExtraParameter");
        if (maxRewardedAdRetrieveRewardedAd == null) {
            return;
        }
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        maxRewardedAdRetrieveRewardedAd.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void loadAppOpenAd(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("loadAppOpenAd");
        } else {
            retrieveAppOpenAd(str).loadAd();
        }
    }

    public void isAppOpenAdReady(String str, Promise promise) {
        if (this.sdk == null) {
            logUninitializedAccessError("isAppOpenAdReady");
            promise.resolve(false);
        } else {
            promise.resolve(Boolean.valueOf(retrieveAppOpenAd(str).isReady()));
        }
    }

    public void showAppOpenAd(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("showAppOpenAd");
        } else {
            retrieveAppOpenAd(str).showAd(str2, str3);
        }
    }

    public void setAppOpenAdExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setAppOpenAdExtraParameter");
        } else {
            retrieveAppOpenAd(str).setExtraParameter(str2, str3);
        }
    }

    public void setAppOpenAdLocalExtraParameter(String str, ReadableMap readableMap) {
        MaxAppOpenAd maxAppOpenAdRetrieveAppOpenAd = retrieveAppOpenAd(str);
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        maxAppOpenAdRetrieveAppOpenAd.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void preloadNativeUIComponentAdView(final String str, String str2, final boolean z, final String str3, final String str4, ReadableMap readableMap, ReadableMap readableMap2, final Promise promise) {
        MaxAdFormat deviceSpecificBannerAdViewAdFormat;
        if ("BANNER".equalsIgnoreCase(str2)) {
            deviceSpecificBannerAdViewAdFormat = getDeviceSpecificBannerAdViewAdFormat();
        } else if ("MREC".equalsIgnoreCase(str2)) {
            deviceSpecificBannerAdViewAdFormat = MaxAdFormat.MREC;
        } else {
            promise.reject(new IllegalStateException("invalid ad format: " + str2));
            return;
        }
        final MaxAdFormat maxAdFormat = deviceSpecificBannerAdViewAdFormat;
        final HashMap<String, Object> hashMap = readableMap != null ? readableMap.toHashMap() : null;
        final HashMap<String, Object> hashMap2 = readableMap2 != null ? readableMap2.toHashMap() : null;
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$preloadNativeUIComponentAdView$2(str, maxAdFormat, z, str3, str4, hashMap, hashMap2, promise);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadNativeUIComponentAdView$2(String str, MaxAdFormat maxAdFormat, boolean z, String str2, String str3, Map map, Map map2, Promise promise) {
        AppLovinMAXAdView.preloadNativeUIComponentAdView(str, maxAdFormat, z, str2, str3, map, map2, promise, this.reactContext);
    }

    public void destroyNativeUIComponentAdView(final int i, final Promise promise) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AppLovinMAXAdView.destroyNativeUIComponentAdView(i, promise);
            }
        });
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (format.isAdViewAd()) {
            str = MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_LOADED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_LOADED_EVENT;
            if (AppLovinSdkUtils.isValidString(this.adViewPositions.get(maxAd.getAdUnitId()))) {
                positionAdView(maxAd);
            }
            MaxAdView maxAdViewRetrieveAdView = retrieveAdView(maxAd.getAdUnitId(), format);
            if (maxAdViewRetrieveAdView != null && maxAdViewRetrieveAdView.getVisibility() != 0) {
                maxAdViewRetrieveAdView.stopAutoRefresh();
            }
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_LOADED_EVENT;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_LOADED_EVENT;
        } else if (MaxAdFormat.APP_OPEN == format) {
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_LOADED_EVENT;
        } else {
            logInvalidAdFormat(format);
            return;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            logStackTrace(new IllegalArgumentException("adUnitId cannot be null"));
            return;
        }
        if (this.adViews.containsKey(str)) {
            str2 = MaxAdFormat.MREC == this.adViewAdFormats.get(str) ? AppLovinMAXAdEvents.ON_MREC_AD_LOAD_FAILED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_LOAD_FAILED_EVENT;
        } else if (this.interstitials.containsKey(str)) {
            str2 = AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT;
        } else if (this.rewardedAds.containsKey(str)) {
            str2 = AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT;
        } else if (this.appOpenAds.containsKey(str)) {
            str2 = AppLovinMAXAdEvents.ON_APPOPEN_AD_LOAD_FAILED_EVENT;
        } else {
            logStackTrace(new IllegalStateException("invalid adUnitId: " + str));
            return;
        }
        sendReactNativeEventForAdLoadFailed(str2, str, maxError);
    }

    private void sendReactNativeEventForAdLoadFailed(String str, String str2, MaxError maxError) {
        sendReactNativeEvent(str, getAdLoadFailedInfo(str2, maxError));
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (MaxAdFormat.BANNER == format || MaxAdFormat.LEADER == format) {
            str = AppLovinMAXAdEvents.ON_BANNER_AD_CLICKED_EVENT;
        } else if (MaxAdFormat.MREC == format) {
            str = AppLovinMAXAdEvents.ON_MREC_AD_CLICKED_EVENT;
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_CLICKED_EVENT;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_CLICKED_EVENT;
        } else if (MaxAdFormat.APP_OPEN == format) {
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_CLICKED_EVENT;
        } else {
            logInvalidAdFormat(format);
            return;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (format == MaxAdFormat.INTERSTITIAL || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            if (MaxAdFormat.INTERSTITIAL == format) {
                str = AppLovinMAXAdEvents.ON_INTERSTITIAL_DISPLAYED_EVENT;
            } else if (MaxAdFormat.REWARDED == format) {
                str = AppLovinMAXAdEvents.ON_REWARDED_AD_DISPLAYED_EVENT;
            } else {
                str = AppLovinMAXAdEvents.ON_APPOPEN_AD_DISPLAYED_EVENT;
            }
            sendReactNativeEvent(str, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (format == MaxAdFormat.INTERSTITIAL || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            if (MaxAdFormat.INTERSTITIAL == format) {
                str = AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT;
            } else if (MaxAdFormat.REWARDED == format) {
                str = AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT;
            } else {
                str = AppLovinMAXAdEvents.ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT;
            }
            sendReactNativeEvent(str, getAdDisplayFailedInfo(maxAd, maxError));
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (format == MaxAdFormat.INTERSTITIAL || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            if (MaxAdFormat.INTERSTITIAL == format) {
                str = AppLovinMAXAdEvents.ON_INTERSTITIAL_HIDDEN_EVENT;
            } else if (MaxAdFormat.REWARDED == format) {
                str = AppLovinMAXAdEvents.ON_REWARDED_AD_HIDDEN_EVENT;
            } else {
                str = AppLovinMAXAdEvents.ON_APPOPEN_AD_HIDDEN_EVENT;
            }
            sendReactNativeEvent(str, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        if (!format.isAdViewAd()) {
            logInvalidAdFormat(format);
        } else {
            sendReactNativeEvent(MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_EXPANDED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_EXPANDED_EVENT, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        if (!format.isAdViewAd()) {
            logInvalidAdFormat(format);
        } else {
            sendReactNativeEvent(MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_COLLAPSED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_COLLAPSED_EVENT, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (MaxAdFormat.BANNER == format || MaxAdFormat.LEADER == format) {
            str = AppLovinMAXAdEvents.ON_BANNER_AD_REVENUE_PAID;
        } else if (MaxAdFormat.MREC == format) {
            str = AppLovinMAXAdEvents.ON_MREC_AD_REVENUE_PAID;
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_REVENUE_PAID;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_REVENUE_PAID;
        } else if (MaxAdFormat.APP_OPEN == format) {
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_REVENUE_PAID;
        } else {
            logInvalidAdFormat(format);
            return;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        MaxAdFormat format = maxAd.getFormat();
        if (format != MaxAdFormat.REWARDED) {
            logInvalidAdFormat(format);
            return;
        }
        String label = maxReward.getLabel();
        int amount = maxReward.getAmount();
        WritableMap adInfo = getAdInfo(maxAd);
        adInfo.putString("rewardLabel", label);
        adInfo.putInt("rewardAmount", amount);
        sendReactNativeEvent(AppLovinMAXAdEvents.ON_REWARDED_AD_RECEIVED_REWARD_EVENT, adInfo);
    }

    private void createAdView(final String str, final MaxAdFormat maxAdFormat, final String str2, final Point point, final boolean z) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$createAdView$4(maxAdFormat, str, str2, point, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createAdView$4(MaxAdFormat maxAdFormat, String str, String str2, Point point, boolean z) {
        d("Creating " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\", position: \"" + str2 + "\", and offset: " + point);
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat, str2, point, z);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        maxAdViewRetrieveAdView.setVisibility(8);
        if (maxAdViewRetrieveAdView.getParent() == null) {
            maybeAttachToCurrentActivity(maxAdViewRetrieveAdView);
            this.adViewAdFormats.put(str, maxAdFormat);
            positionAdView(str, maxAdFormat);
        }
        maxAdViewRetrieveAdView.loadAd();
        if (this.adUnitIdsToShowAfterCreate.contains(str)) {
            showAdView(str, maxAdFormat);
            this.adUnitIdsToShowAfterCreate.remove(str);
        }
    }

    private void setAdViewPlacement(final String str, final MaxAdFormat maxAdFormat, final String str2) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewPlacement$5(str2, maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewPlacement$5(String str, MaxAdFormat maxAdFormat, String str2) {
        d("Setting placement \"" + str + "\" for " + maxAdFormat.getLabel() + " with ad unit id \"" + str2 + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str2, maxAdFormat, "", DEFAULT_AD_VIEW_OFFSET, true);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.setPlacement(str);
        }
    }

    private void setAdViewCustomData(final String str, final MaxAdFormat maxAdFormat, final String str2) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewCustomData$6(str2, maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewCustomData$6(String str, MaxAdFormat maxAdFormat, String str2) {
        d("Setting custom data \"" + str + "\" for " + maxAdFormat.getLabel() + " with ad unit id \"" + str2 + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str2, maxAdFormat, "", DEFAULT_AD_VIEW_OFFSET, true);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.setCustomData(str);
        }
    }

    private void setAdViewWidth(final String str, final int i, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewWidth$7(i, maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewWidth$7(int i, MaxAdFormat maxAdFormat, String str) {
        d("Setting width " + i + " for \"" + maxAdFormat + "\" with ad unit identifier \"" + str + "\"");
        int width = maxAdFormat.getSize().getWidth();
        if (i < width) {
            e("The provided width: " + i + "dp is smaller than the minimum required width: " + width + "dp for ad format: " + maxAdFormat + ". Please set the width higher than the minimum required.");
        }
        this.adViewWidths.put(str, Integer.valueOf(i));
        positionAdView(str, maxAdFormat);
    }

    private void updateAdViewPosition(final String str, final String str2, final Point point, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateAdViewPosition$8(maxAdFormat, str2, str, point);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAdViewPosition$8(MaxAdFormat maxAdFormat, String str, String str2, Point point) {
        d("Updating " + maxAdFormat.getLabel() + " position to \"" + str + "\" for ad unit id \"" + str2 + "\"");
        if (retrieveAdView(str2, maxAdFormat) == null) {
            e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        this.adViewPositions.put(str2, str);
        this.adViewOffsets.put(str2, point);
        positionAdView(str2, maxAdFormat);
    }

    private void showAdView(final String str, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$showAdView$9(maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAdView$9(MaxAdFormat maxAdFormat, String str) {
        d("Showing " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist for ad unit id " + str);
            this.adUnitIdsToShowAfterCreate.add(str);
        } else {
            maybeAttachToCurrentActivity(maxAdViewRetrieveAdView);
            maxAdViewRetrieveAdView.setVisibility(0);
            maxAdViewRetrieveAdView.startAutoRefresh();
        }
    }

    private void hideAdView(final String str, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$hideAdView$10(maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideAdView$10(MaxAdFormat maxAdFormat, String str) {
        d("Hiding " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        this.adUnitIdsToShowAfterCreate.remove(str);
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.setVisibility(8);
            maxAdViewRetrieveAdView.stopAutoRefresh();
        }
    }

    private void destroyAdView(final String str, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$destroyAdView$11(maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$destroyAdView$11(MaxAdFormat maxAdFormat, String str) {
        d("Destroying " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        ViewParent parent = maxAdViewRetrieveAdView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(maxAdViewRetrieveAdView);
        }
        maxAdViewRetrieveAdView.setListener(null);
        maxAdViewRetrieveAdView.setRevenueListener(null);
        maxAdViewRetrieveAdView.destroy();
        this.adViews.remove(str);
        this.adViewAdFormats.remove(str);
        this.adViewPositions.remove(str);
        this.adViewOffsets.remove(str);
        this.adViewWidths.remove(str);
    }

    private void setAdViewBackgroundColor(final String str, final MaxAdFormat maxAdFormat, final String str2) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewBackgroundColor$12(maxAdFormat, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewBackgroundColor$12(MaxAdFormat maxAdFormat, String str, String str2) {
        d("Setting " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\" to color: " + str2);
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.setBackgroundColor(Color.parseColor(str2));
        }
    }

    private void setAdViewExtraParameters(final String str, final MaxAdFormat maxAdFormat, final String str2, final String str3) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewExtraParameters$13(maxAdFormat, str2, str3, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewExtraParameters$13(MaxAdFormat maxAdFormat, String str, String str2, String str3) {
        MaxAdFormat deviceSpecificBannerAdViewAdFormat;
        d("Setting " + maxAdFormat.getLabel() + " extra with key: \"" + str + "\" value: " + str2);
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str3, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        maxAdViewRetrieveAdView.setExtraParameter(str, str2);
        if ("force_banner".equalsIgnoreCase(str) && MaxAdFormat.MREC != maxAdFormat) {
            if (Boolean.parseBoolean(str2)) {
                deviceSpecificBannerAdViewAdFormat = MaxAdFormat.BANNER;
            } else {
                deviceSpecificBannerAdViewAdFormat = getDeviceSpecificBannerAdViewAdFormat();
            }
            this.adViewAdFormats.put(str3, deviceSpecificBannerAdViewAdFormat);
            positionAdView(str3, deviceSpecificBannerAdViewAdFormat);
            return;
        }
        if ("adaptive_banner".equalsIgnoreCase(str)) {
            e("Setting adaptive banners via extra parameters is deprecated and will be removed in a future plugin version. Please use the BannerAd.createAd(adUnitId: string, position: AdViewPosition, xOffset: number, yOffset: number, isAdaptive: boolean) API to properly configure adaptive banners.");
            if (Boolean.parseBoolean(str2)) {
                this.disabledAdaptiveBannerAdUnitIds.remove(str3);
            } else {
                this.disabledAdaptiveBannerAdUnitIds.add(str3);
            }
            positionAdView(str3, maxAdFormat);
        }
    }

    private void setAdViewLocalExtraParameters(final String str, final MaxAdFormat maxAdFormat, final String str2, final Object obj) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setAdViewLocalExtraParameters$14(maxAdFormat, str2, obj, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewLocalExtraParameters$14(MaxAdFormat maxAdFormat, String str, Object obj, String str2) {
        d("Setting " + maxAdFormat.getLabel() + " local extra with key: \"" + str + "\" value: " + obj);
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str2, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.setLocalExtraParameter(str, obj);
        }
    }

    private void startAutoRefresh(final String str, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$startAutoRefresh$15(maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAutoRefresh$15(MaxAdFormat maxAdFormat, String str) {
        d("Starting auto refresh " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.startAutoRefresh();
        }
    }

    private void stopAutoRefresh(final String str, final MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$stopAutoRefresh$16(maxAdFormat, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopAutoRefresh$16(MaxAdFormat maxAdFormat, String str) {
        d("Stopping auto refresh " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
        } else {
            maxAdViewRetrieveAdView.stopAutoRefresh();
        }
    }

    private void maybeAttachToCurrentActivity(MaxAdView maxAdView) {
        Activity activityMaybeGetCurrentActivity;
        if (maxAdView.getParent() != null || (activityMaybeGetCurrentActivity = maybeGetCurrentActivity()) == null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.reactContext);
        relativeLayout.addView(maxAdView);
        activityMaybeGetCurrentActivity.addContentView(relativeLayout, new LinearLayout.LayoutParams(-1, -1));
    }

    private MaxInterstitialAd retrieveInterstitial(String str, String str2) {
        Activity activityMaybeGetCurrentActivity = maybeGetCurrentActivity();
        if (activityMaybeGetCurrentActivity == null) {
            e("Unable to get current Activity, returning null interstitial for " + str2 + "()");
            return null;
        }
        MaxInterstitialAd maxInterstitialAd = this.interstitials.get(str);
        if (maxInterstitialAd != null) {
            return maxInterstitialAd;
        }
        MaxInterstitialAd maxInterstitialAd2 = new MaxInterstitialAd(str, this.sdk, activityMaybeGetCurrentActivity);
        maxInterstitialAd2.setListener(this);
        maxInterstitialAd2.setRevenueListener(this);
        this.interstitials.put(str, maxInterstitialAd2);
        return maxInterstitialAd2;
    }

    private MaxRewardedAd retrieveRewardedAd(String str, String str2) {
        Activity activityMaybeGetCurrentActivity = maybeGetCurrentActivity();
        if (activityMaybeGetCurrentActivity == null) {
            e("Unable to get current Activity, returning null rewarded ad for " + str2 + "()");
            return null;
        }
        MaxRewardedAd maxRewardedAd = this.rewardedAds.get(str);
        if (maxRewardedAd != null) {
            return maxRewardedAd;
        }
        MaxRewardedAd maxRewardedAd2 = MaxRewardedAd.getInstance(str, this.sdk, activityMaybeGetCurrentActivity);
        maxRewardedAd2.setListener(this);
        maxRewardedAd2.setRevenueListener(this);
        this.rewardedAds.put(str, maxRewardedAd2);
        return maxRewardedAd2;
    }

    private MaxAppOpenAd retrieveAppOpenAd(String str) {
        MaxAppOpenAd maxAppOpenAd = this.appOpenAds.get(str);
        if (maxAppOpenAd != null) {
            return maxAppOpenAd;
        }
        MaxAppOpenAd maxAppOpenAd2 = new MaxAppOpenAd(str, this.sdk);
        maxAppOpenAd2.setListener(this);
        maxAppOpenAd2.setRevenueListener(this);
        this.appOpenAds.put(str, maxAppOpenAd2);
        return maxAppOpenAd2;
    }

    private MaxAdView retrieveAdView(String str, MaxAdFormat maxAdFormat) {
        return retrieveAdView(str, maxAdFormat, null, DEFAULT_AD_VIEW_OFFSET, true);
    }

    private MaxAdView retrieveAdView(String str, MaxAdFormat maxAdFormat, String str2, Point point, boolean z) {
        MaxAdView maxAdView = this.adViews.get(str);
        if (maxAdView != null || str2 == null || point == null) {
            return maxAdView;
        }
        MaxAdViewConfiguration.Builder builder = MaxAdViewConfiguration.builder();
        if (maxAdFormat.isBannerOrLeaderAd()) {
            if (z) {
                builder.setAdaptiveType(MaxAdViewConfiguration.AdaptiveType.ANCHORED);
            } else {
                builder.setAdaptiveType(MaxAdViewConfiguration.AdaptiveType.NONE);
                this.disabledAdaptiveBannerAdUnitIds.add(str);
            }
        }
        MaxAdView maxAdView2 = new MaxAdView(str, maxAdFormat, builder.build());
        maxAdView2.setListener(this);
        maxAdView2.setRevenueListener(this);
        maxAdView2.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        this.adViews.put(str, maxAdView2);
        this.adViewPositions.put(str, str2);
        this.adViewOffsets.put(str, point);
        return maxAdView2;
    }

    private void positionAdView(MaxAd maxAd) {
        positionAdView(maxAd.getAdUnitId(), maxAd.getFormat());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void positionAdView(String str, MaxAdFormat maxAdFormat) {
        int iPxToDp;
        int height;
        int i;
        MaxAdView maxAdViewRetrieveAdView = retrieveAdView(str, maxAdFormat);
        if (maxAdViewRetrieveAdView == null) {
            e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) maxAdViewRetrieveAdView.getParent();
        if (relativeLayout == null) {
            e(maxAdFormat.getLabel() + "'s parent does not exist");
            return;
        }
        Rect rect = new Rect();
        relativeLayout.getWindowVisibleDisplayFrame(rect);
        String str2 = this.adViewPositions.get(str);
        Point point = this.adViewOffsets.get(str);
        boolean zContains = this.disabledAdaptiveBannerAdUnitIds.contains(str);
        boolean zContainsKey = this.adViewWidths.containsKey(str);
        if (zContainsKey) {
            iPxToDp = this.adViewWidths.get(str).intValue();
        } else if (TOP_CENTER.equalsIgnoreCase(str2) || BOTTOM_CENTER.equalsIgnoreCase(str2)) {
            iPxToDp = AppLovinSdkUtils.pxToDp(this.reactContext, rect.width());
        } else {
            iPxToDp = maxAdFormat.getSize().getWidth();
        }
        if ((maxAdFormat == MaxAdFormat.BANNER || maxAdFormat == MaxAdFormat.LEADER) && !zContains) {
            height = maxAdFormat.getAdaptiveSize(iPxToDp, this.reactContext).getHeight();
        } else {
            height = maxAdFormat.getSize().getHeight();
        }
        int iDpToPx = AppLovinSdkUtils.dpToPx(this.reactContext, iPxToDp);
        int iDpToPx2 = AppLovinSdkUtils.dpToPx(this.reactContext, height);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) maxAdViewRetrieveAdView.getLayoutParams();
        layoutParams.height = iDpToPx2;
        maxAdViewRetrieveAdView.setLayoutParams(layoutParams);
        maxAdViewRetrieveAdView.setRotation(0.0f);
        maxAdViewRetrieveAdView.setTranslationX(0.0f);
        int i2 = 0;
        layoutParams.setMargins(0, 0, 0, 0);
        if (CENTERED.equalsIgnoreCase(str2)) {
            if (MaxAdFormat.MREC == maxAdFormat || zContainsKey) {
                layoutParams.width = iDpToPx;
            } else {
                layoutParams.width = -1;
            }
            i = 17;
        } else {
            if (str2.contains("top")) {
                i2 = 48;
            } else if (str2.contains(ViewProps.BOTTOM)) {
                i2 = 80;
            }
            if (str2.contains("center")) {
                i2 |= 1;
                if (MaxAdFormat.MREC == maxAdFormat || zContainsKey) {
                    layoutParams.width = iDpToPx;
                } else {
                    layoutParams.width = -1;
                }
            } else {
                layoutParams.width = iDpToPx;
                if (str2.contains("left")) {
                    i = i2 | 3;
                } else if (str2.contains("right")) {
                    i = i2 | 5;
                }
            }
            i = i2;
        }
        relativeLayout.setGravity(i);
        relativeLayout.setPadding(point.x, point.y, point.x, point.y);
    }

    private void logInvalidAdFormat(MaxAdFormat maxAdFormat) {
        logStackTrace(new IllegalStateException("invalid ad format: " + maxAdFormat));
    }

    private void logStackTrace(Exception exc) {
        e(Log.getStackTraceString(exc));
    }

    public static void logUninitializedAccessError(String str) {
        logUninitializedAccessError(str, null);
    }

    public static void logUninitializedAccessError(String str, Promise promise) {
        String str2 = "ERROR: Failed to execute " + str + "() - please ensure the AppLovin MAX React Native module has been initialized by calling 'AppLovinMAX.initialize(...);'!";
        if (promise == null) {
            e(str2);
        } else {
            promise.reject(new IllegalStateException(str2));
        }
    }

    public static void d(String str) {
        Log.d(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    public static void w(String str) {
        Log.w(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    public static void e(String str) {
        Log.e(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    private MaxAdFormat getDeviceSpecificBannerAdViewAdFormat() {
        return getDeviceSpecificBannerAdViewAdFormat(this.reactContext);
    }

    public static MaxAdFormat getDeviceSpecificBannerAdViewAdFormat(Context context) {
        return AppLovinSdkUtils.isTablet(context) ? MaxAdFormat.LEADER : MaxAdFormat.BANNER;
    }

    private static Point getOffsetPixels(float f, float f2, Context context) {
        return new Point(AppLovinSdkUtils.dpToPx(context, (int) f), AppLovinSdkUtils.dpToPx(context, (int) f2));
    }

    private static AppLovinSdkConfiguration.ConsentFlowUserGeography getAppLovinConsentFlowUserGeography(String str) {
        if ("G".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        }
        if (USER_GEOGRAPHY_OTHER.equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
        }
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    private static String getRawAppLovinConsentFlowUserGeography(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        if (AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR == consentFlowUserGeography) {
            return "G";
        }
        if (AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER == consentFlowUserGeography) {
            return USER_GEOGRAPHY_OTHER;
        }
        return USER_GEOGRAPHY_UNKNOWN;
    }

    public WritableMap getAdInfo(MaxAd maxAd) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, maxAd.getAdUnitId());
        writableMapCreateMap.putString("adFormat", maxAd.getFormat().getLabel());
        writableMapCreateMap.putString("networkName", maxAd.getNetworkName());
        writableMapCreateMap.putString("networkPlacement", maxAd.getNetworkPlacement());
        writableMapCreateMap.putString(UnifiedMediationParams.KEY_CREATIVE_ID, AppLovinSdkUtils.isValidString(maxAd.getCreativeId()) ? maxAd.getCreativeId() : "");
        writableMapCreateMap.putString(AdRevenueScheme.PLACEMENT, AppLovinSdkUtils.isValidString(maxAd.getPlacement()) ? maxAd.getPlacement() : "");
        writableMapCreateMap.putDouble("revenue", maxAd.getRevenue());
        writableMapCreateMap.putString("revenuePrecision", maxAd.getRevenuePrecision());
        writableMapCreateMap.putMap("waterfall", createAdWaterfallInfo(maxAd.getWaterfall()));
        writableMapCreateMap.putDouble("latencyMillis", maxAd.getRequestLatencyMillis());
        writableMapCreateMap.putString("dspName", AppLovinSdkUtils.isValidString(maxAd.getDspName()) ? maxAd.getDspName() : "");
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("width", maxAd.getSize().getWidth());
        writableMapCreateMap2.putInt("height", maxAd.getSize().getHeight());
        writableMapCreateMap.putMap(ContentDisposition.Parameters.Size, writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public WritableMap getAdLoadFailedInfo(String str, MaxError maxError) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, str);
        if (maxError != null) {
            writableMapCreateMap.putInt("code", maxError.getCode());
            writableMapCreateMap.putString("message", maxError.getMessage());
            writableMapCreateMap.putInt("mediatedNetworkErrorCode", maxError.getMediatedNetworkErrorCode());
            writableMapCreateMap.putString("mediatedNetworkErrorMessage", maxError.getMediatedNetworkErrorMessage());
            writableMapCreateMap.putString("adLoadFailureInfo", maxError.getAdLoadFailureInfo());
            writableMapCreateMap.putMap("waterfall", createAdWaterfallInfo(maxError.getWaterfall()));
            return writableMapCreateMap;
        }
        writableMapCreateMap.putInt("code", -1);
        return writableMapCreateMap;
    }

    public WritableMap getAdDisplayFailedInfo(MaxAd maxAd, MaxError maxError) {
        WritableMap adInfo = getAdInfo(maxAd);
        adInfo.putInt("code", maxError.getCode());
        adInfo.putString("message", maxError.getMessage());
        adInfo.putInt("mediatedNetworkErrorCode", maxError.getMediatedNetworkErrorCode());
        adInfo.putString("mediatedNetworkErrorMessage", maxError.getMediatedNetworkErrorMessage());
        return adInfo;
    }

    private WritableMap getAdUnitInfo(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, str);
        return writableMapCreateMap;
    }

    private WritableMap createAdWaterfallInfo(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (maxAdWaterfallInfo == null) {
            return writableMapCreateMap;
        }
        writableMapCreateMap.putString("name", maxAdWaterfallInfo.getName());
        writableMapCreateMap.putString("testName", maxAdWaterfallInfo.getTestName());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<MaxNetworkResponseInfo> it = maxAdWaterfallInfo.getNetworkResponses().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(createNetworkResponseInfo(it.next()));
        }
        writableMapCreateMap.putArray("networkResponses", writableArrayCreateArray);
        writableMapCreateMap.putDouble("latencyMillis", maxAdWaterfallInfo.getLatencyMillis());
        return writableMapCreateMap;
    }

    private WritableMap createNetworkResponseInfo(MaxNetworkResponseInfo maxNetworkResponseInfo) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("adLoadState", maxNetworkResponseInfo.getAdLoadState().ordinal());
        MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
        if (mediatedNetwork != null) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("name", mediatedNetwork.getName());
            writableMapCreateMap2.putString("adapterClassName", mediatedNetwork.getAdapterClassName());
            writableMapCreateMap2.putString("adapterVersion", mediatedNetwork.getAdapterVersion());
            writableMapCreateMap2.putString(b.I, mediatedNetwork.getSdkVersion());
            writableMapCreateMap.putMap("mediatedNetwork", writableMapCreateMap2);
        }
        Bundle credentials = maxNetworkResponseInfo.getCredentials();
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        for (String str : credentials.keySet()) {
            Object obj = credentials.get(str);
            if (obj instanceof String) {
                writableMapCreateMap3.putString(str, (String) obj);
            }
        }
        writableMapCreateMap.putMap("credentials", writableMapCreateMap3);
        MaxError error = maxNetworkResponseInfo.getError();
        if (error != null) {
            WritableMap writableMapCreateMap4 = Arguments.createMap();
            writableMapCreateMap4.putString("message", error.getMessage());
            writableMapCreateMap4.putString("adLoadFailureInfo", error.getAdLoadFailureInfo());
            writableMapCreateMap4.putInt("code", error.getCode());
            writableMapCreateMap.putMap("error", writableMapCreateMap4);
        }
        writableMapCreateMap.putDouble("latencyMillis", maxNetworkResponseInfo.getLatencyMillis());
        return writableMapCreateMap;
    }

    public void setAmazonBannerResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.BANNER);
    }

    public void setAmazonMRecResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.MREC);
    }

    public void setAmazonInterstitialResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.INTERSTITIAL);
    }

    public void setAmazonRewardedResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.REWARDED);
    }

    private void setAmazonResult(Object obj, String str, MaxAdFormat maxAdFormat) {
        if (this.sdk == null) {
            logUninitializedAccessError("Failed to set Amazon result - SDK not initialized: " + str);
            return;
        }
        if (obj == null) {
            e("Failed to set Amazon result - null value");
            return;
        }
        String localExtraParameterKeyForAmazonResult = getLocalExtraParameterKeyForAmazonResult(obj);
        if (maxAdFormat == MaxAdFormat.INTERSTITIAL) {
            MaxInterstitialAd maxInterstitialAdRetrieveInterstitial = retrieveInterstitial(str, "setAmazonResult");
            if (maxInterstitialAdRetrieveInterstitial == null) {
                e("Failed to set Amazon result - unable to find interstitial");
                return;
            } else {
                maxInterstitialAdRetrieveInterstitial.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
                return;
            }
        }
        if (maxAdFormat == MaxAdFormat.REWARDED) {
            MaxRewardedAd maxRewardedAdRetrieveRewardedAd = retrieveRewardedAd(str, "setAmazonResult");
            if (maxRewardedAdRetrieveRewardedAd == null) {
                e("Failed to set Amazon result - unable to find rewarded ad");
                return;
            } else {
                maxRewardedAdRetrieveRewardedAd.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
                return;
            }
        }
        MaxAdView appLovinMAXAdView = AppLovinMAXAdView.getInstance(str);
        if (appLovinMAXAdView == null) {
            appLovinMAXAdView = retrieveAdView(str, maxAdFormat);
        }
        if (appLovinMAXAdView != null) {
            appLovinMAXAdView.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
        } else {
            e("Failed to set Amazon result - unable to find " + maxAdFormat);
        }
    }

    private String getLocalExtraParameterKeyForAmazonResult(Object obj) {
        return "DTBAdResponse".equalsIgnoreCase(obj.getClass().getSimpleName()) ? "amazon_ad_response" : "amazon_ad_error";
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        for (MaxAdView maxAdView : new ArrayList(this.adViews.values())) {
            destroyAdView(maxAdView.getAdUnitId(), maxAdView.getAdFormat());
        }
        Iterator<MaxInterstitialAd> it = this.interstitials.values().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.interstitials.clear();
        Iterator<MaxRewardedAd> it2 = this.rewardedAds.values().iterator();
        while (it2.hasNext()) {
            it2.next().destroy();
        }
        this.rewardedAds.clear();
    }

    public void sendReactNativeEvent(String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    public void sendReactNativeViewEvent(int i, int i2, String str, WritableMap writableMap) {
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(this.reactContext, i2);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new OnViewEvent(i, i2, str, writableMap));
        }
    }

    private class OnViewEvent extends Event<OnViewEvent> {
        private final String eventName;
        private final WritableMap payload;

        OnViewEvent(int i, int i2, String str, WritableMap writableMap) {
            super(i, i2);
            this.eventName = str;
            this.payload = writableMap;
        }

        @Override // com.facebook.react.uimanager.events.Event
        public String getEventName() {
            return this.eventName;
        }

        @Override // com.facebook.react.uimanager.events.Event
        /* JADX INFO: renamed from: getEventData */
        protected WritableMap getExtraData() {
            return this.payload;
        }
    }

    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("ON_MREC_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_LOADED_EVENT);
        map.put("ON_MREC_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_LOAD_FAILED_EVENT);
        map.put("ON_MREC_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_CLICKED_EVENT);
        map.put("ON_MREC_AD_COLLAPSED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_COLLAPSED_EVENT);
        map.put("ON_MREC_AD_EXPANDED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_EXPANDED_EVENT);
        map.put("ON_MREC_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_MREC_AD_REVENUE_PAID);
        map.put("ON_BANNER_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_LOADED_EVENT);
        map.put("ON_BANNER_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_LOAD_FAILED_EVENT);
        map.put("ON_BANNER_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_CLICKED_EVENT);
        map.put("ON_BANNER_AD_COLLAPSED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_COLLAPSED_EVENT);
        map.put("ON_BANNER_AD_EXPANDED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_EXPANDED_EVENT);
        map.put("ON_BANNER_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_BANNER_AD_REVENUE_PAID);
        map.put("ON_INTERSTITIAL_LOADED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_LOADED_EVENT);
        map.put("ON_INTERSTITIAL_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT);
        map.put("ON_INTERSTITIAL_CLICKED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_CLICKED_EVENT);
        map.put("ON_INTERSTITIAL_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_DISPLAYED_EVENT);
        map.put("ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT);
        map.put("ON_INTERSTITIAL_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_HIDDEN_EVENT);
        map.put("ON_INTERSTITIAL_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_REVENUE_PAID);
        map.put("ON_REWARDED_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_LOADED_EVENT);
        map.put("ON_REWARDED_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT);
        map.put("ON_REWARDED_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_CLICKED_EVENT);
        map.put("ON_REWARDED_AD_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_DISPLAYED_EVENT);
        map.put("ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT);
        map.put("ON_REWARDED_AD_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_HIDDEN_EVENT);
        map.put("ON_REWARDED_AD_RECEIVED_REWARD_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_RECEIVED_REWARD_EVENT);
        map.put("ON_REWARDED_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_REWARDED_AD_REVENUE_PAID);
        map.put("ON_APPOPEN_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_LOADED_EVENT);
        map.put("ON_APPOPEN_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_LOAD_FAILED_EVENT);
        map.put("ON_APPOPEN_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_CLICKED_EVENT);
        map.put("ON_APPOPEN_AD_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_DISPLAYED_EVENT);
        map.put("ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT);
        map.put("ON_APPOPEN_AD_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_HIDDEN_EVENT);
        map.put("ON_APPOPEN_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_APPOPEN_AD_REVENUE_PAID);
        map.put("ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOADED_EVENT);
        map.put("ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOAD_FAILED_EVENT);
        map.put("MAX_ERROR_CODE_UNSPECIFIED", -1);
        map.put("MAX_ERROR_CODE_NO_FILL", 204);
        map.put("MAX_ERROR_CODE_AD_LOAD_FAILED", -5001);
        map.put("MAX_ERROR_CODE_AD_DISPLAY_FAILED", Integer.valueOf(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED));
        map.put("MAX_ERROR_CODE_NETWORK_ERROR", -1000);
        map.put("MAX_ERROR_CODE_NETWORK_TIMEOUT", -1001);
        map.put("MAX_ERROR_CODE_NO_NETWORK", -1009);
        map.put("MAX_ERROR_CODE_FULLSCREEN_AD_ALREADY_SHOWING", -23);
        map.put("MAX_ERROR_CODE_FULLSCREEN_AD_NOT_READY", -24);
        map.put("MAX_ERROR_CODE_DONT_KEEP_ACTIVITIES_ENABLED", -5602);
        map.put("MAX_ERROR_CODE_INVALID_AD_UNIT_ID", Integer.valueOf(MaxErrorCode.INVALID_AD_UNIT_ID));
        map.put("MAX_ERROR_CODE_FULLSCREEN_AD_INVALID_VIEW_CONTROLLER", -25);
        return map;
    }

    private boolean isInclusiveVersion(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        int versionCode = toVersionCode(str);
        if (TextUtils.isEmpty(str2) || versionCode >= toVersionCode(str2)) {
            return TextUtils.isEmpty(str3) || versionCode <= toVersionCode(str3);
        }
        return false;
    }

    private static int toVersionCode(String str) {
        int i = 0;
        for (String str2 : str.split("\\.")) {
            if (str2.length() > 2) {
                w("Version number components cannot be longer than two digits -> " + str);
                return i;
            }
            i = (i * 100) + Integer.parseInt(str2);
        }
        return i;
    }
}
