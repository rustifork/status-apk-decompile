package com.posthog.android.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogContext;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: PostHogAndroidContext.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016J\u0014\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0014H\u0017J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/posthog/android/internal/PostHogAndroidContext;", "Lcom/posthog/internal/PostHogContext;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "<init>", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;)V", "cacheSdkInfo", "", "", "", "getCacheSdkInfo", "()Ljava/util/Map;", "cacheSdkInfo$delegate", "Lkotlin/Lazy;", "cacheStaticContext", "getCacheStaticContext", "cacheStaticContext$delegate", "getStaticContext", "", "getDynamicContext", "getSdkInfo", "isEmulator", "", "()Z", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogAndroidContext implements PostHogContext {

    /* JADX INFO: renamed from: cacheSdkInfo$delegate, reason: from kotlin metadata */
    private final Lazy cacheSdkInfo;

    /* JADX INFO: renamed from: cacheStaticContext$delegate, reason: from kotlin metadata */
    private final Lazy cacheStaticContext;
    private final PostHogAndroidConfig config;
    private final Context context;

    public PostHogAndroidContext(Context context, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context = context;
        this.config = config;
        this.cacheSdkInfo = LazyKt.lazy(new Function0() { // from class: com.posthog.android.internal.PostHogAndroidContext$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogAndroidContext.cacheSdkInfo_delegate$lambda$0(this.f$0);
            }
        });
        this.cacheStaticContext = LazyKt.lazy(new Function0() { // from class: com.posthog.android.internal.PostHogAndroidContext$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogAndroidContext.cacheStaticContext_delegate$lambda$3(this.f$0);
            }
        });
    }

    private final Map<String, Object> getCacheSdkInfo() {
        return (Map) this.cacheSdkInfo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map cacheSdkInfo_delegate$lambda$0(PostHogAndroidContext postHogAndroidContext) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("$lib", postHogAndroidContext.config.getSdkName());
        linkedHashMap.put("$lib_version", postHogAndroidContext.config.getSdkVersion());
        return linkedHashMap;
    }

    private final Map<String, Object> getCacheStaticContext() {
        return (Map) this.cacheStaticContext.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map cacheStaticContext_delegate$lambda$3(PostHogAndroidContext postHogAndroidContext) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DisplayMetrics displayMetrics = PostHogAndroidUtilsKt.displayMetrics(postHogAndroidContext.context);
        linkedHashMap.put("$screen_density", Float.valueOf(displayMetrics.density));
        linkedHashMap.put("$screen_height", Integer.valueOf(PostHogAndroidUtilsKt.densityValue(displayMetrics.heightPixels, displayMetrics.density)));
        linkedHashMap.put("$screen_width", Integer.valueOf(PostHogAndroidUtilsKt.densityValue(displayMetrics.widthPixels, displayMetrics.density)));
        PackageInfo packageInfo = PostHogAndroidUtilsKt.getPackageInfo(postHogAndroidContext.context, postHogAndroidContext.config);
        if (packageInfo != null) {
            String str = packageInfo.versionName;
            if (str != null) {
                linkedHashMap.put("$app_version", str);
            }
            linkedHashMap.put("$app_namespace", packageInfo.packageName);
            linkedHashMap.put("$app_build", Long.valueOf(PostHogAndroidUtilsKt.versionCodeCompat(packageInfo)));
        }
        linkedHashMap.put("$app_name", postHogAndroidContext.context.getApplicationInfo().loadLabel(postHogAndroidContext.context.getPackageManager()));
        linkedHashMap.put("$device_manufacturer", Build.MANUFACTURER);
        linkedHashMap.put("$device_model", Build.MODEL);
        linkedHashMap.put("$device_name", Build.DEVICE);
        String deviceType = DeviceUtilsKt.getDeviceType(postHogAndroidContext.context);
        if (deviceType == null) {
            deviceType = "Mobile";
        }
        linkedHashMap.put("$device_type", deviceType);
        linkedHashMap.put("$os_name", "Android");
        linkedHashMap.put("$os_version", Build.VERSION.RELEASE);
        linkedHashMap.put("$is_emulator", Boolean.valueOf(postHogAndroidContext.isEmulator()));
        return linkedHashMap;
    }

    @Override // com.posthog.internal.PostHogContext
    public Map<String, Object> getStaticContext() {
        return getCacheStaticContext();
    }

    @Override // com.posthog.internal.PostHogContext
    public Map<String, Object> getDynamicContext() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("$locale", Locale.getDefault().getLanguage() + Soundex.SILENT_MARKER + Locale.getDefault().getCountry());
        String property = System.getProperty("http.agent");
        if (property != null) {
            linkedHashMap.put("$user_agent", property);
        }
        linkedHashMap.put("$timezone", TimeZone.getDefault().getID());
        ConnectivityManager connectivityManager = PostHogAndroidUtilsKt.connectivityManager(this.context);
        if (connectivityManager != null && PostHogAndroidUtilsKt.hasPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            linkedHashMap.put("$network_wifi", Boolean.valueOf(networkCapabilities.hasTransport(1)));
            linkedHashMap.put("$network_bluetooth", Boolean.valueOf(networkCapabilities.hasTransport(2)));
            linkedHashMap.put("$network_cellular", Boolean.valueOf(networkCapabilities.hasTransport(0)));
        }
        TelephonyManager telephonyManager = PostHogAndroidUtilsKt.telephonyManager(this.context);
        if (telephonyManager != null) {
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            String str = networkOperatorName;
            if (str != null && str.length() != 0) {
                linkedHashMap.put("$network_carrier", networkOperatorName);
            }
        }
        return linkedHashMap;
    }

    @Override // com.posthog.internal.PostHogContext
    public Map<String, Object> getSdkInfo() {
        return getCacheSdkInfo();
    }

    private final boolean isEmulator() {
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        if (StringsKt.startsWith$default(BRAND, "generic", false, 2, (Object) null)) {
            String DEVICE = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            if (StringsKt.startsWith$default(DEVICE, "generic", false, 2, (Object) null)) {
                return true;
            }
        }
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (StringsKt.startsWith$default(FINGERPRINT, "generic", false, 2, (Object) null)) {
            return true;
        }
        String FINGERPRINT2 = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT2, "FINGERPRINT");
        if (StringsKt.startsWith$default(FINGERPRINT2, "unknown", false, 2, (Object) null)) {
            return true;
        }
        String HARDWARE = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
        if (StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
            return true;
        }
        String HARDWARE2 = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(HARDWARE2, "HARDWARE");
        if (StringsKt.contains$default((CharSequence) HARDWARE2, (CharSequence) "ranchu", false, 2, (Object) null)) {
            return true;
        }
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
            return true;
        }
        String MODEL2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL2, "MODEL");
        if (StringsKt.contains$default((CharSequence) MODEL2, (CharSequence) "Emulator", false, 2, (Object) null)) {
            return true;
        }
        String MODEL3 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
        if (StringsKt.contains$default((CharSequence) MODEL3, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
            return true;
        }
        String PRODUCT = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
        if (StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
            return true;
        }
        String PRODUCT2 = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT2, "PRODUCT");
        if (StringsKt.contains$default((CharSequence) PRODUCT2, (CharSequence) "vbox86p", false, 2, (Object) null)) {
            return true;
        }
        String PRODUCT3 = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT3, "PRODUCT");
        if (StringsKt.contains$default((CharSequence) PRODUCT3, (CharSequence) "emulator", false, 2, (Object) null)) {
            return true;
        }
        String PRODUCT4 = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT4, "PRODUCT");
        return StringsKt.contains$default((CharSequence) PRODUCT4, (CharSequence) "simulator", false, 2, (Object) null);
    }
}
