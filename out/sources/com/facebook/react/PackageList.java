package com.facebook.react;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import cl.json.RNSharePackage;
import com.airbnb.android.react.lottie.LottiePackage;
import com.applovin.reactnative.AppLovinMAXPackage;
import com.appsflyer.reactnative.PCAppsFlyerPackage;
import com.appsflyer.reactnative.RNAppsFlyerPackage;
import com.brentvatne.react.ReactVideoPackage;
import com.craftstudiodev.tiktokbusiness.ExpoTikTokBusinessPackage;
import com.dylanvann.fastimage.FastImageViewPackage;
import com.facebook.react.shell.MainPackageConfig;
import com.facebook.react.shell.MainReactPackage;
import com.facebook.reactnative.androidsdk.FBSDKPackage;
import com.horcrux.svg.SvgPackage;
import com.ibits.react_native_in_app_review.AppReviewPackage;
import com.learnium.RNDeviceInfo.RNDeviceInfo;
import com.mixpanel.reactnative.MixpanelReactNativePackage;
import com.mkuczera.RNReactNativeHapticFeedbackPackage;
import com.oblador.vectoricons.VectorIconsPackage;
import com.posthogreactnativeplugin.PosthogReactNativePluginPackage;
import com.reactnativeavoidsoftinput.AvoidSoftInputPackage;
import com.reactnativecommunity.asyncstorage.AsyncStoragePackage;
import com.reactnativecommunity.clipboard.ClipboardPackage;
import com.reactnativecommunity.netinfo.NetInfoPackage;
import com.reactnativecommunity.picker.RNCPickerPackage;
import com.reactnativegooglesignin.RNGoogleSigninPackage;
import com.reactnativepagerview.PagerViewPackage;
import com.revenuecat.purchases.react.RNPurchasesPackage;
import com.revenuecat.purchases.react.ui.RevenueCatUIPackage;
import com.shopify.reactnative.skia.RNSkiaPackage;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.rnscreens.RNScreensPackage;
import com.swmansion.worklets.WorkletsPackage;
import com.th3rdwave.safeareacontext.SafeAreaContextPackage;
import com.zoontek.rnlocalize.RNLocalizePackage;
import com.zoontek.rnpermissions.RNPermissionsPackage;
import expo.modules.ExpoModulesPackage;
import fr.greweb.reactnativeviewshot.RNViewShotPackage;
import io.invertase.firebase.analytics.ReactNativeFirebaseAnalyticsPackage;
import io.invertase.firebase.app.ReactNativeFirebaseAppPackage;
import io.invertase.firebase.appcheck.ReactNativeFirebaseAppCheckPackage;
import io.invertase.firebase.auth.ReactNativeFirebaseAuthPackage;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingPackage;
import io.invertase.notifee.NotifeePackage;
import java.util.ArrayList;
import java.util.Arrays;
import org.linusu.RNGetRandomValuesPackage;

/* JADX INFO: loaded from: classes10.dex */
public class PackageList {
    private Application application;
    private MainPackageConfig mConfig;
    private ReactNativeHost reactNativeHost;

    public PackageList(ReactNativeHost reactNativeHost) {
        this(reactNativeHost, (MainPackageConfig) null);
    }

    public PackageList(Application application) {
        this(application, (MainPackageConfig) null);
    }

    public PackageList(ReactNativeHost reactNativeHost, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = reactNativeHost;
        this.mConfig = mainPackageConfig;
    }

    public PackageList(Application application, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = null;
        this.application = application;
        this.mConfig = mainPackageConfig;
    }

    private ReactNativeHost getReactNativeHost() {
        return this.reactNativeHost;
    }

    private Resources getResources() {
        return getApplication().getResources();
    }

    private Application getApplication() {
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        return reactNativeHost == null ? this.application : reactNativeHost.getApplication();
    }

    private Context getApplicationContext() {
        return getApplication().getApplicationContext();
    }

    public ArrayList<ReactPackage> getPackages() {
        return new ArrayList<>(Arrays.asList(new MainReactPackage(this.mConfig), new ExpoTikTokBusinessPackage(), new FastImageViewPackage(), new NotifeePackage(), new PosthogReactNativePluginPackage(), new AsyncStoragePackage(), new ClipboardPackage(), new NetInfoPackage(), new ReactNativeFirebaseAnalyticsPackage(), new ReactNativeFirebaseAppPackage(), new ReactNativeFirebaseAppCheckPackage(), new ReactNativeFirebaseAuthPackage(), new ReactNativeFirebaseMessagingPackage(), new RNGoogleSigninPackage(), new RNCPickerPackage(), new RNSkiaPackage(), new ExpoModulesPackage(), new LottiePackage(), new MixpanelReactNativePackage(), new AppLovinMAXPackage(), new RNAppsFlyerPackage(), new PCAppsFlyerPackage(), new AvoidSoftInputPackage(), new RNDeviceInfo(), new FBSDKPackage(), new RNGestureHandlerPackage(), new RNReactNativeHapticFeedbackPackage(), new AppReviewPackage(), new RNLocalizePackage(), new PagerViewPackage(), new RNPermissionsPackage(), new RNPurchasesPackage(), new RevenueCatUIPackage(), new ReanimatedPackage(), new SafeAreaContextPackage(), new RNScreensPackage(), new RNSharePackage(), new SvgPackage(), new VectorIconsPackage(), new ReactVideoPackage(), new RNViewShotPackage(), new WorkletsPackage(), new RNGetRandomValuesPackage()));
    }
}
