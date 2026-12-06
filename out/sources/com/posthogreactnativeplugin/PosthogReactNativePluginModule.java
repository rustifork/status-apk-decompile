package com.posthogreactnativeplugin;

import android.util.Log;
import com.amazon.a.a.o.b;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.posthog.PostHog;
import com.posthog.PostHogBeforeSend;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEvent;
import com.posthog.android.PostHogAndroid;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogPreferences;
import com.posthog.internal.PostHogSessionManager;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PosthogReactNativePluginModule.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J0\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JV\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J \u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\"\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0018\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\"\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001c\u0010(\u001a\u0004\u0018\u00010\f2\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u0007H\u0002J\u001a\u0010+\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u0007H\u0002J\"\u0010,\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0016H\u0002J\"\u0010.\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007H\u0002J\"\u0010/\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010-\u001a\u000200H\u0002J!\u00101\u001a\u0004\u0018\u0001022\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u000206H\u0002J\u0018\u00107\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u00108\u001a\u000209H\u0002¨\u0006;"}, d2 = {"Lcom/posthogreactnativeplugin/PosthogReactNativePluginModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getName", "", "setup", "", "sessionId", "sdkOptions", "Lcom/facebook/react/bridge/ReadableMap;", "pluginConfig", BaseJavaModule.METHOD_TYPE_PROMISE, "Lcom/facebook/react/bridge/Promise;", "start", "sdkReplayConfig", "decideReplayConfig", "setupNativeSdk", FirebaseAnalytics.Param.METHOD, "sessionReplayEnabled", "", "nativeErrorTrackingAutocapture", "exceptionStepsConfig", "startSession", "isEnabled", "endSession", "identify", "distinctId", "anonymousId", "setIdentify", "cachePreferences", "Lcom/posthog/internal/PostHogPreferences;", "startRecording", "resumeCurrent", "stopRecording", "addExceptionStep", "message", DiagnosticsEntry.PROPERTIES_KEY, "getMap", "map", "key", "hasKey", "getBoolean", "default", "getString", "getInt", "", "getDoubleOrNull", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Double;", "isReactNativeFatalJsError", "event", "Lcom/posthog/PostHogEvent;", "logError", "error", "", "Companion", "posthog_react-native-plugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PosthogReactNativePluginModule extends ReactContextBaseJavaModule {
    public static final boolean DEFAULT_CAPTURE_LOG = true;
    public static final int DEFAULT_FLUSH_AT = 20;
    public static final boolean DEFAULT_MASK_ALL_IMAGES = true;
    public static final boolean DEFAULT_MASK_ALL_TEXT_INPUTS = true;
    public static final int DEFAULT_THROTTLE_DELAY_MS = 1000;
    public static final String NAME = "PosthogReactNativePlugin";
    public static final String POSTHOG_TAG = "PostHog";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PosthogReactNativePluginModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public final void setup(String sessionId, ReadableMap sdkOptions, ReadableMap pluginConfig, Promise promise) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sdkOptions, "sdkOptions");
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        Intrinsics.checkNotNullParameter(promise, "promise");
        ReadableMap map = getMap(pluginConfig, "sessionReplay");
        ReadableMap map2 = getMap(pluginConfig, "errorTracking");
        setupNativeSdk("setup", sessionId, sdkOptions, getBoolean(map, "enabled", false), getMap(map, "sdkReplayConfig"), getMap(map, "decideReplayConfig"), getBoolean(map2, "nativeAutocapture", false), getMap(map2, "exceptionSteps"), promise);
    }

    @ReactMethod
    public final void start(String sessionId, ReadableMap sdkOptions, ReadableMap sdkReplayConfig, ReadableMap decideReplayConfig, Promise promise) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sdkOptions, "sdkOptions");
        Intrinsics.checkNotNullParameter(sdkReplayConfig, "sdkReplayConfig");
        Intrinsics.checkNotNullParameter(decideReplayConfig, "decideReplayConfig");
        Intrinsics.checkNotNullParameter(promise, "promise");
        setupNativeSdk("start", sessionId, sdkOptions, true, sdkReplayConfig, decideReplayConfig, false, null, promise);
    }

    private final void setupNativeSdk(final String method, final String sessionId, final ReadableMap sdkOptions, final boolean sessionReplayEnabled, final ReadableMap sdkReplayConfig, final ReadableMap decideReplayConfig, final boolean nativeErrorTrackingAutocapture, final ReadableMap exceptionStepsConfig, final Promise promise) {
        Runnable runnable = new Runnable() { // from class: com.posthogreactnativeplugin.PosthogReactNativePluginModule$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PosthogReactNativePluginModule.setupNativeSdk$lambda$2(sessionId, this, sdkOptions, method, promise, nativeErrorTrackingAutocapture, exceptionStepsConfig, sdkReplayConfig, sessionReplayEnabled, decideReplayConfig);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNativeSdk$lambda$2(String str, final PosthogReactNativePluginModule posthogReactNativePluginModule, ReadableMap readableMap, String str2, Promise promise, boolean z, ReadableMap readableMap2, ReadableMap readableMap3, boolean z2, ReadableMap readableMap4) {
        Promise promise2;
        String str3;
        try {
            UUID uuidFromString = UUID.fromString(str);
            PostHogSessionManager postHogSessionManager = PostHogSessionManager.INSTANCE;
            Intrinsics.checkNotNull(uuidFromString);
            postHogSessionManager.setSessionId(uuidFromString);
            ReactApplicationContext reactApplicationContext = posthogReactNativePluginModule.getReactApplicationContext();
            Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
            String string = posthogReactNativePluginModule.getString(readableMap, "apiKey", "");
            String string2 = posthogReactNativePluginModule.getString(readableMap, DiagnosticsTracker.HOST_KEY, "https://us.i.posthog.com");
            boolean z3 = posthogReactNativePluginModule.getBoolean(readableMap, "debug", false);
            String string3 = posthogReactNativePluginModule.getString(readableMap, "distinctId", "");
            String string4 = posthogReactNativePluginModule.getString(readableMap, "anonymousId", "");
            String string5 = posthogReactNativePluginModule.getString(readableMap, b.I, "");
            int i = posthogReactNativePluginModule.getInt(readableMap, "flushAt", 20);
            PostHogAndroidConfig postHogAndroidConfig = new PostHogAndroidConfig(string, string2, false, false, false, null, 60, null);
            postHogAndroidConfig.setDebug(z3);
            postHogAndroidConfig.setCaptureDeepLinks(false);
            postHogAndroidConfig.setCaptureApplicationLifecycleEvents(false);
            postHogAndroidConfig.setCaptureScreenViews(false);
            postHogAndroidConfig.setFlushAt(i);
            postHogAndroidConfig.getErrorTrackingConfig().setAutoCapture(z);
            postHogAndroidConfig.getErrorTrackingConfig().getExceptionSteps().setEnabled(posthogReactNativePluginModule.getBoolean(readableMap2, "enabled", postHogAndroidConfig.getErrorTrackingConfig().getExceptionSteps().getEnabled()));
            postHogAndroidConfig.getErrorTrackingConfig().getExceptionSteps().setMaxBytes(posthogReactNativePluginModule.getInt(readableMap2, "maxBytes", postHogAndroidConfig.getErrorTrackingConfig().getExceptionSteps().getMaxBytes()));
            postHogAndroidConfig.addBeforeSend(new PostHogBeforeSend() { // from class: com.posthogreactnativeplugin.PosthogReactNativePluginModule$$ExternalSyntheticLambda1
                @Override // com.posthog.PostHogBeforeSend
                public final PostHogEvent run(PostHogEvent postHogEvent) {
                    return PosthogReactNativePluginModule.setupNativeSdk$lambda$2$lambda$1$lambda$0(this.f$0, postHogEvent);
                }
            });
            boolean z4 = posthogReactNativePluginModule.getBoolean(readableMap3, "maskAllTextInputs", true);
            boolean z5 = posthogReactNativePluginModule.getBoolean(readableMap3, "maskAllImages", true);
            boolean z6 = posthogReactNativePluginModule.getBoolean(readableMap3, "captureLog", true);
            int i2 = 1000;
            try {
                if (posthogReactNativePluginModule.hasKey(readableMap3, "throttleDelayMs")) {
                    i2 = posthogReactNativePluginModule.getInt(readableMap3, "throttleDelayMs", 1000);
                } else if (posthogReactNativePluginModule.hasKey(readableMap3, "androidDebouncerDelayMs")) {
                    i2 = posthogReactNativePluginModule.getInt(readableMap3, "androidDebouncerDelayMs", 1000);
                }
                postHogAndroidConfig.setSessionReplay(z2);
                postHogAndroidConfig.getSessionReplayConfig().setScreenshot(true);
                postHogAndroidConfig.getSessionReplayConfig().setCaptureLogcat(z6);
                postHogAndroidConfig.getSessionReplayConfig().setThrottleDelayMs(i2);
                postHogAndroidConfig.getSessionReplayConfig().setMaskAllImages(z5);
                postHogAndroidConfig.getSessionReplayConfig().setMaskAllTextInputs(z4);
                postHogAndroidConfig.getSessionReplayConfig().setSampleRate(posthogReactNativePluginModule.getDoubleOrNull(readableMap3, "sampleRate"));
                String string6 = posthogReactNativePluginModule.getString(readableMap4, "endpoint", "");
                if (string6.length() > 0) {
                    postHogAndroidConfig.setSnapshotEndpoint(string6);
                }
                if (string5.length() > 0) {
                    postHogAndroidConfig.setSdkName("posthog-react-native");
                    postHogAndroidConfig.setSdkVersion(string5);
                }
                PostHogAndroid.INSTANCE.setup(reactApplicationContext, postHogAndroidConfig);
                posthogReactNativePluginModule.setIdentify(postHogAndroidConfig.getCachePreferences(), string3, string4);
                promise.resolve(null);
            } catch (Throwable th) {
                th = th;
                str3 = str2;
                promise2 = promise;
                try {
                    posthogReactNativePluginModule.logError(str3, th);
                } finally {
                    promise2.resolve(null);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            promise2 = promise;
            str3 = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogEvent setupNativeSdk$lambda$2$lambda$1$lambda$0(PosthogReactNativePluginModule posthogReactNativePluginModule, PostHogEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (posthogReactNativePluginModule.isReactNativeFatalJsError(event)) {
            return null;
        }
        return event;
    }

    @ReactMethod
    public final void startSession(String sessionId, Promise promise) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            UUID uuidFromString = UUID.fromString(sessionId);
            PostHogSessionManager postHogSessionManager = PostHogSessionManager.INSTANCE;
            Intrinsics.checkNotNull(uuidFromString);
            postHogSessionManager.setSessionId(uuidFromString);
            PostHog.INSTANCE.startSession();
        } catch (Throwable th) {
            try {
                logError("startSession", th);
            } finally {
                promise.resolve(null);
            }
        }
    }

    @ReactMethod
    public final void isEnabled(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            promise.resolve(Boolean.valueOf(PostHog.INSTANCE.isSessionReplayActive()));
        } catch (Throwable th) {
            logError("isEnabled", th);
            promise.resolve(false);
        }
    }

    @ReactMethod
    public final void endSession(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            PostHog.INSTANCE.endSession();
        } catch (Throwable th) {
            try {
                logError("endSession", th);
            } finally {
                promise.resolve(null);
            }
        }
    }

    @ReactMethod
    public final void identify(String distinctId, String anonymousId, Promise promise) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(anonymousId, "anonymousId");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            PostHogConfig config = PostHog.INSTANCE.getConfig();
            setIdentify(config != null ? config.getCachePreferences() : null, distinctId, anonymousId);
        } catch (Throwable th) {
            try {
                logError("identify", th);
            } finally {
                promise.resolve(null);
            }
        }
    }

    private final void setIdentify(PostHogPreferences cachePreferences, String distinctId, String anonymousId) {
        if (cachePreferences != null) {
            if (anonymousId.length() > 0) {
                cachePreferences.setValue("anonymousId", anonymousId);
            }
            if (distinctId.length() > 0) {
                cachePreferences.setValue("distinctId", distinctId);
            }
        }
    }

    @ReactMethod
    public final void startRecording(boolean resumeCurrent, Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            PostHog.INSTANCE.startSessionReplay(resumeCurrent);
        } catch (Throwable th) {
            try {
                logError("startRecording", th);
            } finally {
                promise.resolve(null);
            }
        }
    }

    @ReactMethod
    public final void stopRecording(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            PostHog.INSTANCE.stopSessionReplay();
        } catch (Throwable th) {
            try {
                logError("stopRecording", th);
            } finally {
                promise.resolve(null);
            }
        }
    }

    @ReactMethod
    public final void addExceptionStep(String message, ReadableMap properties, Promise promise) {
        HashMap<String, Object> hashMap;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (properties != null) {
            try {
                hashMap = properties.toHashMap();
            } catch (Throwable th) {
                try {
                    logError("addExceptionStep", th);
                    return;
                } finally {
                    promise.resolve(null);
                }
            }
        } else {
            hashMap = null;
        }
        PostHog.INSTANCE.addExceptionStep(message, hashMap);
    }

    private final ReadableMap getMap(ReadableMap map, String key) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            objM15024constructorimpl = Result.m15024constructorimpl((map == null || !map.hasKey(key) || map.isNull(key)) ? null : map.getMap(key));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        return (ReadableMap) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }

    private final boolean hasKey(ReadableMap map, String key) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            objM15024constructorimpl = Result.m15024constructorimpl(Boolean.valueOf((map == null || !map.hasKey(key) || map.isNull(key)) ? false : true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = false;
        }
        return ((Boolean) objM15024constructorimpl).booleanValue();
    }

    private final boolean getBoolean(ReadableMap map, String key, boolean z) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            objM15024constructorimpl = Result.m15024constructorimpl(Boolean.valueOf((!hasKey(map, key) || map == null) ? z : map.getBoolean(key)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = boolValueOf;
        }
        return ((Boolean) objM15024constructorimpl).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getString(ReadableMap map, String key, String str) {
        Object objM15024constructorimpl;
        String str2;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            if (!hasKey(map, key) || map == null) {
                str2 = str;
                objM15024constructorimpl = Result.m15024constructorimpl(str2);
            } else {
                String string = map.getString(key);
                str2 = string;
                if (string == null) {
                }
                objM15024constructorimpl = Result.m15024constructorimpl(str2);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = str;
        if (!Result.m15030isFailureimpl(objM15024constructorimpl)) {
            obj = objM15024constructorimpl;
        }
        return (String) obj;
    }

    private final int getInt(ReadableMap map, String key, int i) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            objM15024constructorimpl = Result.m15024constructorimpl(Integer.valueOf((!hasKey(map, key) || map == null) ? i : map.getInt(key)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = numValueOf;
        }
        return ((Number) objM15024constructorimpl).intValue();
    }

    private final Double getDoubleOrNull(ReadableMap map, String key) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PosthogReactNativePluginModule posthogReactNativePluginModule = this;
            objM15024constructorimpl = Result.m15024constructorimpl((!hasKey(map, key) || map == null) ? null : Double.valueOf(map.getDouble(key)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        return (Double) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }

    private final boolean isReactNativeFatalJsError(PostHogEvent event) {
        if (!Intrinsics.areEqual(event.getEvent(), "$exception")) {
            return false;
        }
        Map<String, Object> properties = event.getProperties();
        Object obj = properties != null ? properties.get("$exception_list") : null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return false;
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (Object obj2 : list2) {
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null && Intrinsics.areEqual(map.get("type"), "JavascriptException")) {
                Object obj3 = map.get("module");
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str != null && StringsKt.startsWith$default(str, com.facebook.react.BuildConfig.LIBRARY_PACKAGE_NAME, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void logError(String method, Throwable error) {
        Log.println(6, POSTHOG_TAG, "Method " + method + ", error: " + error);
    }
}
