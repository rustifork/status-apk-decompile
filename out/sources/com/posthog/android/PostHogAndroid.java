package com.posthog.android;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.posthog.PostHog;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroid;
import com.posthog.android.internal.MainHandler;
import com.posthog.android.internal.PostHogActivityLifecycleCallbackIntegration;
import com.posthog.android.internal.PostHogAndroidContext;
import com.posthog.android.internal.PostHogAndroidDateProvider;
import com.posthog.android.internal.PostHogAndroidLogger;
import com.posthog.android.internal.PostHogAndroidNetworkStatus;
import com.posthog.android.internal.PostHogAndroidUtilsKt;
import com.posthog.android.internal.PostHogAppInstallIntegration;
import com.posthog.android.internal.PostHogLifecycleObserverIntegration;
import com.posthog.android.internal.PostHogMetaPropertiesApplier;
import com.posthog.android.internal.PostHogSharedPreferences;
import com.posthog.android.internal.PostHogTouchActivityIntegration;
import com.posthog.android.replay.PostHogReplayIntegration;
import com.posthog.android.replay.internal.PostHogLogCatIntegration;
import com.posthog.android.surveys.PostHogSurveysIntegration;
import com.posthog.internal.PostHogDeviceDateProvider;
import com.posthog.internal.PostHogNoOpLogger;
import com.posthog.internal.PostHogSessionManager;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogAndroid.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/posthog/android/PostHogAndroid;", "", "<init>", "()V", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();

    /* JADX INFO: compiled from: PostHogAndroid.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0005\u001a\u00020\u0006\"\b\b\u0000\u0010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0007¢\u0006\u0002\u0010\fJ%\u0010\r\u001a\u00020\u000e\"\b\b\u0000\u0010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0007¢\u0006\u0002\u0010\u000fJ'\u0010\u0010\u001a\u00020\u0006\"\b\b\u0000\u0010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0007H\u0002¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/posthog/android/PostHogAndroid$Companion;", "", "<init>", "()V", "lock", "setup", "", "T", "Lcom/posthog/android/PostHogAndroidConfig;", "context", "Landroid/content/Context;", "config", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;)V", "with", "Lcom/posthog/PostHogInterface;", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;)Lcom/posthog/PostHogInterface;", "setAndroidConfig", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T extends PostHogAndroidConfig> void setup(Context context, T config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            synchronized (PostHogAndroid.lock) {
                PostHogAndroid.INSTANCE.setAndroidConfig(PostHogAndroidUtilsKt.appContext(context), config);
                PostHog.INSTANCE.setup(config);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final <T extends PostHogAndroidConfig> PostHogInterface with(Context context, T config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            setAndroidConfig(PostHogAndroidUtilsKt.appContext(context), config);
            return PostHog.INSTANCE.with(config);
        }

        private final <T extends PostHogAndroidConfig> void setAndroidConfig(Context context, final T config) {
            String str;
            String str2;
            T t = config;
            t.setLogger(t.getLogger() instanceof PostHogNoOpLogger ? new PostHogAndroidLogger(config) : t.getLogger());
            PackageInfo packageInfo = PostHogAndroidUtilsKt.getPackageInfo(context, config);
            String str3 = (packageInfo == null || (str2 = packageInfo.packageName) == null) ? "" : str2;
            String str4 = (packageInfo == null || (str = packageInfo.versionName) == null) ? "" : str;
            long jVersionCodeCompat = packageInfo != null ? PostHogAndroidUtilsKt.versionCodeCompat(packageInfo) : 0L;
            if (str3.length() > 0 && !StringsKt.startsWith$default(str3, "android.", false, 2, (Object) null)) {
                t.getErrorTrackingConfig().getInAppIncludes().add(str3);
            }
            PostHogAndroidContext context2 = t.getContext();
            if (context2 == null) {
                context2 = new PostHogAndroidContext(context, config);
            }
            t.setContext(context2);
            File dir = context.getDir("app_posthog-disk-queue", 0);
            File file = new File(context.getCacheDir(), "posthog-disk-queue");
            File file2 = new File(context.getCacheDir(), "posthog-disk-replay-queue");
            File file3 = new File(context.getCacheDir(), "posthog-disk-logs-queue");
            String legacyStoragePrefix = t.getLegacyStoragePrefix();
            if (legacyStoragePrefix == null) {
                legacyStoragePrefix = dir.getAbsolutePath();
            }
            t.setLegacyStoragePrefix(legacyStoragePrefix);
            String storagePrefix = t.getStoragePrefix();
            if (storagePrefix == null) {
                storagePrefix = file.getAbsolutePath();
            }
            t.setStoragePrefix(storagePrefix);
            String replayStoragePrefix = t.getReplayStoragePrefix();
            if (replayStoragePrefix == null) {
                replayStoragePrefix = file2.getAbsolutePath();
            }
            t.setReplayStoragePrefix(replayStoragePrefix);
            String logsStoragePrefix = t.getLogsStoragePrefix();
            if (logsStoragePrefix == null) {
                logsStoragePrefix = file3.getAbsolutePath();
            }
            t.setLogsStoragePrefix(logsStoragePrefix);
            PostHogSharedPreferences cachePreferences = t.getCachePreferences();
            if (cachePreferences == null) {
                cachePreferences = new PostHogSharedPreferences(context, config, null, 4, null);
            }
            t.setCachePreferences(cachePreferences);
            if (Build.VERSION.SDK_INT >= 33) {
                if (t.getDateProvider() instanceof PostHogDeviceDateProvider) {
                    PostHogAndroidDateProvider postHogAndroidDateProvider = new PostHogAndroidDateProvider();
                    t.setDateProvider(postHogAndroidDateProvider);
                    TimeBasedEpochGenerator.INSTANCE.setDateProvider(postHogAndroidDateProvider);
                    PostHogSessionManager.INSTANCE.setDateProvider(postHogAndroidDateProvider);
                } else {
                    TimeBasedEpochGenerator.INSTANCE.setDateProvider(t.getDateProvider());
                    PostHogSessionManager.INSTANCE.setDateProvider(t.getDateProvider());
                }
            }
            PostHogAndroidNetworkStatus networkStatus = t.getNetworkStatus();
            if (networkStatus == null) {
                networkStatus = new PostHogAndroidNetworkStatus(context);
            }
            t.setNetworkStatus(networkStatus);
            if (!Intrinsics.areEqual(t.getSdkName(), "posthog-flutter") && !Intrinsics.areEqual(t.getSdkName(), "posthog-react-native")) {
                t.setSdkName("posthog-android");
                t.setSdkVersion(BuildConfig.VERSION_NAME);
            }
            PostHogSessionManager.INSTANCE.setReactNative(Intrinsics.areEqual(t.getSdkName(), "posthog-react-native"));
            PostHogSessionManager.INSTANCE.setAppInBackground(true);
            new PostHogMetaPropertiesApplier().applyToConfig(context, config, str3 + '@' + str4 + '+' + jVersionCodeCompat);
            t.setSampleRateProvider(new Function0() { // from class: com.posthog.android.PostHogAndroid$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogAndroid.Companion.setAndroidConfig$lambda$1(config);
                }
            });
            MainHandler mainHandler = new MainHandler(null, 1, null);
            t.addIntegration(new PostHogReplayIntegration(context, config, mainHandler));
            t.addIntegration(new PostHogTouchActivityIntegration(config));
            t.addIntegration(new PostHogLogCatIntegration(config));
            if ((context instanceof Application) && (config.getCaptureDeepLinks() || config.getCaptureScreenViews() || t.getSessionReplay())) {
                t.addIntegration(new PostHogActivityLifecycleCallbackIntegration((Application) context, config));
            }
            if (config.getCaptureApplicationLifecycleEvents()) {
                t.addIntegration(new PostHogAppInstallIntegration(context, config));
            }
            t.addIntegration(new PostHogLifecycleObserverIntegration(context, config, mainHandler, null, 8, null));
            if (t.getSurveys()) {
                t.addIntegration(new PostHogSurveysIntegration(context, t));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Double setAndroidConfig$lambda$1(PostHogAndroidConfig postHogAndroidConfig) {
            return postHogAndroidConfig.getSessionReplayConfig().getSampleRate();
        }
    }

    private PostHogAndroid() {
    }
}
