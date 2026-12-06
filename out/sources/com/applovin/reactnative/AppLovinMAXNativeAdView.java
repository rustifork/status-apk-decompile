package com.applovin.reactnative;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class AppLovinMAXNativeAdView extends ReactViewGroup implements MaxAdRevenueListener, View.OnLayoutChangeListener, ViewGroup.OnHierarchyChangeListener {
    private static final int ADVERTISER_VIEW_TAG = 8;
    private static final int BODY_VIEW_TAG = 4;
    private static final int CALL_TO_ACTION_VIEW_TAG = 5;
    private static final int ICON_VIEW_TAG = 3;
    private static final int MEDIA_VIEW_CONTAINER_TAG = 2;
    private static final int TITLE_LABEL_TAG = 1;
    private MaxNativeAdLoader adLoader;
    private String adUnitId;
    private final List<View> clickableViews;
    private String customData;
    private Map<String, Object> extraParameters;
    private final AtomicBoolean isAdUnitIdSet;
    private final AtomicBoolean isLoading;
    private Map<String, Object> localExtraParameters;
    private View mediaView;
    private MaxAd nativeAd;
    private View optionsView;
    private String placement;
    private final ReactContext reactContext;
    private final Handler renderNativeAdHandler;
    private final RenderNativeAdTask renderNativeAdTask;
    private final int surfaceId;

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    public AppLovinMAXNativeAdView(Context context) {
        super(context);
        this.isLoading = new AtomicBoolean();
        this.isAdUnitIdSet = new AtomicBoolean();
        this.renderNativeAdHandler = new Handler(Looper.getMainLooper());
        this.renderNativeAdTask = new RenderNativeAdTask(this);
        this.clickableViews = new ArrayList();
        this.reactContext = (ReactContext) context;
        this.surfaceId = UIManagerHelper.getSurfaceId(context);
    }

    public void destroy() {
        maybeDestroyCurrentAd();
        MaxNativeAdLoader maxNativeAdLoader = this.adLoader;
        if (maxNativeAdLoader != null) {
            maxNativeAdLoader.destroy();
            this.adLoader = null;
        }
    }

    public void setAdUnitId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.adUnitId = str;
        this.isAdUnitIdSet.set(true);
    }

    public void setPlacement(String str) {
        this.placement = str;
    }

    public void setCustomData(String str) {
        this.customData = str;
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

    public void loadAd() {
        if (AppLovinMAXModuleImpl.getInstance().getSdk() == null) {
            AppLovinMAXModuleImpl.logUninitializedAccessError("AppLovinMAXNativeAdView.loadAd");
            return;
        }
        if (this.isLoading.compareAndSet(false, true)) {
            AppLovinMAXModuleImpl.d("Loading a native ad for Ad Unit ID: " + this.adUnitId + "...");
            MaxNativeAdLoader maxNativeAdLoader = this.adLoader;
            if (maxNativeAdLoader == null || !this.adUnitId.equals(maxNativeAdLoader.getAdUnitId())) {
                MaxNativeAdLoader maxNativeAdLoader2 = new MaxNativeAdLoader(this.adUnitId, AppLovinMAXModuleImpl.getInstance().getSdk(), this.reactContext);
                this.adLoader = maxNativeAdLoader2;
                maxNativeAdLoader2.setRevenueListener(this);
                this.adLoader.setNativeAdListener(new NativeAdListener());
            }
            this.adLoader.setPlacement(this.placement);
            this.adLoader.setCustomData(this.customData);
            Map<String, Object> map = this.extraParameters;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    this.adLoader.setExtraParameter(entry.getKey(), (String) entry.getValue());
                }
            }
            Map<String, Object> map2 = this.localExtraParameters;
            if (map2 != null) {
                for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                    this.adLoader.setLocalExtraParameter(entry2.getKey(), entry2.getValue());
                }
            }
            this.adLoader.loadAd();
            return;
        }
        AppLovinMAXModuleImpl.e("Ignoring request to load native ad for Ad Unit ID " + this.adUnitId + ", another ad load in progress");
    }

    public void updateAssetView(int i, String str) {
        if ("TitleView".equals(str)) {
            setTitleView(i);
            return;
        }
        if ("AdvertiserView".equals(str)) {
            setAdvertiserView(i);
            return;
        }
        if ("BodyView".equals(str)) {
            setBodyView(i);
            return;
        }
        if ("CallToActionView".equals(str)) {
            setCallToActionView(i);
            return;
        }
        if ("IconView".equals(str)) {
            setIconView(i);
        } else if ("OptionsView".equals(str)) {
            setOptionsView(i);
        } else if ("MediaView".equals(str)) {
            setMediaView(i);
        }
    }

    public void renderNativeAd() {
        this.renderNativeAdHandler.removeCallbacksAndMessages(null);
        this.renderNativeAdHandler.postDelayed(this.renderNativeAdTask, 50L);
    }

    private class NativeAdListener extends MaxNativeAdListener {
        private NativeAdListener() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            AppLovinMAXModuleImpl.d("Native ad loaded: " + maxAd);
            if (maxNativeAdView != null) {
                AppLovinMAXNativeAdView.this.isLoading.set(false);
                AppLovinMAXModuleImpl.e("Native ad is of template type, failing ad load...");
                ((RCTEventEmitter) AppLovinMAXNativeAdView.this.reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdLoadFailedInfo(AppLovinMAXNativeAdView.this.adUnitId, null));
                return;
            }
            AppLovinMAXNativeAdView.this.maybeDestroyCurrentAd();
            AppLovinMAXNativeAdView.this.nativeAd = maxAd;
            AppLovinMAXNativeAdView.this.sendAdLoadedReactNativeEventForAd(maxAd.getNativeAd());
            AppLovinMAXNativeAdView.this.isLoading.set(false);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AppLovinMAXNativeAdView.this.isLoading.set(false);
            AppLovinMAXModuleImpl.e("Failed to load native ad for Ad Unit ID " + str + " with error: " + maxError);
            AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(AppLovinMAXNativeAdView.this.surfaceId, AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdLoadFailedInfo(str, maxError));
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(AppLovinMAXNativeAdView.this.surfaceId, AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(this.surfaceId, getId(), AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT, AppLovinMAXModuleImpl.getInstance().getAdInfo(maxAd));
    }

    public void setTitleView(int i) {
        if (this.nativeAd.getNativeAd().getTitle() == null) {
            return;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            AppLovinMAXModuleImpl.e("Cannot find a title view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        viewFindViewById.setClickable(true);
        viewFindViewById.setTag(1);
        this.clickableViews.add(viewFindViewById);
    }

    public void setAdvertiserView(int i) {
        if (this.nativeAd.getNativeAd().getAdvertiser() == null) {
            return;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            AppLovinMAXModuleImpl.e("Cannot find an advertiser view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        viewFindViewById.setClickable(true);
        viewFindViewById.setTag(8);
        this.clickableViews.add(viewFindViewById);
    }

    public void setBodyView(int i) {
        if (this.nativeAd.getNativeAd().getBody() == null) {
            return;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            AppLovinMAXModuleImpl.e("Cannot find a body view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        viewFindViewById.setClickable(true);
        viewFindViewById.setTag(4);
        this.clickableViews.add(viewFindViewById);
    }

    public void setCallToActionView(int i) {
        if (this.nativeAd.getNativeAd().getCallToAction() == null) {
            return;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            AppLovinMAXModuleImpl.e("Cannot find a callToAction view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        viewFindViewById.setClickable(true);
        if (viewFindViewById instanceof ViewGroup) {
            if (viewFindViewById.findViewById(5) == null) {
                Button button = new Button(this.reactContext);
                button.setAlpha(0.0f);
                ((ViewGroup) viewFindViewById).addView(button);
                sizeToFit(button, viewFindViewById);
                button.setTag(5);
                this.clickableViews.add(button);
                return;
            }
            return;
        }
        viewFindViewById.setTag(5);
        this.clickableViews.add(viewFindViewById);
    }

    public void setIconView(int i) {
        ImageView imageView = (ImageView) findViewById(i);
        if (imageView == null) {
            AppLovinMAXModuleImpl.e("Cannot find an icon image with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        imageView.setClickable(true);
        imageView.setTag(3);
        this.clickableViews.add(imageView);
        MaxNativeAd.MaxNativeAdImage icon = this.nativeAd.getNativeAd().getIcon();
        if (icon == null || icon.getUri() != null || icon.getDrawable() == null) {
            return;
        }
        imageView.setImageDrawable(icon.getDrawable());
    }

    public void setOptionsView(int i) {
        View optionsView = this.nativeAd.getNativeAd().getOptionsView();
        this.optionsView = optionsView;
        if (optionsView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(i);
        if (viewGroup == null) {
            AppLovinMAXModuleImpl.e("Cannot find an options view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        viewGroup.addOnLayoutChangeListener(this);
        ViewGroup viewGroup2 = (ViewGroup) this.optionsView.getParent();
        if (viewGroup2 == null) {
            viewGroup.addView(this.optionsView);
        } else if (viewGroup2 != viewGroup) {
            viewGroup2.removeView(this.optionsView);
            viewGroup.addView(this.optionsView);
        }
        sizeToFit(this.optionsView, viewGroup);
    }

    public void setMediaView(int i) {
        View mediaView = this.nativeAd.getNativeAd().getMediaView();
        this.mediaView = mediaView;
        if (mediaView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(i);
        if (viewGroup == null) {
            AppLovinMAXModuleImpl.e("Cannot find a media view with tag \"" + i + "\" for " + this.adUnitId);
            return;
        }
        this.mediaView.setTag(2);
        this.clickableViews.add(this.mediaView);
        viewGroup.addOnLayoutChangeListener(this);
        ViewGroup viewGroup2 = (ViewGroup) this.mediaView.getParent();
        if (viewGroup2 == null) {
            viewGroup.addView(this.mediaView);
        } else if (viewGroup2 != viewGroup) {
            viewGroup2.removeView(this.mediaView);
            viewGroup.addView(this.mediaView);
        }
        sizeToFit(this.mediaView, viewGroup);
        View view = this.mediaView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setOnHierarchyChangeListener(this);
        }
    }

    static class RenderNativeAdTask implements Runnable {
        private final AppLovinMAXNativeAdView nativeAdView;

        RenderNativeAdTask(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
            this.nativeAdView = appLovinMAXNativeAdView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.nativeAdView.adLoader == null) {
                return;
            }
            MaxNativeAdLoader maxNativeAdLoader = this.nativeAdView.adLoader;
            List<View> list = this.nativeAdView.clickableViews;
            AppLovinMAXNativeAdView appLovinMAXNativeAdView = this.nativeAdView;
            maxNativeAdLoader.a(list, appLovinMAXNativeAdView, appLovinMAXNativeAdView.nativeAd);
            this.nativeAdView.adLoader.b(this.nativeAdView.nativeAd);
            if (this.nativeAdView.mediaView == null || this.nativeAdView.mediaView.getParent() == null) {
                return;
            }
            this.nativeAdView.renderNativeAdHandler.postDelayed(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXNativeAdView$RenderNativeAdTask$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$run$0();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            AppLovinMAXNativeAdView.sizeToFit(this.nativeAdView.mediaView, (View) this.nativeAdView.mediaView.getParent());
        }
    }

    public void onSetProps() {
        if (this.isAdUnitIdSet.compareAndSet(true, false)) {
            loadAd();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.mediaView;
        if (view2 != null && view == view2.getParent()) {
            sizeToFit(this.mediaView, view);
            return;
        }
        View view3 = this.optionsView;
        if (view3 == null || view != view3.getParent()) {
            return;
        }
        sizeToFit(this.optionsView, view);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(final View view, final View view2) {
        view.post(new Runnable() { // from class: com.applovin.reactnative.AppLovinMAXNativeAdView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AppLovinMAXNativeAdView.sizeToFit(view2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sizeToFit(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view2.getHeight(), 1073741824));
        view.layout(0, 0, view2.getWidth(), view2.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAdLoadedReactNativeEventForAd(MaxNativeAd maxNativeAd) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("title", maxNativeAd.getTitle());
        writableMapCreateMap.putString("advertiser", maxNativeAd.getAdvertiser());
        writableMapCreateMap.putString("body", maxNativeAd.getBody());
        writableMapCreateMap.putString("callToAction", maxNativeAd.getCallToAction());
        if (maxNativeAd.getStarRating() != null) {
            writableMapCreateMap.putDouble("starRating", maxNativeAd.getStarRating().doubleValue());
        }
        float mediaContentAspectRatio = maxNativeAd.getMediaContentAspectRatio();
        if (mediaContentAspectRatio > 0.0f) {
            writableMapCreateMap.putDouble("mediaContentAspectRatio", mediaContentAspectRatio);
        }
        writableMapCreateMap.putBoolean("isIconImageAvailable", (maxNativeAd.getIcon() == null && maxNativeAd.getIconView() == null) ? false : true);
        writableMapCreateMap.putBoolean("isOptionsViewAvailable", maxNativeAd.getOptionsView() != null);
        writableMapCreateMap.putBoolean("isMediaViewAvailable", maxNativeAd.getMediaView() != null);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putString("title", maxNativeAd.getTitle());
        writableMapCreateMap2.putString("advertiser", maxNativeAd.getAdvertiser());
        writableMapCreateMap2.putString("body", maxNativeAd.getBody());
        writableMapCreateMap2.putString("callToAction", maxNativeAd.getCallToAction());
        if (maxNativeAd.getStarRating() != null) {
            writableMapCreateMap2.putDouble("starRating", maxNativeAd.getStarRating().doubleValue());
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        if (icon != null) {
            if (icon.getUri() != null) {
                writableMapCreateMap2.putString("url", icon.getUri().toString());
            } else if (icon.getDrawable() != null) {
                writableMapCreateMap2.putBoolean("image", true);
            }
        }
        writableMapCreateMap2.putBoolean("isOptionsViewAvailable", maxNativeAd.getOptionsView() != null);
        writableMapCreateMap2.putBoolean("isMediaViewAvailable", maxNativeAd.getMediaView() != null);
        WritableMap adInfo = AppLovinMAXModuleImpl.getInstance().getAdInfo(this.nativeAd);
        adInfo.putMap("nativeAd", writableMapCreateMap);
        adInfo.putMap("nativeAdImpl", writableMapCreateMap2);
        AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(this.surfaceId, getId(), AppLovinMAXAdEvents.ON_AD_LOADED_EVENT, adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeDestroyCurrentAd() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.nativeAd != null) {
            View view = this.mediaView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                viewGroup2.removeOnLayoutChangeListener(this);
                viewGroup2.removeView(this.mediaView);
            }
            View view2 = this.optionsView;
            if (view2 != null && (viewGroup = (ViewGroup) view2.getParent()) != null) {
                viewGroup.removeOnLayoutChangeListener(this);
                viewGroup.removeView(this.optionsView);
            }
            this.adLoader.destroy(this.nativeAd);
            this.nativeAd = null;
        }
        this.clickableViews.clear();
    }
}
