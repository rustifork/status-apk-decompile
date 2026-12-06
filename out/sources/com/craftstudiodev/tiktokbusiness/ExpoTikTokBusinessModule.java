package com.craftstudiodev.tiktokbusiness;

import androidx.autofill.HintConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.NativeProtocol;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.tiktok.TikTokBusinessSdk;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExpoTikTokBusinessModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J \u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J(\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0007J\b\u0010\u0019\u001a\u00020\tH\u0007J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000eH\u0007¨\u0006\u001c"}, d2 = {"Lcom/craftstudiodev/tiktokbusiness/ExpoTikTokBusinessModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getName", "", "initialize", "", "appId", "tiktokAppId", SDKConstants.PARAM_ACCESS_TOKEN, "debug", "", BaseJavaModule.METHOD_TYPE_PROMISE, "Lcom/facebook/react/bridge/Promise;", "trackEvent", "eventName", NativeProtocol.WEB_DIALOG_PARAMS, "identify", "externalId", "externalUserName", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "email", "logout", "setTrackingEnabled", "enabled", "craftstudiodev_expo-tiktok-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExpoTikTokBusinessModule extends ReactContextBaseJavaModule {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoTikTokBusinessModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeExpoTikTokBusinessSpec.NAME;
    }

    @ReactMethod
    public final void initialize(String appId, String tiktokAppId, String accessToken, boolean debug, final Promise promise) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(tiktokAppId, "tiktokAppId");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            TikTokBusinessSdk.TTConfig tTAppId = new TikTokBusinessSdk.TTConfig(getReactApplicationContext(), accessToken).setAppId(appId).setTTAppId(tiktokAppId);
            if (debug) {
                tTAppId.openDebugMode().setLogLevel(TikTokBusinessSdk.LogLevel.DEBUG);
            }
            TikTokBusinessSdk.initializeSdk(tTAppId, new TikTokBusinessSdk.TTInitCallback() { // from class: com.craftstudiodev.tiktokbusiness.ExpoTikTokBusinessModule.initialize.1
                @Override // com.tiktok.TikTokBusinessSdk.TTInitCallback
                public void success() {
                    try {
                        TikTokBusinessSdk.startTrack();
                        promise.resolve(null);
                    } catch (Exception e) {
                        promise.reject("INIT_ERROR", e.getMessage(), e);
                    }
                }

                @Override // com.tiktok.TikTokBusinessSdk.TTInitCallback
                public void fail(int code, String msg) {
                    Promise promise2 = promise;
                    if (msg == null) {
                        msg = "unknown";
                    }
                    promise2.reject("INIT_ERROR", "TikTok SDK init failed: " + msg + " (code=" + code + ")");
                }
            });
        } catch (Exception e) {
            promise.reject("INIT_ERROR", e.getMessage(), e);
        }
    }

    @ReactMethod
    public final void trackEvent(String eventName, String params, Promise promise) {
        Object objM15024constructorimpl;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            if (params.length() > 0) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ExpoTikTokBusinessModule expoTikTokBusinessModule = this;
                    objM15024constructorimpl = Result.m15024constructorimpl(new JSONObject(params));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                    objM15024constructorimpl = null;
                }
                jSONObject = (JSONObject) objM15024constructorimpl;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                TikTokBusinessSdk.trackEvent(eventName, jSONObject);
            } else {
                TikTokBusinessSdk.trackEvent(eventName);
            }
            promise.resolve(null);
        } catch (Exception e) {
            promise.reject("TRACK_ERROR", e.getMessage(), e);
        }
    }

    @ReactMethod
    public final void identify(String externalId, String externalUserName, String phoneNumber, String email) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        Intrinsics.checkNotNullParameter(externalUserName, "externalUserName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(email, "email");
        try {
            TikTokBusinessSdk.identify(externalId, externalUserName, phoneNumber, email);
        } catch (Exception unused) {
        }
    }

    @ReactMethod
    public final void logout() {
        try {
            TikTokBusinessSdk.logout();
        } catch (Exception unused) {
        }
    }

    @ReactMethod
    public final void setTrackingEnabled(boolean enabled) {
        try {
            TikTokBusinessSdk.setSdkGlobalSwitch(Boolean.valueOf(enabled));
        } catch (Exception unused) {
        }
    }
}
